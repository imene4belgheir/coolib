package library;

import java.awt.Color;
import java.awt.Font;
import java.awt.HeadlessException;
import java.util.List;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.DOMException;
import org.xml.sax.SAXException;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author Mon-PC
 */
public class Main_window extends javax.swing.JFrame {
private String searchCriteria; // Selected search criteria (title, author, etc.)
    private String searchTerm; 
    /**
     * Creates new form Main_window
     */
    
    private void deleteSelectedBooks() {
    try {
        // Create a new DocumentBuilderFactory and DocumentBuilder
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        DocumentBuilder db = dbf.newDocumentBuilder();

        // Parse the XML file
        Document doc = db.parse(new File("C:\\Users\\Mon-PC\\OneDrive\\Documentos\\NetBeansProjects\\Library\\src\\library\\server\\library.xml")); // Replace with your actual XML file path

        // Get the root element (assuming it's "library")
        Element rootElement = doc.getDocumentElement();

        // Get all "book" elements
        NodeList bookNodes = rootElement.getElementsByTagName("book");
       for (int i = bookNodes.getLength() - 1; i >= 0; i--) { 
                Element bookElement = (Element) bookNodes.item(i);
                if ((boolean) books.getModel().getValueAt(i, 0)) {
                    rootElement.removeChild(bookElement);
                }
            }
        // Save changes to the XML file
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer();
        DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(new File("C:\\Users\\Mon-PC\\OneDrive\\Documentos\\NetBeansProjects\\Library\\src\\library\\server\\library.xml")); // Replace with your actual XML file path
        transformer.transform(source, result);
        // Refresh the table to reflect the changes
        populateTable(); // Call populateTable again to update the table data and renderer states
        JOptionPane.showMessageDialog(this, "Selected books deleted successfully!");
    } catch (HeadlessException | IOException | ParserConfigurationException | TransformerException | DOMException | SAXException e) {
        JOptionPane.showMessageDialog(this, "Error deleting books: " + e.getMessage());
    }
}
    
    
   private void filterBooks() {
  try {
    // Create a DocumentBuilderFactory object
    DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
    // Create a DocumentBuilder object
    DocumentBuilder db = dbf.newDocumentBuilder();
    // Parse the XML file
    Document doc = db.parse("C:\\Users\\Mon-PC\\OneDrive\\Documentos\\NetBeansProjects\\Library\\src\\library\\server\\library.xml"); // Replace with your actual XML file path

    // Get the root element (assuming it's "library")
    Element rootElement = doc.getDocumentElement();

    // Get all "book" elements
    NodeList bookNodes = rootElement.getElementsByTagName("book");

    // Create a temporary list to store filtered books
    List<String> myList = new ArrayList<>();
    List<Object[]> filteredBooks = new ArrayList<>();
    searchCriteria = (String) search_filter.getSelectedItem();
    searchTerm = fTextField32.getText();

    // Loop through each book element and check for matches
    for (int i = 0; i < bookNodes.getLength(); i++) {
      Element bookElement = (Element) bookNodes.item(i);

      // Get book details with null checks
      String title = "";
      if (bookElement.getElementsByTagName("title").item(0) != null) {
        title = bookElement.getElementsByTagName("title").item(0).getTextContent();
      }
      String author = "";
      if (bookElement.getElementsByTagName("author").item(0) != null) {
        author = bookElement.getElementsByTagName("author").item(0).getTextContent();
      }
      String genre = "";
      if (bookElement.getElementsByTagName("genre").item(0) != null) {
        genre = bookElement.getElementsByTagName("genre").item(0).getTextContent();
      }
      String year = "";
      if (bookElement.getElementsByTagName("year").item(0) != null) {
        year = bookElement.getElementsByTagName("year").item(0).getTextContent();
      }
      // Check if the book matches the search criteria
      boolean isMatch = false;
      title = "";
if (bookElement.getElementsByTagName("title").item(0) != null) {
  title = bookElement.getElementsByTagName("title").item(0).getTextContent();
}
      switch (searchCriteria) {
        case "Title":
          isMatch = title.toLowerCase().contains(searchTerm.toLowerCase());
          break;
        case "Author":
          isMatch = author.toLowerCase().contains(searchTerm.toLowerCase());
          break;
        case "Genre":
          isMatch = genre.toLowerCase().contains(searchTerm.toLowerCase());
          break;
        case "Year":
          isMatch = year.equals(searchTerm);
          break;
      }

      // If a match is found, add the book data to the filtered list
      if (isMatch) {
        filteredBooks.add(new Object[]{bookElement.getAttribute("ISBN"), title, author, genre, year});
      }
    }

    // Set the JTable model with the filtered data
    books.setModel(new javax.swing.table.DefaultTableModel(
      filteredBooks.toArray(new Object[filteredBooks.size()][5]), // Assuming 5 columns
      new String[]{"ISBN", "Title", "Author", "Genre", "Year"}
    ));
  } catch (Exception e) {
    e.printStackTrace();
    // Handle potential parsing errors
    System.out.println("Error reading XML file: " + e.getMessage());
  }
}

    private void populateTable() {
    try {
        // Create a DocumentBuilderFactory object
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        // Create a DocumentBuilder object
        DocumentBuilder db = dbf.newDocumentBuilder();
        // Parse the XML file
        Document doc = db.parse("C:\\Users\\Mon-PC\\OneDrive\\Documentos\\NetBeansProjects\\Library\\src\\library\\server\\library.xml"); // Replace with your actual XML file path

        // Get the root element (assuming it's "library")
        Element rootElement = doc.getDocumentElement();

        // Get all "book" elements
        NodeList bookNodes = rootElement.getElementsByTagName("book");

        // Create a 2D array to store book data
        Object[][] bookData = new Object[bookNodes.getLength()][6]; // Increase the size to 6

        // Loop through each book element and extract data
        for (int i = 0; i < bookNodes.getLength(); i++) {
            Element bookElement = (Element) bookNodes.item(i);

            // Get book details (assuming element names)
            String isbn = bookElement.getAttribute("ISBN");
            String title = bookElement.getElementsByTagName("title").item(0).getTextContent();
            String author = bookElement.getElementsByTagName("author").item(0).getTextContent();
            String genre = bookElement.getElementsByTagName("genre").item(0).getTextContent();
            String year = bookElement.getElementsByTagName("year").item(0).getTextContent();
            
            // Set Boolean.TRUE or Boolean.FALSE based on your logic for the checkbox column
             bookData[i] = new Object[]{Boolean.FALSE, isbn, title, author, genre, year};
                books.getColumnModel().getColumn(i).setCellRenderer(new CheckBoxRenderer(books)); // Set custom renderer for the checkbox column

                // Ensure getColumnClass returns Boolean.class for the checkbox column:
                books.getModel().getColumnClass(i);
        }
        // Set the JTable model with the extracted data


        // Set the JTable model with the extracted data
        books.setModel(new javax.swing.table.DefaultTableModel(
                bookData,
                new String[]{"", "ISBN", "Title", "Author", "Genre", "Year"}
        ) {
            @Override
            public Class<?> getColumnClass(int column) {
                switch (column) {
                    case 0:
                        return Boolean.class;
                    default:
                        return String.class;
                }
            }
        });

        books.getColumnModel().getColumn(0).setCellRenderer(new CheckBoxRenderer(books));

    } catch (IOException | ParserConfigurationException | DOMException | SAXException e) {
        // Handle potential parsing errors
        System.out.println("Error reading XML file: " + e.getMessage());
    }
}

    public Main_window() {
        initComponents();
        x_icon.setVisible(false);
        search_filter.setOpaque(true);
        search_filter.setBackground(Color.WHITE);
        search_filter.setForeground(Color.BLACK);
        Color color= new Color(58,12,54);
        search_filter.setBorder(BorderFactory.createLineBorder(color));
        populateTable();
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
centerRenderer.setHorizontalAlignment(JLabel.CENTER);
books.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
books.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
books.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
books.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
books.getColumnModel().getColumn(5).setCellRenderer(centerRenderer);
books.getColumnModel().getColumn(0).setPreferredWidth(10);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        add = new library.Fbutton1();
        edit = new library.Fbutton1();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        loop_icon = new javax.swing.JLabel();
        x_icon = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        books = new javax.swing.JTable();
        search_filter = new javax.swing.JComboBox<>();
        fTextField32 = new udesign.FTextField3();
        fbutton31 = new library.Fbutton3();
        jCheckBox1 = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(58, 12, 54));

        add.setIcon(new javax.swing.ImageIcon(getClass().getResource("/library/add_icon.png"))); // NOI18N
        add.setText("  Add a book");
        add.setFont(new java.awt.Font("Leelawadee UI", 1, 14)); // NOI18N
        add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addActionPerformed(evt);
            }
        });

        edit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/library/edit_icon.png"))); // NOI18N
        edit.setText("  Edit a book");
        edit.setFont(new java.awt.Font("Leelawadee UI", 1, 14)); // NOI18N
        edit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editActionPerformed(evt);
            }
        });

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/library/liblogo.png"))); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(edit, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(add, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(30, 30, 30))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addGap(29, 29, 29)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(add, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(edit, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(223, 223, 223))
        );

        jLabel2.setFont(new java.awt.Font("Buycat", 0, 60)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(58, 12, 54));
        jLabel2.setText("<cool*lib>");

        loop_icon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/library/loop_icon.png"))); // NOI18N
        loop_icon.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                loop_iconMouseClicked(evt);
            }
        });

        x_icon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/library/x_icon.png"))); // NOI18N
        x_icon.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                x_iconMouseClicked(evt);
            }
        });

        books.setFont(new java.awt.Font("Leelawadee UI", 0, 14)); // NOI18N
        books.setForeground(new java.awt.Color(58, 12, 54));
        books.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "", "ISBN", "Title", "Author", "Genre", "Year"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        books.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        books.setGridColor(new java.awt.Color(255, 255, 255));
        books.setRowHeight(30);
        books.setSelectionBackground(new java.awt.Color(255, 255, 255));
        books.setShowVerticalLines(true);
        books.getTableHeader().setResizingAllowed(false);
        jScrollPane1.setViewportView(books);
        if (books.getColumnModel().getColumnCount() > 0) {
            books.getColumnModel().getColumn(0).setMinWidth(10);
            books.getColumnModel().getColumn(0).setPreferredWidth(10);
            books.getColumnModel().getColumn(0).setMaxWidth(10);
            books.getColumnModel().getColumn(1).setResizable(false);
            books.getColumnModel().getColumn(2).setResizable(false);
            books.getColumnModel().getColumn(3).setResizable(false);
            books.getColumnModel().getColumn(4).setResizable(false);
            books.getColumnModel().getColumn(5).setResizable(false);
        }

        search_filter.setFont(new java.awt.Font("Leelawadee UI", 0, 14)); // NOI18N
        search_filter.setForeground(new java.awt.Color(58, 12, 54));
        search_filter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Title", "Author", "Genre", "Year" }));
        search_filter.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(58, 12, 54), 2, true));
        search_filter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                search_filterActionPerformed(evt);
            }
        });

        fTextField32.setForeground(new java.awt.Color(58, 12, 54));

        fbutton31.setIcon(new javax.swing.ImageIcon(getClass().getResource("/library/delete_icon.png"))); // NOI18N
        fbutton31.setText("  Delete");
        fbutton31.setFont(new java.awt.Font("Leelawadee UI", 1, 14)); // NOI18N
        fbutton31.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fbutton31ActionPerformed(evt);
            }
        });

        jCheckBox1.setBackground(new java.awt.Color(255, 255, 255));
        jCheckBox1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jCheckBox1.setForeground(new java.awt.Color(58, 12, 54));
        jCheckBox1.setText("  Select all");
        jCheckBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 101, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(126, 126, 126)
                        .addComponent(jLabel2))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                            .addComponent(search_filter, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(fTextField32, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(15, 15, 15)
                            .addComponent(loop_icon, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(x_icon, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(13, 13, 13))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(jCheckBox1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(fbutton31, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 527, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(89, 89, 89))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(54, 54, 54)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(search_filter, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(loop_icon, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(x_icon, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(fTextField32, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(fbutton31, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jCheckBox1))
                .addContainerGap(35, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void loop_iconMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_loop_iconMouseClicked
        // TODO add your handling code here:
        loop_icon.addMouseListener(new MouseAdapter() {
    @Override
    public void mouseClicked(MouseEvent e) {
        filterBooks();
    }
});

        x_icon.setVisible(true);
    }//GEN-LAST:event_loop_iconMouseClicked

    private void x_iconMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_x_iconMouseClicked
        // TODO add your handling code here:
            searchCriteria = null;
            searchTerm = "";
                // Repopulate the table with all books
                populateTable(); // Call your method to populate the table with all books

                // Hide the x_icon
                x_icon.setVisible(false);
    }//GEN-LAST:event_x_iconMouseClicked

    private void addActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addActionPerformed
        // TODO add your handling code here:
        Add add_book= new Add();
        add_book.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_addActionPerformed

    private void editActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editActionPerformed
        // TODO add your handling code here:
         Edit edit_book= new Edit();
        edit_book.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_editActionPerformed


    private void search_filterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_search_filterActionPerformed
        // TODO add your handling code here:
        filterBooks();
    }//GEN-LAST:event_search_filterActionPerformed

    private void fbutton31ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fbutton31ActionPerformed
        // TODO add your handling code here:
           deleteSelectedBooks();
    }//GEN-LAST:event_fbutton31ActionPerformed

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox1ActionPerformed
        // TODO add your handling code here:
        for (int i = 0; i < books.getRowCount(); i++) {
                    books.setValueAt(true, i, 0);
                }
        if(jCheckBox1.isSelected()==false){
        for (int i = 0; i < books.getRowCount(); i++) {
                    books.setValueAt(false, i, 0);
                }
        }
        
    }//GEN-LAST:event_jCheckBox1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Main_window.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Main_window.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Main_window.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Main_window.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
       
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private library.Fbutton1 add;
    private javax.swing.JTable books;
    private library.Fbutton1 edit;
    private udesign.FTextField3 fTextField32;
    private library.Fbutton3 fbutton31;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel loop_icon;
    private javax.swing.JComboBox<String> search_filter;
    private javax.swing.JLabel x_icon;
    // End of variables declaration//GEN-END:variables
}
