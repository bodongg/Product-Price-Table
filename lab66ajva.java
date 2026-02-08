import java.awt.EventQueue;
import java.util.ArrayList;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
public class lab66ajva extends JFrame {
	private DefaultTableModel model;
	private JTextField productname, serialnumber, productprice;
	private JTable table;
	private JLabel lblHeader, ProductName, SerialNumber, Productprice;
	private JScrollPane scrollPane;
	private static final String FILE_NAME = "productprice.txt";
	private static final String DELIMITER = "#";
	private ArrayList<String> lines;
	lab66ajva(){
		setTitle("Welcome to Feedback Service! ");
		setSize(400,350);
		setLayout(null);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setTitle("Product Services");
		setSize(1029, 692);
		setLocationRelativeTo(null);
		setLayout(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		JLabel lblHeader = new JLabel("PRODUCT SERVICES");
		lblHeader.setFont(new Font("SansSerif", Font.PLAIN, 16));
		lblHeader.setForeground(new Color(0x800000));
		lblHeader.setBounds(62, 120, 300, 14);
		add(lblHeader);
		JLabel ProductName = new JLabel("Product Name");
		ProductName.setFont(new Font("SansSerif", Font.PLAIN, 16));
		ProductName.setBounds(62, 170, 300, 14);
		add(ProductName);
		productname = new JTextField();
		productname.setBounds(62, 190, 244, 27);
		add(productname);
		JLabel SerialNumber = new JLabel("Serial Number");
		SerialNumber.setFont(new Font("SansSerif", Font.PLAIN, 16));
		SerialNumber.setBounds(62, 230, 300, 14);
		serialnumber = new JTextField();
		serialnumber.setBounds(62, 250, 244, 27);
		add(serialnumber);
		JLabel ProductPrice = new JLabel("Product Price");
		ProductPrice.setFont(new Font("SansSerif", Font.PLAIN, 16));
		ProductPrice.setBounds(62, 300, 224, 14);
		add(ProductPrice);
		productprice = new JTextField();
		productprice.setBounds(62, 321, 244, 27);
		add(productprice);
		JButton btnAdd = new JButton("Add");
		btnAdd.setBackground(new Color(0x806F00));
		btnAdd.setForeground(Color.GREEN);
		btnAdd.setFont(new Font("SansSerif", Font.PLAIN, 11));
		btnAdd.setBounds(200, 400, 100, 40);
		add(btnAdd);
		JButton btnUpdate = new JButton("Update");
		btnUpdate.setBackground(new Color(0x806F00));
		btnUpdate.setForeground(Color.YELLOW);
		btnUpdate.setFont(new Font("SansSerif", Font.PLAIN, 11));
		btnUpdate.setBounds(200, 450, 100, 40);	
		add(btnUpdate);
		JButton btnDelete = new JButton("Delete");
		btnDelete.setBackground(new Color(0x800000));
		btnDelete.setForeground(Color.RED);
		btnDelete.setBounds(200, 500, 100, 40);
		add(btnDelete);
		add(btnUpdate);
		add(productname);
		add(serialnumber);
		add(productprice);
		add(btnAdd);
		add(btnDelete);
		add(ProductName);
		add(SerialNumber);
		add(ProductPrice);
		add(lblHeader);
		String[] columns = {"Product Name", "Serial Number", "Product Price"};
		model = new DefaultTableModel(columns, 0);
		table = new JTable(model);
		scrollPane = new JScrollPane(table);
		scrollPane.setBounds(350, 150, 600, 400);
		add(scrollPane);
		refreshTable();
		btnAdd.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e) {
				addproductprice();
			}
		});
		btnUpdate.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				updateproductprice();
			}
		});
		btnDelete.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
			
				// TODO Auto-generated method stub
	
			}
		});
		 table.addMouseListener(new MouseAdapter() {
	 @Override
	 public void mouseClicked(MouseEvent e) {
	 int row = table.getSelectedRow();
	 if (row != -1) {
	 productname.setText(model.getValueAt(row, 0).toString());
	 serialnumber.setText(model.getValueAt(row, 1).toString());
	 productprice.setText(model.getValueAt(row, 2).toString());
	
	 }
	 }
	 });
		
		
		refreshTable();
		setVisible(true);
	}
	
	
	private void addproductprice() {
		try (FileWriter fw = new FileWriter(FILE_NAME, true);
				BufferedWriter bw = new BufferedWriter(fw)) {
			String ProductName = productname.getText();
			String SerialNumber = serialnumber.getText();
			String ProductPrice = productprice.getText();
			bw.write(ProductName + DELIMITER + SerialNumber + DELIMITER + ProductPrice);
			bw.newLine();
			JOptionPane.showMessageDialog(this, "Product Add Confirm!");
			clearFields();
		} catch (IOException ex) {
			JOptionPane.showMessageDialog(this, "Error submitting feedback!" + ex.getMessage());
		}
		refreshTable();
	}
	private void updateproductprice() {
		int selectedRow = table.getSelectedRow();
		if (selectedRow == -1) {
			JOptionPane.showMessageDialog(this, "Select a record to update");
			return;
		}
		ArrayList<String> lines = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
			String line;
			int rowIndex = 0;
			// Read the file line by line
			while ((line = br.readLine()) != null) {
				if (rowIndex == selectedRow) {
					// Update the selected row with new values
					String updatedRecord = productname.getText() + DELIMITER +
							serialnumber.getText() + DELIMITER +
							productprice.getText() + DELIMITER;
					lines.add(updatedRecord);
				} else {
					// Add unchanged rows to the list
					lines.add(line);
				}
				rowIndex++;
			}
		} catch (IOException e) {
			JOptionPane.showMessageDialog(this, "Error reading file: " + e.getMessage());
			return;
		}
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
			for (String record : lines) {
				bw.write(record);
				bw.newLine();
			}
			JOptionPane.showMessageDialog(this, "Updated Successfully!");
		} catch (IOException e) {
			JOptionPane.showMessageDialog(this, "Error updating file: " + e.getMessage());
		}
		clearFields();
		refreshTable();
	}
	private void refreshTable() {
		model.setRowCount(0);
		try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
			String line;
			while ((line = br.readLine()) != null) {
				String[] row = line.split(DELIMITER);
				model.addRow(row);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	public void clearFields(){
		productname.setText("");
		serialnumber.setText("");
		productprice.setText("");
	}
	public static void main(String[] args) {
		new lab66ajva();
	}
}

