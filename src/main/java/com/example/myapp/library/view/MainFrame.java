package com.example.myapp.library.view;

import com.example.myapp.library.model.Author;
import com.example.myapp.library.model.Book;
import com.example.myapp.library.model.Category;
import com.example.myapp.library.model.Publisher;
import com.example.myapp.library.model.Reader;
import com.example.myapp.library.model.User;
import com.example.myapp.library.model.BorrowTicket;
import com.example.myapp.library.service.AuthorService;
import com.example.myapp.library.service.BorrowService;
import com.example.myapp.library.service.CategoryService;
import com.example.myapp.library.service.LibraryService;
import com.example.myapp.library.service.PublisherService;
import com.example.myapp.library.service.ReaderService;
import com.example.myapp.library.service.StatisticsService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {
    private final LibraryService libraryService = new LibraryService();
    private final CategoryService categoryService = new CategoryService();
    private final AuthorService authorService = new AuthorService();
    private final PublisherService publisherService = new PublisherService();
    private final ReaderService readerService = new ReaderService();
    private final BorrowService borrowService = new BorrowService();
    private final StatisticsService statisticsService = new StatisticsService();
    private final JTable bookTable = new JTable();
    private final JTable categoryTable = new JTable();
    private final JTable authorTable = new JTable();
    private final JTable publisherTable = new JTable();
    private final JTable readerTable = new JTable();

    public MainFrame(User user) {
        super("Hệ thống quản lý thư viện");
        setSize(1200, 760);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel content = new JPanel(new BorderLayout());
        content.add(createSidebar(user), BorderLayout.WEST);
        content.add(createTabbedPane(), BorderLayout.CENTER);

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("Tệp");
        JMenuItem refreshItem = new JMenuItem("Làm mới dữ liệu");
        refreshItem.addActionListener(e -> {
            loadBooks();
            loadCategories();
            loadAuthors();
            loadPublishers();
            loadReaders();
            JOptionPane.showMessageDialog(this, "Đã làm mới dữ liệu");
        });
        fileMenu.add(refreshItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);

        setContentPane(content);
        setVisible(true);
        loadBooks();
        loadCategories();
        loadAuthors();
        loadPublishers();
        loadReaders();
    }

    private JPanel createSidebar(User user) {
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(240, 0));
        panel.setBackground(new Color(37, 57, 86));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        JLabel welcome = new JLabel("Xin chào, " + user.getFullName());
        welcome.setForeground(Color.WHITE);
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 14));
        JLabel role = new JLabel("Vai trò: " + user.getRole());
        role.setForeground(Color.WHITE);
        role.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(welcome);
        panel.add(Box.createVerticalStrut(10));
        panel.add(role);
        panel.add(Box.createVerticalGlue());
        JButton logoutButton = new JButton("Đăng xuất");
        logoutButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoutButton.setBackground(new Color(220, 53, 69));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        logoutButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        logoutButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Bạn có chắc muốn đăng xuất?", "Xác nhận",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new LoginFrame();
            }
        });
        panel.add(logoutButton);
        return panel;
    }

    private JTabbedPane createTabbedPane() {
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Sách", createBookPanel());
        tabbedPane.addTab("Thể loại", createCategoryPanel());
        tabbedPane.addTab("Tác giả", createAuthorPanel());
        tabbedPane.addTab("Nhà xuất bản", createPublisherPanel());
        tabbedPane.addTab("Độc giả", createReaderPanel());
        tabbedPane.addTab("Mượn/Trả", createBorrowPanel());
        tabbedPane.addTab("Thống kê", createStatisticsPanel());
        return tabbedPane;
    }

    private JPanel createBookPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField codeField = new JTextField();
        JTextField titleField = new JTextField();
        JTextField quantityField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField searchField = new JTextField();

        JButton addButton = new JButton("Thêm sách");
        JButton updateButton = new JButton("Sửa sách");
        JButton deleteButton = new JButton("Xóa sách");
        addButton.addActionListener(e -> {
            try {
                Book book = new Book();
                book.setCode(codeField.getText());
                book.setTitle(titleField.getText());
                book.setQuantity(Integer.parseInt(quantityField.getText()));
                book.setPrice(Double.parseDouble(priceField.getText()));
                libraryService.addBook(book);
                loadBooks();
                JOptionPane.showMessageDialog(this, "Thêm sách thành công");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        updateButton.addActionListener(e -> {
            try {
                int selectedRow = bookTable.getSelectedRow();
                if (selectedRow >= 0) {
                    int id = Integer.parseInt(bookTable.getValueAt(selectedRow, 0).toString());
                    Book book = new Book();
                    book.setId(id);
                    book.setCode(codeField.getText());
                    book.setTitle(titleField.getText());
                    book.setQuantity(Integer.parseInt(quantityField.getText()));
                    book.setPrice(Double.parseDouble(priceField.getText()));
                    libraryService.updateBook(book);
                    loadBooks();
                    JOptionPane.showMessageDialog(this, "Cập nhật sách thành công");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        deleteButton.addActionListener(e -> {
            try {
                int selectedRow = bookTable.getSelectedRow();
                if (selectedRow >= 0) {
                    int id = Integer.parseInt(bookTable.getValueAt(selectedRow, 0).toString());
                    libraryService.deleteBook(id);
                    loadBooks();
                    JOptionPane.showMessageDialog(this, "Xóa sách thành công");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        JPanel formPanel = new JPanel(new GridLayout(7, 2, 8, 8));
        formPanel.add(new JLabel("Mã sách"));
        formPanel.add(codeField);
        formPanel.add(new JLabel("Tên sách"));
        formPanel.add(titleField);
        formPanel.add(new JLabel("Số lượng"));
        formPanel.add(quantityField);
        formPanel.add(new JLabel("Giá"));
        formPanel.add(priceField);
        formPanel.add(new JLabel("Tìm kiếm"));
        formPanel.add(searchField);
        formPanel.add(addButton);
        formPanel.add(updateButton);
        formPanel.add(deleteButton);
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(bookTable), BorderLayout.CENTER);
        bookTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && bookTable.getSelectedRow() >= 0) {
                int row = bookTable.getSelectedRow();
                codeField.setText(bookTable.getValueAt(row, 1).toString());
                titleField.setText(bookTable.getValueAt(row, 2).toString());
                quantityField.setText(bookTable.getValueAt(row, 3).toString());
                priceField.setText(bookTable.getValueAt(row, 4).toString());
            }
        });
        searchField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) {
                filterBooks(searchField.getText());
            }
        });
        return panel;
    }

    private JPanel createCategoryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JTextField nameField = new JTextField();
        JTextField descriptionField = new JTextField();
        JButton addButton = new JButton("Thêm thể loại");
        JButton updateButton = new JButton("Sửa thể loại");
        JButton deleteButton = new JButton("Xóa thể loại");
        addButton.addActionListener(e -> {
            try {
                Category category = new Category();
                category.setName(nameField.getText());
                category.setDescription(descriptionField.getText());
                categoryService.addCategory(category);
                loadCategories();
                JOptionPane.showMessageDialog(this, "Thêm thể loại thành công");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        updateButton.addActionListener(e -> {
            try {
                int selectedRow = categoryTable.getSelectedRow();
                if (selectedRow >= 0) {
                    Category category = new Category();
                    category.setId(Integer.parseInt(categoryTable.getValueAt(selectedRow, 0).toString()));
                    category.setName(nameField.getText());
                    category.setDescription(descriptionField.getText());
                    categoryService.updateCategory(category);
                    loadCategories();
                    JOptionPane.showMessageDialog(this, "Cập nhật thể loại thành công");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        deleteButton.addActionListener(e -> {
            try {
                int selectedRow = categoryTable.getSelectedRow();
                if (selectedRow >= 0) {
                    categoryService
                            .deleteCategory(Integer.parseInt(categoryTable.getValueAt(selectedRow, 0).toString()));
                    loadCategories();
                    JOptionPane.showMessageDialog(this, "Xóa thể loại thành công");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 8, 8));
        formPanel.add(new JLabel("Tên thể loại"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Mô tả"));
        formPanel.add(descriptionField);
        formPanel.add(addButton);
        formPanel.add(updateButton);
        formPanel.add(deleteButton);
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(categoryTable), BorderLayout.CENTER);
        categoryTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && categoryTable.getSelectedRow() >= 0) {
                int row = categoryTable.getSelectedRow();
                nameField.setText(categoryTable.getValueAt(row, 1).toString());
                descriptionField.setText(categoryTable.getValueAt(row, 2).toString());
            }
        });
        return panel;
    }

    private JPanel createAuthorPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JTextField nameField = new JTextField();
        JTextField nationalityField = new JTextField();
        JButton addButton = new JButton("Thêm tác giả");
        JButton updateButton = new JButton("Sửa tác giả");
        JButton deleteButton = new JButton("Xóa tác giả");
        addButton.addActionListener(e -> {
            try {
                Author author = new Author();
                author.setName(nameField.getText());
                author.setNationality(nationalityField.getText());
                authorService.addAuthor(author);
                loadAuthors();
                JOptionPane.showMessageDialog(this, "Thêm tác giả thành công");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        updateButton.addActionListener(e -> {
            try {
                int selectedRow = authorTable.getSelectedRow();
                if (selectedRow >= 0) {
                    Author author = new Author();
                    author.setId(Integer.parseInt(authorTable.getValueAt(selectedRow, 0).toString()));
                    author.setName(nameField.getText());
                    author.setNationality(nationalityField.getText());
                    authorService.updateAuthor(author);
                    loadAuthors();
                    JOptionPane.showMessageDialog(this, "Cập nhật tác giả thành công");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        deleteButton.addActionListener(e -> {
            try {
                int selectedRow = authorTable.getSelectedRow();
                if (selectedRow >= 0) {
                    authorService.deleteAuthor(Integer.parseInt(authorTable.getValueAt(selectedRow, 0).toString()));
                    loadAuthors();
                    JOptionPane.showMessageDialog(this, "Xóa tác giả thành công");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 8, 8));
        formPanel.add(new JLabel("Tên tác giả"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Quốc tịch"));
        formPanel.add(nationalityField);
        formPanel.add(addButton);
        formPanel.add(updateButton);
        formPanel.add(deleteButton);
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(authorTable), BorderLayout.CENTER);
        authorTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && authorTable.getSelectedRow() >= 0) {
                int row = authorTable.getSelectedRow();
                nameField.setText(authorTable.getValueAt(row, 1).toString());
                nationalityField.setText(authorTable.getValueAt(row, 2).toString());
            }
        });
        return panel;
    }

    private JPanel createPublisherPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JTextField nameField = new JTextField();
        JTextField addressField = new JTextField();
        JTextField phoneField = new JTextField();
        JButton addButton = new JButton("Thêm nhà xuất bản");
        JButton updateButton = new JButton("Sửa nhà xuất bản");
        JButton deleteButton = new JButton("Xóa nhà xuất bản");
        addButton.addActionListener(e -> {
            try {
                Publisher publisher = new Publisher();
                publisher.setName(nameField.getText());
                publisher.setAddress(addressField.getText());
                publisher.setPhone(phoneField.getText());
                publisherService.addPublisher(publisher);
                loadPublishers();
                JOptionPane.showMessageDialog(this, "Thêm nhà xuất bản thành công");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        updateButton.addActionListener(e -> {
            try {
                int selectedRow = publisherTable.getSelectedRow();
                if (selectedRow >= 0) {
                    Publisher publisher = new Publisher();
                    publisher.setId(Integer.parseInt(publisherTable.getValueAt(selectedRow, 0).toString()));
                    publisher.setName(nameField.getText());
                    publisher.setAddress(addressField.getText());
                    publisher.setPhone(phoneField.getText());
                    publisherService.updatePublisher(publisher);
                    loadPublishers();
                    JOptionPane.showMessageDialog(this, "Cập nhật nhà xuất bản thành công");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        deleteButton.addActionListener(e -> {
            try {
                int selectedRow = publisherTable.getSelectedRow();
                if (selectedRow >= 0) {
                    publisherService
                            .deletePublisher(Integer.parseInt(publisherTable.getValueAt(selectedRow, 0).toString()));
                    loadPublishers();
                    JOptionPane.showMessageDialog(this, "Xóa nhà xuất bản thành công");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 8, 8));
        formPanel.add(new JLabel("Tên NXB"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Địa chỉ"));
        formPanel.add(addressField);
        formPanel.add(new JLabel("Điện thoại"));
        formPanel.add(phoneField);
        formPanel.add(addButton);
        formPanel.add(updateButton);
        formPanel.add(deleteButton);
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(publisherTable), BorderLayout.CENTER);
        publisherTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && publisherTable.getSelectedRow() >= 0) {
                int row = publisherTable.getSelectedRow();
                nameField.setText(publisherTable.getValueAt(row, 1).toString());
                addressField.setText(publisherTable.getValueAt(row, 2).toString());
                phoneField.setText(publisherTable.getValueAt(row, 3).toString());
            }
        });
        return panel;
    }

    private JPanel createReaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JTextField codeField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();
        JButton addButton = new JButton("Thêm độc giả");
        JButton updateButton = new JButton("Sửa độc giả");
        JButton deleteButton = new JButton("Xóa độc giả");
        addButton.addActionListener(e -> {
            try {
                Reader reader = new Reader();
                reader.setCode(codeField.getText());
                reader.setName(nameField.getText());
                reader.setEmail(emailField.getText());
                reader.setPhone(phoneField.getText());
                readerService.addReader(reader);
                loadReaders();
                JOptionPane.showMessageDialog(this, "Thêm độc giả thành công");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        updateButton.addActionListener(e -> {
            try {
                int selectedRow = readerTable.getSelectedRow();
                if (selectedRow >= 0) {
                    Reader reader = new Reader();
                    reader.setId(Integer.parseInt(readerTable.getValueAt(selectedRow, 0).toString()));
                    reader.setCode(codeField.getText());
                    reader.setName(nameField.getText());
                    reader.setEmail(emailField.getText());
                    reader.setPhone(phoneField.getText());
                    readerService.updateReader(reader);
                    loadReaders();
                    JOptionPane.showMessageDialog(this, "Cập nhật độc giả thành công");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        deleteButton.addActionListener(e -> {
            try {
                int selectedRow = readerTable.getSelectedRow();
                if (selectedRow >= 0) {
                    readerService.deleteReader(Integer.parseInt(readerTable.getValueAt(selectedRow, 0).toString()));
                    loadReaders();
                    JOptionPane.showMessageDialog(this, "Xóa độc giả thành công");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 8, 8));
        formPanel.add(new JLabel("Mã độc giả"));
        formPanel.add(codeField);
        formPanel.add(new JLabel("Tên độc giả"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Email"));
        formPanel.add(emailField);
        formPanel.add(new JLabel("SĐT"));
        formPanel.add(phoneField);
        formPanel.add(addButton);
        formPanel.add(updateButton);
        formPanel.add(deleteButton);
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(readerTable), BorderLayout.CENTER);
        readerTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && readerTable.getSelectedRow() >= 0) {
                int row = readerTable.getSelectedRow();
                codeField.setText(readerTable.getValueAt(row, 1).toString());
                nameField.setText(readerTable.getValueAt(row, 2).toString());
                emailField.setText(readerTable.getValueAt(row, 3).toString());
                phoneField.setText(readerTable.getValueAt(row, 4).toString());
            }
        });
        return panel;
    }

    private JPanel createBorrowPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JTextField readerIdField = new JTextField();
        JTextField employeeIdField = new JTextField();
        JTextField ticketCodeField = new JTextField();
        JTextField bookIdField = new JTextField();
        JTextField returnDateField = new JTextField();
        JButton borrowButton = new JButton("Lập phiếu mượn");
        JButton returnButton = new JButton("Trả sách");
        JTable borrowTable = new JTable();

        borrowButton.addActionListener(e -> {
            try {
                BorrowTicket ticket = borrowService.borrowBook(
                        Integer.parseInt(readerIdField.getText()),
                        Integer.parseInt(employeeIdField.getText()),
                        ticketCodeField.getText(),
                        Integer.parseInt(bookIdField.getText()));
                loadBorrowTickets(borrowTable);
                JOptionPane.showMessageDialog(this, "Mượn sách thành công: " + ticket.getTicketCode());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 8, 8));
        formPanel.add(new JLabel("Reader ID"));
        formPanel.add(readerIdField);
        formPanel.add(new JLabel("Employee ID"));
        formPanel.add(employeeIdField);
        formPanel.add(new JLabel("Mã phiếu"));
        formPanel.add(ticketCodeField);
        formPanel.add(new JLabel("Book ID"));
        formPanel.add(bookIdField);
        formPanel.add(new JLabel("Ngày trả"));
        formPanel.add(returnDateField);
        formPanel.add(borrowButton);
        formPanel.add(returnButton);

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(borrowTable), BorderLayout.CENTER);
        returnButton.addActionListener(e -> {
            try {
                BorrowTicket ticket = borrowService.returnBook(ticketCodeField.getText(),
                        java.time.LocalDate.parse(returnDateField.getText()));
                loadBorrowTickets(borrowTable);
                JOptionPane.showMessageDialog(this,
                        "Trả sách thành công. Phí phạt: " + ticket.getFineAmount() + " VNĐ");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        loadBorrowTickets(borrowTable);
        return panel;
    }

    private JPanel createStatisticsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel cardsPanel = new JPanel(new GridLayout(4, 2, 12, 12));
        cardsPanel.add(createStatCard("Tổng số sách", String.valueOf(statisticsService.getBookCount())));
        cardsPanel.add(createStatCard("Sách có sẵn", String.valueOf(statisticsService.getAvailableBookCount())));
        cardsPanel.add(createStatCard("Sách hết hàng", String.valueOf(statisticsService.getOutOfStockBookCount())));
        cardsPanel.add(createStatCard("Phiếu đang mượn", String.valueOf(statisticsService.getBorrowingBookCount())));
        cardsPanel.add(createStatCard("Độc giả", String.valueOf(statisticsService.getReaderCount())));
        cardsPanel.add(createStatCard("Phiếu quá hạn", String.valueOf(statisticsService.getOverdueTicketCount())));
        cardsPanel.add(createStatCard("Phiếu đã trả", String.valueOf(statisticsService.getReturnedTicketCount())));
        cardsPanel.add(createStatCard("Trạng thái", "Đang hoạt động"));

        JLabel infoLabel = new JLabel("Thông tin thống kê được cập nhật trực tiếp từ cơ sở dữ liệu",
                SwingConstants.CENTER);
        infoLabel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        panel.add(cardsPanel, BorderLayout.CENTER);
        panel.add(infoLabel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createStatCard(String title, String value) {
        JPanel card = new JPanel();
        card.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        card.setLayout(new BorderLayout());
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 24));
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    private void loadBooks() {
        List<Book> books = libraryService.getAllBooks();
        String[] columns = { "ID", "Mã sách", "Tên sách", "Số lượng", "Giá" };
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        for (Book book : books) {
            model.addRow(new Object[] { book.getId(), book.getCode(), book.getTitle(), book.getQuantity(),
                    book.getPrice() });
        }
        bookTable.setModel(model);
    }

    private void filterBooks(String keyword) {
        List<Book> books = libraryService.getAllBooks();
        String[] columns = { "ID", "Mã sách", "Tên sách", "Số lượng", "Giá" };
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase())
                    || book.getCode().toLowerCase().contains(keyword.toLowerCase())) {
                model.addRow(new Object[] { book.getId(), book.getCode(), book.getTitle(), book.getQuantity(),
                        book.getPrice() });
            }
        }
        bookTable.setModel(model);
    }

    private void loadCategories() {
        List<Category> categories = categoryService.getAllCategories();
        String[] columns = { "ID", "Tên thể loại", "Mô tả" };
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        for (Category category : categories) {
            model.addRow(new Object[] { category.getId(), category.getName(), category.getDescription() });
        }
        categoryTable.setModel(model);
    }

    private void loadAuthors() {
        List<Author> authors = authorService.getAllAuthors();
        String[] columns = { "ID", "Tên tác giả", "Quốc tịch" };
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        for (Author author : authors) {
            model.addRow(new Object[] { author.getId(), author.getName(), author.getNationality() });
        }
        authorTable.setModel(model);
    }

    private void loadPublishers() {
        List<Publisher> publishers = publisherService.getAllPublishers();
        String[] columns = { "ID", "Tên NXB", "Địa chỉ", "Điện thoại" };
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        for (Publisher publisher : publishers) {
            model.addRow(new Object[] { publisher.getId(), publisher.getName(), publisher.getAddress(),
                    publisher.getPhone() });
        }
        publisherTable.setModel(model);
    }

    private void loadReaders() {
        List<Reader> readers = readerService.getAllReaders();
        String[] columns = { "ID", "Mã độc giả", "Tên độc giả", "Email", "SĐT" };
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        for (Reader reader : readers) {
            model.addRow(new Object[] { reader.getId(), reader.getCode(), reader.getName(), reader.getEmail(),
                    reader.getPhone() });
        }
        readerTable.setModel(model);
    }

    private void loadBorrowTickets(JTable table) {
        List<BorrowTicket> tickets = borrowService.getAllBorrowTickets();
        String[] columns = { "ID", "Mã phiếu", "Reader ID", "Employee ID", "Ngày mượn", "Hạn trả", "Trạng thái" };
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        for (BorrowTicket ticket : tickets) {
            model.addRow(new Object[] { ticket.getId(), ticket.getTicketCode(), ticket.getReaderId(),
                    ticket.getEmployeeId(), ticket.getBorrowDate(), ticket.getDueDate(), ticket.getStatus() });
        }
        table.setModel(model);
    }
}
