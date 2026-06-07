package studyvault;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;
import java.sql.Statement;
import java.io.FileWriter;
import java.io.BufferedWriter;

public class Dashboard extends JFrame {

    private String username;

    private JPanel workspacePanel;

    private JTable resourceTable;

    public Dashboard(String username) {

        this.username = username;

        setTitle("StudyVault - Smart Academic Knowledge Manager");

        setSize(1100, 700);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        createTopPanel();

        createLeftPanel();

        createWorkspace();

        createBottomPanel();

        showAllResources();

        setVisible(true);
    }

    private void createTopPanel() {

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        10,
                        10,
                        10,
                        10
                )
        );

        JLabel welcomeLabel =
                new JLabel(
                        "Welcome, " + username
                );

        welcomeLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        20
                )
        );

        JLabel title =
                new JLabel(
                        "StudyVault",
                        SwingConstants.CENTER
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        30
                )
        );

        JTextField searchField =
                new JTextField(20);

        JButton searchButton =
                new JButton("Search");

        searchButton.addActionListener(
                e -> {

                    String keyword =
                            searchField.getText().trim();

                    if(!keyword.isEmpty()) {

                        searchResources(keyword);
                    }
                }
        );

        JPanel searchPanel =
                new JPanel();

        searchPanel.add(
                new JLabel("Search:")
        );

        searchPanel.add(searchField);

        searchPanel.add(searchButton);

        topPanel.add(
                welcomeLabel,
                BorderLayout.WEST
        );

        topPanel.add(
                title,
                BorderLayout.CENTER
        );

        topPanel.add(
                searchPanel,
                BorderLayout.EAST
        );

        add(
                topPanel,
                BorderLayout.NORTH
        );
    }

    private void createLeftPanel() {

        JPanel leftPanel =
                new JPanel(
                        new GridLayout(
                                6,
                                1,
                                5,
                                5
                        )
                );

        leftPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Subjects"
                )
        );

        String[] subjects = {
                "All Resources",
                "Java",
                "DAA",
                "AI",
                "DBMS",
                "OS"
        };

        for(String subject : subjects) {

            JButton button =
                    new JButton(subject);

            button.addActionListener(
                    e -> {

                        if(subject.equals(
                                "All Resources"
                        )) {

                            showAllResources();
                        }
                        else {

                            showResourcesBySubject(
                                    subject
                            );
                        }
                    }
            );

            leftPanel.add(button);
        }

        add(
                leftPanel,
                BorderLayout.WEST
        );
    }

    private void createWorkspace() {

        workspacePanel =
                new JPanel(
                        new BorderLayout()
                );

        workspacePanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Workspace"
                )
        );

        JTextArea info =
                new JTextArea();

        info.setEditable(false);

        info.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        18
                )
        );

        info.setText(
                "Welcome to StudyVault\n\n" +
                        "Manage your academic resources efficiently.\n\n" +
                        "Features:\n" +
                        "- Add Resource\n" +
                        "- View Resources\n" +
                        "- Search Resources\n" +
                        "- Subject Filters\n" +
                        "- Statistics Dashboard\n" +
                        "- Export Report"
        );

        workspacePanel.add(
                new JScrollPane(info),
                BorderLayout.CENTER
        );

        add(
                workspacePanel,
                BorderLayout.CENTER
        );
    }

    private void createBottomPanel() {

        JPanel bottomPanel =
                new JPanel(
                        new FlowLayout()
                );

        JButton addButton =
                new JButton(
                        "Add Resource"
                );

        JButton viewButton =
                new JButton(
                        "View Resources"
                );

        JButton editButton =
                new JButton(
                        "Edit"
                );

        JButton deleteButton =
                new JButton(
                        "Delete"
                );

        JButton statisticsButton =
                new JButton(
                        "Statistics"
                );

        JButton exportButton =
                new JButton(
                        "Export"
                );

        JButton openLinkButton =
                new JButton(
                        "Open Link"
                );


        JButton logoutButton =
                new JButton(
                        "Logout"
                );

        addButton.addActionListener(
                e -> showAddResourceForm()
        );

        viewButton.addActionListener(
                e -> showAllResources()
        );

        statisticsButton.addActionListener(
                e -> showStatistics()
        );

        editButton.addActionListener(
                e -> loadSelectedResourceForEdit()
        );

        deleteButton.addActionListener(
                e -> deleteResource()
        );

        exportButton.addActionListener(
                e -> exportReport()
        );

        openLinkButton.addActionListener(
                e -> openLink()
        );

        logoutButton.addActionListener(
                e -> {

                    dispose();

                    new LoginFrame();
                }
        );

        bottomPanel.add(addButton);
        bottomPanel.add(viewButton);
        bottomPanel.add(editButton);
        bottomPanel.add(deleteButton);
        bottomPanel.add(statisticsButton);
        bottomPanel.add(exportButton);
        bottomPanel.add(openLinkButton);
        bottomPanel.add(logoutButton);

        add(
                bottomPanel,
                BorderLayout.SOUTH
        );
    }

    private void showEditForm(
            String id,
            String subject,
            String title,
            String priority,
            String tags,
            String link
    ) {

        workspacePanel.removeAll();

        JPanel form = new JPanel(new GridLayout(6,2,10,10));
        form.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JComboBox<String> subjectBox =
                new JComboBox<>(new String[]{"Java","DAA","AI","DBMS","OS"});
        subjectBox.setSelectedItem(subject);

        JTextField titleField = new JTextField(title);

        JTextArea descField = new JTextArea(); // optional (can leave empty for now)

        JComboBox<String> priorityBox =
                new JComboBox<>(new String[]{"High","Medium","Low"});
        priorityBox.setSelectedItem(priority);

        JTextField tagsField = new JTextField(tags);

        JTextField linkField = new JTextField(link);

        JButton updateButton = new JButton("Update Resource");

        form.add(new JLabel("Subject"));
        form.add(subjectBox);

        form.add(new JLabel("Title"));
        form.add(titleField);

        form.add(new JLabel("Priority"));
        form.add(priorityBox);

        form.add(new JLabel("Tags"));
        form.add(tagsField);

        form.add(new JLabel("Link"));
        form.add(linkField);

        form.add(new JLabel());
        form.add(updateButton);

        workspacePanel.add(form, BorderLayout.CENTER);

        workspacePanel.revalidate();
        workspacePanel.repaint();

        updateButton.addActionListener(
                e -> updateResource(
                        id,
                        subjectBox.getSelectedItem().toString(),
                        titleField.getText(),
                        priorityBox.getSelectedItem().toString(),
                        tagsField.getText(),
                        linkField.getText()
                )
        );
    }

    private void updateResource(
            String id,
            String subject,
            String title,
            String priority,
            String tags,
            String link
    ) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "UPDATE resources SET subject=?, title=?, priority=?, tags=?, link=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, subject);
            ps.setString(2, title);
            ps.setString(3, priority);
            ps.setString(4, tags);
            ps.setString(5, link);
            ps.setString(6, id);

            int rows = ps.executeUpdate();

            if(rows > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Resource Updated Successfully"
                );

                showAllResources();
            }

            con.close();

        } catch(Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Update Failed"
            );
        }
    }

    private void showAddResourceForm() {

        workspacePanel.removeAll();

        JPanel form =
                new JPanel(
                        new GridLayout(
                                6,
                                2,
                                10,
                                10
                        )
                );
        form.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));


        JComboBox<String> subjectBox =
                new JComboBox<>(
                        new String[]{
                                "Java",
                                "DAA",
                                "AI",
                                "DBMS",
                                "OS"
                        }
                );

        JTextField titleField =
                new JTextField();

        JTextArea descriptionArea =
                new JTextArea();

        JComboBox<String> priorityBox =
                new JComboBox<>(
                        new String[]{
                                "High",
                                "Medium",
                                "Low"
                        }
                );

        JTextField tagsField =
                new JTextField();

        JTextField linkField =
                new JTextField();

        JButton saveButton =
                new JButton(
                        "Save Resource"
                );

        form.add(
                new JLabel("Subject")
        );
        form.add(subjectBox);

        form.add(
                new JLabel("Title")
        );
        form.add(titleField);

        form.add(
                new JLabel("Description")
        );
        form.add(
                new JScrollPane(
                        descriptionArea
                )
        );

        form.add(
                new JLabel("Priority")
        );
        form.add(priorityBox);

        form.add(
                new JLabel("Tags")
        );
        form.add(tagsField);

        form.add(
                new JLabel("Resources Link (PDF / URL)")
        );

        form.add(linkField);

        form.add(
                new JLabel()
        );
        form.add(saveButton);

        workspacePanel.add(
                form,
                BorderLayout.CENTER
        );

        workspacePanel.revalidate();

        workspacePanel.repaint();

        saveButton.addActionListener(
                e -> saveResource(
                        subjectBox.getSelectedItem().toString(),
                        titleField.getText(),
                        descriptionArea.getText(),
                        priorityBox.getSelectedItem().toString(),
                        tagsField.getText(),
                        linkField.getText()
                )
        );
    }

    private void saveResource(
            String subject,
            String title,
            String description,
            String priority,
            String tags,
            String link
    ) {

        if(title.trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Title is required"
            );

            return;
        }

        if(subject == null || subject.isEmpty() ||
                title == null || title.trim().isEmpty() ||
                link == null || link.trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Subject, Title and Link are required!"
            );
            return;
        }

        if(!link.startsWith("http")) {
            JOptionPane.showMessageDialog(this, "Enter valid URL (http/https)");
            return;
        }

        try {

            Connection con =
                    DBConnection.getConnection();


            String checkSql = "SELECT * FROM resources WHERE username=? AND title=?";
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setString(1, username);
            checkPs.setString(2, title);

            ResultSet rs = checkPs.executeQuery();

            if(rs.next()) {
                JOptionPane.showMessageDialog(this, "Resource already exists!");
                return;
            }

            String sql =
                    "INSERT INTO resources " +
                            "(username,subject,title,description,priority,tags,link) " +
                            "VALUES (?,?,?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(
                    1,
                    username
            );

            ps.setString(
                    2,
                    subject
            );

            ps.setString(
                    3,
                    title
            );

            ps.setString(
                    4,
                    description
            );

            ps.setString(
                    5,
                    priority
            );

            ps.setString(
                    6,
                    tags
            );

            ps.setString(
                    7,
                    link
            );

            int rows =
                    ps.executeUpdate();

            if(rows > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Resource Saved Successfully"
                );
                showAllResources();
            }

            con.close();

        }
        catch(Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Database Error"
            );
        }
    }
    private void showAllResources() {

        workspacePanel.removeAll();

        String[] columns = {
                "ID",
                "Subject",
                "Title",
                "Priority",
                "Tags",
                "Link"
        };

        DefaultTableModel model =
                new DefaultTableModel();

        for (String col : columns) {

            model.addColumn(col);
        }

        resourceTable =
                new JTable(model);

        resourceTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {

                int row = resourceTable.getSelectedRow();
                int col = resourceTable.getSelectedColumn();

                // Link column index = 5
                if(col == 5) {

                    String link = resourceTable.getValueAt(row, 5).toString();

                    try {
                        Desktop.getDesktop().browse(new java.net.URI(link));
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(null, "Invalid Link");
                    }
                }
            }
        });

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM resources WHERE username=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(
                    1,
                    username
            );

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                model.addRow(
                        new Object[]{

                                rs.getInt("id"),

                                rs.getString("subject"),

                                rs.getString("title"),

                                rs.getString("priority"),

                                rs.getString("tags"),

                                rs.getString("link")
                        }
                );
            }

            con.close();

        }
        catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to Load Resources"
            );
        }

        workspacePanel.add(
                new JScrollPane(resourceTable),
                BorderLayout.CENTER
        );

        workspacePanel.revalidate();

        workspacePanel.repaint();
    }

    private void showResourcesBySubject(
            String subject
    ) {

        workspacePanel.removeAll();

        String[] columns = {

                "ID",
                "Subject",
                "Title",
                "Priority",
                "Tags",
                "Link"
        };

        DefaultTableModel model =
                new DefaultTableModel();

        for(String col : columns) {

            model.addColumn(col);
        }

        resourceTable =
                new JTable(model);

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM resources " +
                            "WHERE username=? " +
                            "AND subject=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(
                    1,
                    username
            );

            ps.setString(
                    2,
                    subject
            );

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                model.addRow(
                        new Object[]{

                                rs.getInt("id"),

                                rs.getString("subject"),

                                rs.getString("title"),

                                rs.getString("priority"),

                                rs.getString("tags"),

                                rs.getString("link")
                        }
                );
            }

            con.close();

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        workspacePanel.add(
                new JScrollPane(resourceTable),
                BorderLayout.CENTER
        );

        workspacePanel.revalidate();

        workspacePanel.repaint();
    }

    private void searchResources(
            String keyword
    ) {
        if(keyword==null || keyword.trim().isEmpty()){
            JOptionPane.showMessageDialog(this, "Enter keyword");
            return;
        }

        workspacePanel.removeAll();

        String[] columns = {
                "ID",
                "Subject",
                "Title",
                "Priority",
                "Tags",
                "Link"
        };

        DefaultTableModel model =
                new DefaultTableModel();

        for(String col : columns) {

            model.addColumn(col);
        }

        resourceTable =
                new JTable(model);

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM resources " +
                            "WHERE username=? " +
                            "AND (" +
                            "subject LIKE ? " +
                            "OR title LIKE ? " +
                            "OR description LIKE ? " +
                            "OR tags LIKE ?" +
                            "OR link LIKE ?" +
                            ")";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            String search =
                    "%" + keyword + "%";

            ps.setString(1, username);

            ps.setString(2, search);

            ps.setString(3, search);

            ps.setString(4, search);

            ps.setString(5, search);

            ps.setString(6, search);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                model.addRow(
                        new Object[]{

                                rs.getInt("id"),

                                rs.getString("subject"),

                                rs.getString("title"),

                                rs.getString("priority"),

                                rs.getString("tags"),

                                rs.getString("link")
                        }
                );
            }

            con.close();

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        workspacePanel.add(
                new JScrollPane(resourceTable),
                BorderLayout.CENTER
        );

        workspacePanel.revalidate();

        workspacePanel.repaint();
    }

    private void showStatistics() {

        workspacePanel.removeAll();

        try {

            Connection con = DBConnection.getConnection();

            DefaultTableModel model = new DefaultTableModel();

            model.addColumn("Category");
            model.addColumn("Count");


            // TOTAL RESOURCES

            PreparedStatement ps = con.prepareStatement(
                    "SELECT COUNT(*) FROM resources WHERE username=?"
            );

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();
            rs.next();

            model.addRow(new Object[]{
                    "Total Resources",
                    rs.getInt(1)
            });


            // SUBJECT WISE COUNT

            String[] subjects = {"Java", "DAA", "AI", "DBMS", "OS"};

            for(String subject : subjects) {

                PreparedStatement subjectPS = con.prepareStatement(
                        "SELECT COUNT(*) FROM resources WHERE username=? AND subject=?"
                );

                subjectPS.setString(1, username);
                subjectPS.setString(2, subject);

                ResultSet subjectRS = subjectPS.executeQuery();
                subjectRS.next();

                model.addRow(new Object[]{
                        subject,
                        subjectRS.getInt(1)
                });
            }


            // PRIORITY WISE COUNT

            String[] priorities = {"High", "Medium", "Low"};

            for(String priority : priorities) {

                PreparedStatement priorityPS = con.prepareStatement(
                        "SELECT COUNT(*) FROM resources WHERE username=? AND priority=?"
                );

                priorityPS.setString(1, username);
                priorityPS.setString(2, priority);

                ResultSet priorityRS = priorityPS.executeQuery();
                priorityRS.next();

                model.addRow(new Object[]{
                        priority + " Priority",
                        priorityRS.getInt(1)
                });
            }


            // TABLE UI

            JTable statsTable = new JTable(model);

            statsTable.setFont(new Font("Arial", Font.PLAIN, 16));
            statsTable.setRowHeight(25);

            JScrollPane scrollPane = new JScrollPane(statsTable);

            workspacePanel.add(scrollPane, BorderLayout.CENTER);

            workspacePanel.revalidate();
            workspacePanel.repaint();

            con.close();

        } catch(Exception e) {

            e.printStackTrace();

            workspacePanel.add(
                    new JLabel("Unable To Load Statistics", SwingConstants.CENTER),
                    BorderLayout.CENTER
            );

            workspacePanel.revalidate();
            workspacePanel.repaint();
        }
    }

    private void loadSelectedResourceForEdit() {

        int row = resourceTable.getSelectedRow();

        if(row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a resource to edit"
            );
            return;
        }

        String id = resourceTable.getValueAt(row, 0).toString();
        String subject = resourceTable.getValueAt(row, 1).toString();
        String title = resourceTable.getValueAt(row, 2).toString();
        String priority = resourceTable.getValueAt(row, 3).toString();
        String tags = resourceTable.getValueAt(row, 4).toString();
        String link = resourceTable.getValueAt(row,5).toString();

        showEditForm(id, subject, title, priority, tags, link);
    }
    private void deleteResource() {

        int row = resourceTable.getSelectedRow();

        if(row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a resource to delete"
            );
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this resource?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if(confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String id = resourceTable.getValueAt(row, 0).toString();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM resources WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Resource Deleted Successfully"
                );

                showAllResources();
            }

            con.close();

        } catch(Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Delete Failed"
            );
        }
    }
    private void exportReport() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM resources WHERE username=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            FileWriter fw = new FileWriter("studyvault_report.txt");
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write("====================================\n");
            bw.write("        STUDYVAULT REPORT\n");
            bw.write("====================================\n\n");
            bw.write("User: " + username + "\n\n");

            while(rs.next()) {

                bw.write("ID: " + rs.getInt("id") + "\n");
                bw.write("Subject: " + rs.getString("subject") + "\n");
                bw.write("Title: " + rs.getString("title") + "\n");
                bw.write("Priority: " + rs.getString("priority") + "\n");
                bw.write("Tags: " + rs.getString("tags") + "\n");
                bw.write("Link: " + rs.getString("link") + "\n");
            }

            bw.close();
            fw.close();
            con.close();

            JOptionPane.showMessageDialog(this, "Report Exported Successfully!");

        } catch(Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Export Failed");
        }
    }
    private void openLink() {

        int row = resourceTable.getSelectedRow();

        if(row == -1) {
            JOptionPane.showMessageDialog(this, "Select a resource first");
            return;
        }

        String link = resourceTable.getValueAt(row, 5).toString();

        try {
            Desktop.getDesktop().browse(new java.net.URI(link));
        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid Link");
        }
    }
}
