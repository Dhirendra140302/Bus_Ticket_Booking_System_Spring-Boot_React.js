package com.busbooking.bus_ticket_booking_system.service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

@Service
public class PdfService {

    public byte[] generateTicket(String passenger, String bus,
                                  String seat, String amount,
                                  String date, String source,
                                  String destination) {
        try {
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            Document document = new Document(PageSize.A5, 36, 36, 36, 36);
            PdfWriter.getInstance(document, output);
            document.open();

            // ── Fonts ──
            Font titleFont  = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, BaseColor.WHITE);
            Font headFont   = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11, BaseColor.DARK_GRAY);
            Font valueFont  = FontFactory.getFont(FontFactory.HELVETICA,      11, BaseColor.BLACK);
            Font smallFont  = FontFactory.getFont(FontFactory.HELVETICA,       9, BaseColor.GRAY);
            Font statusFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, new BaseColor(0, 128, 0));

            // ── Header banner ──
            PdfPTable header = new PdfPTable(1);
            header.setWidthPercentage(100);
            PdfPCell headerCell = new PdfPCell(new Phrase("BUS BOOKING TICKET", titleFont));
            headerCell.setBackgroundColor(new BaseColor(33, 37, 41));
            headerCell.setPadding(14);
            headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            headerCell.setBorder(Rectangle.NO_BORDER);
            header.addCell(headerCell);
            document.add(header);

            document.add(Chunk.NEWLINE);

            // ── Status ──
            Paragraph status = new Paragraph("✔  CONFIRMED", statusFont);
            status.setAlignment(Element.ALIGN_CENTER);
            document.add(status);

            document.add(Chunk.NEWLINE);

            // ── Details table ──
            PdfPTable table = new PdfPTable(2);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{40f, 60f});
            table.setSpacingBefore(6f);

            addRow(table, "Passenger",   passenger,   headFont, valueFont);
            addRow(table, "Bus Name",    bus,          headFont, valueFont);
            addRow(table, "From → To",   source + "  →  " + destination, headFont, valueFont);
            addRow(table, "Seat No.",    seat,         headFont, valueFont);
            addRow(table, "Booking Date", date,        headFont, valueFont);
            addRow(table, "Total Fare",  "Rs. " + amount, headFont, valueFont);

            document.add(table);

            document.add(Chunk.NEWLINE);

            // ── Footer ──
            Paragraph footer = new Paragraph(
                    "Thank you for booking with us! Have a safe journey.\n" +
                    "Generated on: " + LocalDate.now(),
                    smallFont);
            footer.setAlignment(Element.ALIGN_CENTER);
            document.add(footer);

            document.close();
            return output.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Failed to generate PDF: " + e.getMessage(), e);
        }
    }

    private void addRow(PdfPTable table, String label, String value,
                        Font labelFont, Font valueFont) {
        PdfPCell labelCell = new PdfPCell(new Phrase(label, labelFont));
        labelCell.setBackgroundColor(new BaseColor(240, 240, 240));
        labelCell.setPadding(8);
        labelCell.setBorderColor(BaseColor.LIGHT_GRAY);

        PdfPCell valueCell = new PdfPCell(new Phrase(value != null ? value : "—", valueFont));
        valueCell.setPadding(8);
        valueCell.setBorderColor(BaseColor.LIGHT_GRAY);

        table.addCell(labelCell);
        table.addCell(valueCell);
    }
}
