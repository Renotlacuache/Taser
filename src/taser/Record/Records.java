package taser.Record;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.JOptionPane;
import taser.Conecta;

public class Records {

    public static void registroReportes() {
        JFileChooser fileChooser = new JFileChooser();
        // Establecer el nombre de archivo predeterminado y la extensión
        String defaultFileName = "Registro de reportes.pdf";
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

            Document doc = new Document();
            try {
                // Inicializar el escritor PDF
                PdfWriter.getInstance(doc, new FileOutputStream(outputFile));

                doc.open();

                PdfPTable tabla = new PdfPTable(5);
                tabla.addCell("Código");
                tabla.addCell("Alumno");
                tabla.addCell("Grupo");
                tabla.addCell("Incidencia");
                tabla.addCell("Fecha");

                Conecta cc = new Conecta();
                Connection cn = cc.conexion();
                String SSQL = "SELECT * FROM reporte";
                PreparedStatement pst = cn.prepareStatement(SSQL);
                ResultSet rs = pst.executeQuery();

                while (rs.next()) {
                    tabla.addCell(rs.getString(1));
                    tabla.addCell(rs.getString(2));
                    tabla.addCell(rs.getString(3));
                    tabla.addCell(rs.getString(4));
                    tabla.addCell(rs.getString(5));
                }

                doc.add(tabla);

            } catch (DocumentException | SQLException e) {
                e.printStackTrace();
            } catch (FileNotFoundException ex) {
                Logger.getLogger(Records.class.getName()).log(Level.SEVERE, null, ex);
            } finally {
                // Cerrar el documento
                if (doc != null && doc.isOpen()) {
                    doc.close();
                }
            }

            JOptionPane.showMessageDialog(null, "Reporte guardado en " + outputFile);
        }
    }

    public static void registroCitatorios() {
        JFileChooser fileChooser = new JFileChooser();
        // Establecer el nombre de archivo predeterminado y la extensión
        String defaultFileName = "Registro de citatorios.pdf";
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

            Document doc = new Document();
            try {
                // Inicializar el escritor PDF
                PdfWriter.getInstance(doc, new FileOutputStream(outputFile));

                doc.open();

                PdfPTable tabla = new PdfPTable(5);
                tabla.addCell("Código");
                tabla.addCell("Alumno");
                tabla.addCell("Grupo");
                tabla.addCell("Emisión");
                tabla.addCell("Cita");

                Conecta cc = new Conecta();
                Connection cn = cc.conexion();
                String SSQL = "SELECT * FROM citatorio";
                PreparedStatement pst = cn.prepareStatement(SSQL);
                ResultSet rs = pst.executeQuery();

                while (rs.next()) {
                    tabla.addCell(rs.getString(1));
                    tabla.addCell(rs.getString(2));
                    tabla.addCell(rs.getString(3));
                    tabla.addCell(rs.getString(4));
                    tabla.addCell(rs.getString(5));
                }

                doc.add(tabla);

            } catch (DocumentException | SQLException e) {
                e.printStackTrace();
            } catch (FileNotFoundException ex) {
                Logger.getLogger(Records.class.getName()).log(Level.SEVERE, null, ex);
            } finally {
                // Cerrar el documento
                if (doc != null && doc.isOpen()) {
                    doc.close();
                }
            }
            JOptionPane.showMessageDialog(null, "Reporte guardado en " + outputFile);
        }
    }

    public static void registroReportesGrupo() {
        JFileChooser fileChooser = new JFileChooser();
        // Establecer el nombre de archivo predeterminado y la extensión
        String defaultFileName = "Registro de reportes del grupo " + RReports.grp + ".pdf";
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

            Document doc = new Document();
            try {
                // Inicializar el escritor PDF
                PdfWriter.getInstance(doc, new FileOutputStream(outputFile));

                doc.open();

                PdfPTable tabla = new PdfPTable(5);
                tabla.addCell("Código");
                tabla.addCell("Alumno");
                tabla.addCell("Grupo");
                tabla.addCell("Incidencia");
                tabla.addCell("Fecha");

                Conecta cc = new Conecta();
                Connection cn = cc.conexion();
                String SSQL = "SELECT * FROM reporte where grupo = " + RReports.grp;
                PreparedStatement pst = cn.prepareStatement(SSQL);
                ResultSet rs = pst.executeQuery();

                while (rs.next()) {
                    tabla.addCell(rs.getString(1));
                    tabla.addCell(rs.getString(2));
                    tabla.addCell(rs.getString(3));
                    tabla.addCell(rs.getString(4));
                    tabla.addCell(rs.getString(5));
                }

                doc.add(tabla);

            } catch (DocumentException | SQLException e) {
                e.printStackTrace();
            } catch (FileNotFoundException ex) {
                Logger.getLogger(Records.class.getName()).log(Level.SEVERE, null, ex);
            } finally {
                // Cerrar el documento
                if (doc != null && doc.isOpen()) {
                    doc.close();
                }
            }

            JOptionPane.showMessageDialog(null, "Registro guardado en " + outputFile);
        }
    }

    public static void registroReportesAlumno() {
        JFileChooser fileChooser = new JFileChooser();
        // Establecer el nombre de archivo predeterminado y la extensión
        String defaultFileName = "Registro de reportes de " + RReports.std + ".pdf";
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

            Document doc = new Document();
            try {
                // Inicializar el escritor PDF
                PdfWriter.getInstance(doc, new FileOutputStream(outputFile));

                doc.open();

                PdfPTable tabla = new PdfPTable(5);
                tabla.addCell("Código");
                tabla.addCell("Alumno");
                tabla.addCell("Grupo");
                tabla.addCell("Incidencia");
                tabla.addCell("Fecha");

                Conecta cc = new Conecta();
                Connection cn = cc.conexion();
                String SSQL = "SELECT * FROM reporte where alumno = '" + RReports.std + "'";
                PreparedStatement pst = cn.prepareStatement(SSQL);
                ResultSet rs = pst.executeQuery();

                while (rs.next()) {
                    tabla.addCell(rs.getString(1));
                    tabla.addCell(rs.getString(2));
                    tabla.addCell(rs.getString(3));
                    tabla.addCell(rs.getString(4));
                    tabla.addCell(rs.getString(5));
                }

                doc.add(tabla);

            } catch (DocumentException | SQLException e) {
                e.printStackTrace();
            } catch (FileNotFoundException ex) {
                Logger.getLogger(Records.class.getName()).log(Level.SEVERE, null, ex);
            } finally {
                // Cerrar el documento
                if (doc != null && doc.isOpen()) {
                    doc.close();
                }
            }

            JOptionPane.showMessageDialog(null, "Registro guardado en " + outputFile);
        }
    }

    public static void registroReportesFecha() {
        JFileChooser fileChooser = new JFileChooser();
        // Establecer el nombre de archivo predeterminado y la extensión
        String defaultFileName = "Registro de reportes del " + RReports.d1 + " al " + RReports.d2 + ".pdf";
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

            Document doc = new Document();
            try {
                // Inicializar el escritor PDF
                PdfWriter.getInstance(doc, new FileOutputStream(outputFile));

                doc.open();

                PdfPTable tabla = new PdfPTable(5);
                tabla.addCell("Código");
                tabla.addCell("Alumno");
                tabla.addCell("Grupo");
                tabla.addCell("Incidencia");
                tabla.addCell("Fecha");

                Conecta cc = new Conecta();
                Connection cn = cc.conexion();
                String SSQL = "SELECT * FROM reporte where fecha between '" + RReports.d1 + "' and '" + RReports.d2 + "'";
                PreparedStatement pst = cn.prepareStatement(SSQL);
                ResultSet rs = pst.executeQuery();

                while (rs.next()) {
                    tabla.addCell(rs.getString(1));
                    tabla.addCell(rs.getString(2));
                    tabla.addCell(rs.getString(3));
                    tabla.addCell(rs.getString(4));
                    tabla.addCell(rs.getString(5));
                }

                doc.add(tabla);

            } catch (DocumentException | SQLException e) {
                e.printStackTrace();
            } catch (FileNotFoundException ex) {
                Logger.getLogger(Records.class.getName()).log(Level.SEVERE, null, ex);
            } finally {
                // Cerrar el documento
                if (doc != null && doc.isOpen()) {
                    doc.close();
                }
            }

            JOptionPane.showMessageDialog(null, "Registro guardado en " + outputFile);
        }
    }

    public static void registroCitatoriosGrupo() {
        JFileChooser fileChooser = new JFileChooser();
        // Establecer el nombre de archivo predeterminado y la extensión
        String defaultFileName = "Registro de citatorios del grupo " + RCitations.grp + ".pdf";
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

            Document doc = new Document();
            try {
                // Inicializar el escritor PDF
                PdfWriter.getInstance(doc, new FileOutputStream(outputFile));

                doc.open();

                PdfPTable tabla = new PdfPTable(5);
                tabla.addCell("Código");
                tabla.addCell("Alumno");
                tabla.addCell("Grupo");
                tabla.addCell("Emisión");
                tabla.addCell("Cita");

                Conecta cc = new Conecta();
                Connection cn = cc.conexion();
                String SSQL = "SELECT * FROM citatorio where grupo = " + RCitations.grp;
                PreparedStatement pst = cn.prepareStatement(SSQL);
                ResultSet rs = pst.executeQuery();

                while (rs.next()) {
                    tabla.addCell(rs.getString(1));
                    tabla.addCell(rs.getString(2));
                    tabla.addCell(rs.getString(3));
                    tabla.addCell(rs.getString(4));
                    tabla.addCell(rs.getString(5));
                }

                doc.add(tabla);

            } catch (DocumentException | SQLException e) {
                e.printStackTrace();
            } catch (FileNotFoundException ex) {
                Logger.getLogger(Records.class.getName()).log(Level.SEVERE, null, ex);
            } finally {
                // Cerrar el documento
                if (doc != null && doc.isOpen()) {
                    doc.close();
                }
            }

            JOptionPane.showMessageDialog(null, "Registro guardado en " + outputFile);
        }
    }

    public static void registroCitatoriosAlumno() {
        JFileChooser fileChooser = new JFileChooser();
        // Establecer el nombre de archivo predeterminado y la extensión
        String defaultFileName = "Registro de citatorios de " + RCitations.std + ".pdf";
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

            Document doc = new Document();
            try {
                // Inicializar el escritor PDF
                PdfWriter.getInstance(doc, new FileOutputStream(outputFile));

                doc.open();

                PdfPTable tabla = new PdfPTable(5);
                tabla.addCell("Código");
                tabla.addCell("Alumno");
                tabla.addCell("Grupo");
                tabla.addCell("Emisión");
                tabla.addCell("Cita");

                Conecta cc = new Conecta();
                Connection cn = cc.conexion();
                String SSQL = "SELECT * FROM citatorio where alumno = '" + RCitations.std + "'";
                PreparedStatement pst = cn.prepareStatement(SSQL);
                ResultSet rs = pst.executeQuery();

                while (rs.next()) {
                    tabla.addCell(rs.getString(1));
                    tabla.addCell(rs.getString(2));
                    tabla.addCell(rs.getString(3));
                    tabla.addCell(rs.getString(4));
                    tabla.addCell(rs.getString(5));
                }

                doc.add(tabla);

            } catch (DocumentException | SQLException e) {
                e.printStackTrace();
            } catch (FileNotFoundException ex) {
                Logger.getLogger(Records.class.getName()).log(Level.SEVERE, null, ex);
            } finally {
                // Cerrar el documento
                if (doc != null && doc.isOpen()) {
                    doc.close();
                }
            }

            JOptionPane.showMessageDialog(null, "Registro guardado en " + outputFile);
        }
    }

    public static void registroCitatoriosFecha() {
        JFileChooser fileChooser = new JFileChooser();
        // Establecer el nombre de archivo predeterminado y la extensión
        String defaultFileName = "Registro de citatorios del " + RCitations.d1 + " al " + RCitations.d2 + ".pdf";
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

            Document doc = new Document();
            try {
                // Inicializar el escritor PDF
                PdfWriter.getInstance(doc, new FileOutputStream(outputFile));

                doc.open();

                PdfPTable tabla = new PdfPTable(5);
                tabla.addCell("Código");
                tabla.addCell("Alumno");
                tabla.addCell("Grupo");
                tabla.addCell("Emisión");
                tabla.addCell("Cita");

                Conecta cc = new Conecta();
                Connection cn = cc.conexion();
                String SSQL = "SELECT * FROM citatorio where fecha between '" + RCitations.d1 + "' and '" + RCitations.d2 + "'";
                PreparedStatement pst = cn.prepareStatement(SSQL);
                ResultSet rs = pst.executeQuery();

                while (rs.next()) {
                    tabla.addCell(rs.getString(1));
                    tabla.addCell(rs.getString(2));
                    tabla.addCell(rs.getString(3));
                    tabla.addCell(rs.getString(4));
                    tabla.addCell(rs.getString(5));
                }

                doc.add(tabla);

            } catch (DocumentException | SQLException e) {
                e.printStackTrace();
            } catch (FileNotFoundException ex) {
                Logger.getLogger(Records.class.getName()).log(Level.SEVERE, null, ex);
            } finally {
                // Cerrar el documento
                if (doc != null && doc.isOpen()) {
                    doc.close();
                }
            }

            JOptionPane.showMessageDialog(null, "Registro guardado en " + outputFile);
        }
    }
}
