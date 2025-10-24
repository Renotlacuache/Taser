package taser.Citation;

import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.Image;
import com.itextpdf.text.List;
import com.itextpdf.text.ListItem;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import org.apache.commons.io.IOUtils;

public class PDFCitation {

    public static void crearPDF() {
        // Crear un objeto JFileChooser
        JFileChooser fileChooser = new JFileChooser();

        // Establecer el nombre de archivo predeterminado y la extensión
        String defaultFileName = "Citatorio de " + CreateCitation.nombre + ".pdf";
        fileChooser.setSelectedFile(new File(defaultFileName));

        // Filtro para mostrar solo archivos con extensión ".pdf"
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Archivos PDF (*.pdf)", "pdf");
        fileChooser.setFileFilter(filter);

        // Mostrar el cuadro de diálogo para seleccionar la ubicación y el nombre del archivo
        int userSelection = fileChooser.showSaveDialog(null);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            // Obtener el archivo seleccionado por el usuario
            File fileToSave = fileChooser.getSelectedFile();

            // Asegurar que el nombre del archivo termine con ".pdf"
            if (!fileToSave.getName().toLowerCase().endsWith(".pdf")) {
                fileToSave = new File(fileToSave.getAbsolutePath() + ".pdf");
            }

            // Nombre del archivo PDF de salida
            String outputFile = fileToSave.getAbsolutePath();

            // Crear el documento
            Document document = new Document(PageSize.LETTER);

            try {
                // Inicializar el escritor PDF
                PdfWriter.getInstance(document, new FileOutputStream(outputFile));

                // Abrir el documento para escribir
                document.open();

                // Crear la tabla para colocar las imágenes y el texto
                PdfPTable table = new PdfPTable(3);
                table.setWidthPercentage(100);

                // Agregar la imagen del escudo a la izquierda
                InputStream escudoStream = PDFCitation.class.getClassLoader().getResourceAsStream("taser/Images/Escudo.jpg");
                byte[] escudoBytes = IOUtils.toByteArray(escudoStream);
                Image escudo = Image.getInstance(escudoBytes);
                escudo.scaleToFit(70, 70);
                PdfPCell escudoCell = new PdfPCell(escudo);
                escudoCell.setBorder(Rectangle.NO_BORDER);
                table.addCell(escudoCell);

                // Agregar el texto en la celda central
                PdfPCell textCell = new PdfPCell();
                textCell.addElement(new Paragraph("COLEGIO DE ESTUDIOS CIENTÍFICOS Y TECNOLÓGICOS DEL ESTADO DE"));
                textCell.addElement(new Paragraph("MÉXICO PLANTEL CUAUTITLÁN"));
                textCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                textCell.setVerticalAlignment(Element.ALIGN_BOTTOM); // Alineado abajo
                textCell.setBorder(Rectangle.NO_BORDER);
                table.addCell(textCell);

                // Agregar la imagen del logo a la derecha
                InputStream logoStream = PDFCitation.class.getClassLoader().getResourceAsStream("taser/Images/Cecytem.png");
                byte[] logoBytes = IOUtils.toByteArray(logoStream);
                Image logo = Image.getInstance(logoBytes);
                logo.scaleToFit(50, 50);
                PdfPCell logoCell = new PdfPCell(logo);
                logoCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
                logoCell.setBorder(Rectangle.NO_BORDER);
                table.addCell(logoCell);

                // Agregar la tabla al documento
                document.add(table);

                // Agregar líneas en blanco
                for (int i = 0; i < 5; i++) {
                    document.add(Chunk.NEWLINE);
                }

                // Agregar información en forma de lista
                List lista = new List();
                lista.setSymbolIndent(12);
                lista.setListSymbol("\u2022");

                lista.add("No." + CreateCitation.id);
                lista.add("Fecha de Emisión: " + CreateCitation.fecha);
                lista.add("Alumno: " + CreateCitation.nombre);
                lista.add("Grupo: " + CreateCitation.grupo);
                lista.add("Quién cita: " + CreateCitation.cita);
                lista.add("Motivo: ____________________");

                // Agregar opciones con círculos
                ListItem opciones = new ListItem("Académico( )   Indisciplina( )   Bajo rendimiento( )    Adeudo de materias( )   Otros( )");

                opciones.setAlignment(Element.ALIGN_JUSTIFIED);
                lista.add(opciones);

                lista.add("Fecha de la Cita: " + CreateCitation.fechaC);
                lista.add("Posible Hora: " + CreateCitation.hora);

                // Agregar formatos de firmas
                lista.add("Nombre y Firma de " + CreateCitation.nombre + ": ____________________________");
                lista.add("Nombre y Firma del Emisor: ____________________________");
                lista.add("Ing. Roberto G. Moreno González: ____________________");

                // Agregar la lista al documento
                document.add(lista);
                document.add(new Paragraph("C.c Expediente"));
                document.add(new Paragraph("---------------------------------------------------------------------------------------------------------------------------------------"));

                // Crear la tabla para colocar las imágenes y el texto
                PdfPTable table2 = new PdfPTable(3);
                table2.setWidthPercentage(100);

                // Agregar la imagen del escudo a la izquierda
                InputStream escudoStream2 = PDFCitation.class.getClassLoader().getResourceAsStream("taser/Images/Escudo.jpg");
                byte[] escudoBytes2 = IOUtils.toByteArray(escudoStream2);
                Image escudo2 = Image.getInstance(escudoBytes2);
                escudo2.scaleToFit(70, 70);
                PdfPCell escudoCell2 = new PdfPCell(escudo2);
                escudoCell2.setBorder(Rectangle.NO_BORDER);
                table2.addCell(escudoCell2);

                // Agregar el texto en la celda central
                PdfPCell textCell2 = new PdfPCell();
                textCell2.addElement(new Paragraph("COLEGIO DE ESTUDIOS CIENTÍFICOS Y TECNOLÓGICOS DEL ESTADO DE"));
                textCell2.addElement(new Paragraph("MÉXICO PLANTEL CUAUTITLÁN"));
                textCell2.setHorizontalAlignment(Element.ALIGN_CENTER);
                textCell2.setVerticalAlignment(Element.ALIGN_BOTTOM); // Alineado abajo
                textCell2.setBorder(Rectangle.NO_BORDER);
                table2.addCell(textCell2);

                // Agregar la imagen del logo a la derecha
                InputStream logoStream2 = PDFCitation.class.getClassLoader().getResourceAsStream("taser/Images/Cecytem.png");
                byte[] logoBytes2 = IOUtils.toByteArray(logoStream2);
                Image logo2 = Image.getInstance(logoBytes2);
                logo2.scaleToFit(50, 50);
                PdfPCell logoCell2 = new PdfPCell(logo2);
                logoCell2.setHorizontalAlignment(Element.ALIGN_RIGHT);
                logoCell2.setBorder(Rectangle.NO_BORDER);
                table2.addCell(logoCell2);

                // Agregar la tabla al documento
                document.add(table2);

                // Agregar información en forma de lista
                List lista2 = new List();
                lista2.setSymbolIndent(12);
                lista2.setListSymbol("\u2022");

                lista2.add("No." + CreateCitation.id);
                lista2.add("Fecha de Emisión: " + CreateCitation.fecha);
                lista2.add("Alumno: " + CreateCitation.nombre);
                lista2.add("Grupo: " + CreateCitation.grupo);
                lista2.add("Quién cita: " + CreateCitation.cita);
                lista2.add("Motivo: ____________________");

                // Agregar opciones con círculos
                ListItem opciones2 = new ListItem("Académico( )   Indisciplina( )   Bajo rendimiento( )    Adeudo de materias( )   Otros( )");

                opciones2.setAlignment(Element.ALIGN_JUSTIFIED);
                lista2.add(opciones2);

                lista2.add("Fecha de la Cita: " + CreateCitation.fechaC);
                lista2.add("Posible Hora: " + CreateCitation.hora);

                // Agregar formatos de firmas
                lista2.add("Nombre y Firma de " + CreateCitation.nombre + ": ____________________________");
                lista2.add("Nombre y Firma del Emisor: ____________________________");
                lista2.add("Ing. Roberto G. Moreno González: ____________________");

                // Agregar la lista al documento
                document.add(lista2);
                document.add(new Paragraph("Alumno"));
            } catch (DocumentException e) {
                e.printStackTrace();
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                // Cerrar el documento
                if (document != null && document.isOpen()) {
                    document.close();
                }
            }
            JOptionPane.showMessageDialog(null, "Formato creado correctamente en: " + outputFile);
        }
    }

    public static void formatoPDF() {
        // Crear un objeto JFileChooser
        JFileChooser fileChooser = new JFileChooser();

        // Establecer el nombre de archivo predeterminado y la extensión
        String defaultFileName = "Citatorio de " + RecordCitation.std + ".pdf";
        fileChooser.setSelectedFile(new File(defaultFileName));

        // Filtro para mostrar solo archivos con extensión ".pdf"
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Archivos PDF (*.pdf)", "pdf");
        fileChooser.setFileFilter(filter);

        // Mostrar el cuadro de diálogo para seleccionar la ubicación y el nombre del archivo
        int userSelection = fileChooser.showSaveDialog(null);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            // Obtener el archivo seleccionado por el usuario
            File fileToSave = fileChooser.getSelectedFile();

            // Asegurar que el nombre del archivo termine con ".pdf"
            if (!fileToSave.getName().toLowerCase().endsWith(".pdf")) {
                fileToSave = new File(fileToSave.getAbsolutePath() + ".pdf");
            }

            // Nombre del archivo PDF de salida
            String outputFile = fileToSave.getAbsolutePath();

            // Crear el documento
            Document document = new Document(PageSize.LETTER);

            try {
                // Inicializar el escritor PDF
                PdfWriter.getInstance(document, new FileOutputStream(outputFile));

                // Abrir el documento para escribir
                document.open();

                // Crear la tabla para colocar las imágenes y el texto
                PdfPTable table = new PdfPTable(3);
                table.setWidthPercentage(100);

                // Agregar la imagen del escudo a la izquierda
                InputStream escudoStream = PDFCitation.class.getClassLoader().getResourceAsStream("taser/Images/Escudo.jpg");
                byte[] escudoBytes = IOUtils.toByteArray(escudoStream);
                Image escudo = Image.getInstance(escudoBytes);
                escudo.scaleToFit(70, 70);
                PdfPCell escudoCell = new PdfPCell(escudo);
                escudoCell.setBorder(Rectangle.NO_BORDER);
                table.addCell(escudoCell);

                // Agregar el texto en la celda central
                PdfPCell textCell = new PdfPCell();
                textCell.addElement(new Paragraph("COLEGIO DE ESTUDIOS CIENTÍFICOS Y TECNOLÓGICOS DEL ESTADO DE MÉXICO PLANTEL CUAUTITLÁN"));
                textCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                textCell.setVerticalAlignment(Element.ALIGN_BOTTOM); // Alineado abajo
                textCell.setBorder(Rectangle.NO_BORDER);
                table.addCell(textCell);

                // Agregar la imagen del logo a la derecha
                InputStream logoStream = PDFCitation.class.getClassLoader().getResourceAsStream("taser/Images/Cecytem.png");
                byte[] logoBytes = IOUtils.toByteArray(logoStream);
                Image logo = Image.getInstance(logoBytes);
                logo.scaleToFit(50, 50);
                PdfPCell logoCell = new PdfPCell(logo);
                logoCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
                logoCell.setBorder(Rectangle.NO_BORDER);
                table.addCell(logoCell);

                // Agregar la tabla al documento
                document.add(table);

                // Agregar líneas en blanco
                for (int i = 0; i < 5; i++) {
                    document.add(Chunk.NEWLINE);
                }

                // Agregar información en forma de lista
                List lista = new List();
                lista.setSymbolIndent(12);
                lista.setListSymbol("\u2022");

                lista.add("No." + RecordCitation.id);
                lista.add("Fecha de Emisión: " + RecordCitation.fechad);
                lista.add("Alumno: " + RecordCitation.std);
                lista.add("Grupo: " + RecordCitation.grupo);
                lista.add("Quién cita: " + RecordCitation.type);
                lista.add("Motivo: ____________________");

                // Agregar opciones con círculos
                ListItem opciones = new ListItem("Académico( )   Indisciplina( )   Bajo rendimiento( )    Adeudo de materias( )   Otros( )");

                opciones.setAlignment(Element.ALIGN_JUSTIFIED);
                lista.add(opciones);

                lista.add("Fecha de la Cita: " + RecordCitation.fechaCs);
                lista.add("Posible Hora: " + RecordCitation.hora);

                lista.add("Nombre y Firma de " + RecordCitation.std + ": ____________________________");
                lista.add("Nombre y Firma del Emisor: ____________________________");
                lista.add("Ing. Roberto G. Moreno González: ____________________");

                // Agregar la lista al documento
                document.add(lista);
                document.add(new Paragraph("C.c Expediente"));
                document.add(new Paragraph("---------------------------------------------------------------------------------------------------------------------------------------"));

                // Crear la tabla para colocar las imágenes y el texto
                PdfPTable table2 = new PdfPTable(3);
                table2.setWidthPercentage(100);

                // Agregar la imagen del escudo a la izquierda
                InputStream escudoStream2 = PDFCitation.class.getClassLoader().getResourceAsStream("taser/Images/Escudo.jpg");
                byte[] escudoBytes2 = IOUtils.toByteArray(escudoStream2);
                Image escudo2 = Image.getInstance(escudoBytes2);
                escudo2.scaleToFit(70, 70);
                PdfPCell escudoCell2 = new PdfPCell(escudo2);
                escudoCell2.setBorder(Rectangle.NO_BORDER);
                table2.addCell(escudoCell2);

                // Agregar el texto en la celda central
                PdfPCell textCell2 = new PdfPCell();
                textCell2.addElement(new Paragraph("COLEGIO DE ESTUDIOS CIENTÍFICOS Y TECNOLÓGICOS DEL ESTADO DE MÉXICO PLANTEL CUAUTITLÁN"));
                textCell2.setHorizontalAlignment(Element.ALIGN_CENTER);
                textCell2.setVerticalAlignment(Element.ALIGN_BOTTOM); // Alineado abajo
                textCell2.setBorder(Rectangle.NO_BORDER);
                table2.addCell(textCell2);

                // Agregar la imagen del logo a la derecha
                InputStream logoStream2 = PDFCitation.class.getClassLoader().getResourceAsStream("taser/Images/Cecytem.png");
                byte[] logoBytes2 = IOUtils.toByteArray(logoStream2);
                Image logo2 = Image.getInstance(logoBytes2);
                logo2.scaleToFit(50, 50);
                PdfPCell logoCell2 = new PdfPCell(logo2);
                logoCell2.setHorizontalAlignment(Element.ALIGN_RIGHT);
                logoCell2.setBorder(Rectangle.NO_BORDER);
                table2.addCell(logoCell2);

                // Agregar la tabla al documento
                document.add(table2);

                // Agregar información en forma de lista
                List lista2 = new List();
                lista2.setSymbolIndent(12);
                lista2.setListSymbol("\u2022");

                lista2.add("No." + RecordCitation.id);
                lista2.add("Fecha de Emisión: " + RecordCitation.fechad);
                lista2.add("Alumno: " + RecordCitation.std);
                lista2.add("Grupo: " + RecordCitation.grupo);
                lista2.add("Quién cita: " + RecordCitation.type);
                lista2.add("Motivo: ____________________");

                // Agregar opciones con círculos
                ListItem opciones2 = new ListItem("Académico( )   Indisciplina( )   Bajo rendimiento( )    Adeudo de materias( )   Otros( )");

                opciones2.setAlignment(Element.ALIGN_JUSTIFIED);
                lista2.add(opciones2);

                lista2.add("Fecha de la Cita: " + RecordCitation.fechaCs);
                lista2.add("Posible Hora: " + RecordCitation.hora);

                lista2.add("Nombre y Firma de " + RecordCitation.std + ": ____________________________");
                lista2.add("Nombre y Firma del Emisor: ____________________________");
                lista2.add("Ing. Roberto G. Moreno González: ____________________");

                // Agregar la lista al documento
                document.add(lista2);
                document.add(new Paragraph("Alumno"));
            } catch (DocumentException e) {
                e.printStackTrace();
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                // Cerrar el documento
                if (document != null && document.isOpen()) {
                    document.close();
                }
            }
            JOptionPane.showMessageDialog(null, "Formato creado correctamente en: " + outputFile);
        }
    }
}
