package com.globaldocs.app;

import com.globaldocs.factory.ArgentinaDocumentFactory;
import com.globaldocs.factory.ChileDocumentFactory;
import com.globaldocs.factory.ColombiaDocumentFactory;
import com.globaldocs.factory.DocumentFactory;
import com.globaldocs.factory.MexicoDocumentFactory;
import com.globaldocs.model.Country;
import com.globaldocs.model.Document;
import com.globaldocs.model.DocumentProcessingException;
import com.globaldocs.model.DocumentType;
import com.globaldocs.model.DocumentValidationException;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * Main GUI for the GlobalDocs Solutions document processing system.
 * All visible text is in Spanish as required.
 */
public class MainGUI extends JFrame {

    private final JComboBox<Country> countryComboBox;
    private final JComboBox<DocumentType> documentTypeComboBox;
    private final DefaultListModel<String> filesListModel;
    private final JList<String> filesList;
    private final JTextArea logTextArea;

    private final List<File> selectedFiles = new ArrayList<>();

    public MainGUI() {
        super("GlobalDocs Solutions - Procesador de Documentos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        // Top controls panel
        JPanel controlsPanel = new JPanel();
        controlsPanel.setLayout(new GridBagLayout());
        controlsPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Country selector
        gbc.gridx = 0;
        gbc.gridy = 0;
        controlsPanel.add(new JLabel("País:"), gbc);

        gbc.gridx = 1;
        countryComboBox = new JComboBox<>(Country.values());
        controlsPanel.add(countryComboBox, gbc);

        // Document type selector
        gbc.gridx = 0;
        gbc.gridy = 1;
        controlsPanel.add(new JLabel("Tipo de documento:"), gbc);

        gbc.gridx = 1;
        documentTypeComboBox = new JComboBox<>(DocumentType.values());
        controlsPanel.add(documentTypeComboBox, gbc);

        // Buttons panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton uploadButton = new JButton("Seleccionar archivos...");
        JButton processButton = new JButton("Procesar lote");
        JButton clearButton = new JButton("Limpiar selección");
        buttonsPanel.add(uploadButton);
        buttonsPanel.add(processButton);
        buttonsPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        controlsPanel.add(buttonsPanel, gbc);

        // Selected files list
        filesListModel = new DefaultListModel<>();
        filesList = new JList<>(filesListModel);
        JScrollPane filesScrollPane = new JScrollPane(filesList);
        filesScrollPane.setBorder(BorderFactory.createTitledBorder("Archivos seleccionados"));

        // Log area
        logTextArea = new JTextArea();
        logTextArea.setEditable(false);
        logTextArea.setLineWrap(true);
        logTextArea.setWrapStyleWord(true);
        JScrollPane logScrollPane = new JScrollPane(logTextArea);
        logScrollPane.setBorder(BorderFactory.createTitledBorder("Consola de procesamiento"));

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, filesScrollPane, logScrollPane);
        splitPane.setResizeWeight(0.4);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(controlsPanel, BorderLayout.NORTH);
        getContentPane().add(splitPane, BorderLayout.CENTER);

        // Button actions
        uploadButton.addActionListener(this::onSelectFiles);
        processButton.addActionListener(this::onProcessBatch);
        clearButton.addActionListener(this::onClearSelection);
    }

    private void onSelectFiles(ActionEvent event) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Seleccionar archivos para procesar");
        chooser.setMultiSelectionEnabled(true);
        chooser.setFileFilter(new FileNameExtensionFilter(
                "Documentos soportados (.pdf, .doc, .docx, .md, .csv, .txt, .xlsx)",
                "pdf", "doc", "docx", "md", "csv", "txt", "xlsx"
        ));
        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File[] files = chooser.getSelectedFiles();
            for (File file : files) {
                if (!selectedFiles.contains(file)) {
                    selectedFiles.add(file);
                    filesListModel.addElement(file.getAbsolutePath());
                }
            }
            appendLog("Se han agregado " + files.length + " archivo(s) a la lista.");
        }
    }

    private void onProcessBatch(ActionEvent event) {
        if (selectedFiles.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "No hay archivos seleccionados para procesar.",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Country country = (Country) countryComboBox.getSelectedItem();
        DocumentType documentType = (DocumentType) documentTypeComboBox.getSelectedItem();
        if (country == null || documentType == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Debe seleccionar un país y un tipo de documento.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        DocumentFactory factory = createFactory(country);
        appendLog("Iniciando procesamiento por lotes para " + country.getDisplayNameSpanish()
                + " y tipo \"" + documentType.getDisplayNameSpanish() + "\".");

        for (File file : selectedFiles) {
            String fileName = file.getName();
            try {
                Document document = factory.createDocument(documentType, file);
                document.validate();
                document.process();
                appendLog("[" + country.getDisplayNameSpanish() + "] Archivo \"" + fileName + "\" procesado correctamente.");
            } catch (DocumentValidationException e) {
                appendLog("[" + country.getDisplayNameSpanish() + "] Error al validar el archivo \"" + fileName + "\".");
                e.printStackTrace();
            } catch (DocumentProcessingException e) {
                appendLog("[" + country.getDisplayNameSpanish() + "] Error al procesar el archivo \"" + fileName + "\".");
                e.printStackTrace();
            } catch (Exception e) {
                appendLog("[" + country.getDisplayNameSpanish() + "] Error inesperado con el archivo \"" + fileName + "\".");
                e.printStackTrace();
            }
        }

        appendLog("Procesamiento por lotes finalizado.");
    }

    private void onClearSelection(ActionEvent event) {
        selectedFiles.clear();
        filesListModel.clear();
        appendLog("La selección de archivos ha sido limpiada.");
    }

    private void appendLog(String message) {
        logTextArea.append(message + System.lineSeparator());
        logTextArea.setCaretPosition(logTextArea.getDocument().getLength());
    }

    private DocumentFactory createFactory(Country country) {
        switch (country) {
            case COLOMBIA:
                return new ColombiaDocumentFactory();
            case MEXICO:
                return new MexicoDocumentFactory();
            case ARGENTINA:
                return new ArgentinaDocumentFactory();
            case CHILE:
                return new ChileDocumentFactory();
            default:
                // Fallback, should not occur with current enum values
                return new ColombiaDocumentFactory();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Use system look and feel for better integration
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
            }
            MainGUI gui = new MainGUI();
            gui.setVisible(true);
        });
    }
}

