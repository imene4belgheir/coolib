/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package library;

import java.awt.HeadlessException;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.table.TableModel;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;


/**
 *
 * @author Mon-PC
 */
public class delete extends javax.swing.JFrame {

    /**
     * Creates new form delete
     */
    private String searchCriteria; // Selected search criteria (title, author, etc.)
    private String searchTerm; 
    private List<String> selectedBooks = new ArrayList<>();
    private Map<Integer, Integer> bookIndexMap = new HashMap<>();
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


      if (isMatch) {
        filteredBooks.add(new Object[]{Boolean.FALSE, bookElement.getAttribute("ISBN"), title, author, genre, year});
      }
    }

    // Set the JTable model with the filtered data
    books.setModel(new javax.swing.table.DefaultTableModel(
      filteredBooks.toArray(new Object[filteredBooks.size()][6]), // Assuming 6 columns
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
    public delete()  {
        initComponents();
        populateTable();
                x_icon.setVisible(false);
                books.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getSource() instanceof JCheckBox) {
                    int row = books.rowAtPoint(e.getPoint());
                    JCheckBox checkbox = (JCheckBox) e.getSource();
                    String isbn = (String) books.getModel().getValueAt(row, 1); // Assuming ISBN is in the second column
                    // Update the list of selected books based on the checkbox state
                    if (checkbox.isSelected()) {
                        selectedBooks.add(isbn);
                    } else {
                        selectedBooks.remove(isbn);
                    }
                }
            }
        });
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
        jLabel2 = new javax.swing.JLabel();
        loop_icon = new javax.swing.JLabel();
        x_icon = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        books = new javax.swing.JTable();
        search_filter = new javax.swing.JComboBox<>();
        fTextField32 = new udesign.FTextField3();
        back2 = new library.Fbutton1();
        deletebtn = new library.Fbutton2();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Leelawadee UI", 1, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(58, 12, 54));
        jLabel2.setText("Delete a book");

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

        books.setForeground(new java.awt.Color(58, 12, 54));
        books.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                { new Boolean(false), null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "", "ISBN", "Title", "Author", "Genre", "Year", "Title 7"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                true, true, false, false, false, false, false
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
        books.setSelectionBackground(new java.awt.Color(255, 255, 255));
        jScrollPane1.setViewportView(books);
        if (books.getColumnModel().getColumnCount() > 0) {
            books.getColumnModel().getColumn(0).setResizable(false);
            books.getColumnModel().getColumn(0).setPreferredWidth(20);
            books.getColumnModel().getColumn(0).setHeaderValue("");
            books.getColumnModel().getColumn(1).setHeaderValue("ISBN");
            books.getColumnModel().getColumn(2).setHeaderValue("Title");
            books.getColumnModel().getColumn(3).setHeaderValue("Author");
            books.getColumnModel().getColumn(4).setHeaderValue("Genre");
            books.getColumnModel().getColumn(5).setHeaderValue("Year");
            books.getColumnModel().getColumn(6).setHeaderValue("Title 7");
        }

        search_filter.setFont(new java.awt.Font("Leelawadee UI", 0, 14)); // NOI18N
        search_filter.setForeground(new java.awt.Color(58, 12, 54));
        search_filter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Title", "Author", "Genre", "Year" }));
        search_filter.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(58, 12, 54), 2, true));

        fTextField32.setForeground(new java.awt.Color(58, 12, 54));

        back2.setText("Back");
        back2.setFont(new java.awt.Font("Leelawadee UI", 1, 14)); // NOI18N
        back2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                back2ActionPerformed(evt);
            }
        });

        deletebtn.setText("Delete");
        deletebtn.setFont(new java.awt.Font("Leelawadee UI", 1, 14)); // NOI18N
        deletebtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deletebtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(75, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(back2, javax.swing.GroupLayout.PREFERRED_SIZE, 255, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(deletebtn, javax.swing.GroupLayout.PREFERRED_SIZE, 255, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(65, 65, 65))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 527, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(66, 66, 66)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(search_filter, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(fTextField32, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(15, 15, 15)
                                .addComponent(loop_icon, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(x_icon, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(74, 74, 74))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(57, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(search_filter, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(loop_icon, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(x_icon, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(fTextField32, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(27, 27, 27)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(back2, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(deletebtn, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void loop_iconMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_loop_iconMouseClicked
        // TODO add your handling code here:
         x_icon.setVisible(true);
        loop_icon.addMouseListener(new MouseAdapter() {
    @Override
    public void mouseClicked(MouseEvent e) {
        filterBooks();  }
});
    }//GEN-LAST:event_loop_iconMouseClicked

    private void x_iconMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_x_iconMouseClicked
        // TODO add your handling code here:
        searchCriteria = null;
            searchTerm = "";
            fTextField32.setText("");
                // Repopulate the table with all books
                populateTable(); // Call your method to populate the table with all books

                // Hide the x_icon
        x_icon.setVisible(false);
    }//GEN-LAST:event_x_iconMouseClicked

    private void back2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_back2ActionPerformed
        // TODO add your handling code here:
          Main_window win= new Main_window();
        win.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_back2ActionPerformed

    private void deletebtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deletebtnActionPerformed
        // TODO add your handling code here:
        deleteSelectedBooks();
    }//GEN-LAST:event_deletebtnActionPerformed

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
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(delete.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new delete().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private library.Fbutton1 back2;
    private javax.swing.JTable books;
    private library.Fbutton2 deletebtn;
    private udesign.FTextField3 fTextField32;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel loop_icon;
    private javax.swing.JComboBox<String> search_filter;
    private javax.swing.JLabel x_icon;
    // End of variables declaration//GEN-END:variables
}
