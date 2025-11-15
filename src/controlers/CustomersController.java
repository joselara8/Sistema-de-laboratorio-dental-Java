/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import models.Customers;
import models.CustomersDao;
import views.SystemView;

public class CustomersController implements ActionListener, MouseListener, KeyListener {

    private Customers customer;
    private CustomersDao customerDao;
    private SystemView views;

    public CustomersController(Customers customer, CustomersDao customerDao, SystemView views) {
        this.customer = customer;
        this.customerDao = customerDao;
        this.views = views;
        // Botón de registrar clientes
        this.views.btn_register_customer.addActionListener(this);
        //boton de modidifcar clientes
        this.views.btn_update_customer.addActionListener(this);
        //boton de eliminar clientes
        this.views.btn_delete_customer.addActionListener(this);
        //boton de cancelar
        this.views.btn_cancel_customer.addActionListener(this);
        // Buscador
        this.views.txt_search_customer.addKeyListener(this);
        // Clic en la tabla
        this.views.customers_table.addMouseListener(this);
        this.views.jLabelCustomers.addMouseListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == views.btn_register_customer) {
            // Verificar si los campos están vacíos
            if (views.txt_customer_id.getText().equals("")
                    || views.txt_customer_full_name.getText().equals("")
                    || views.txt_customer_adress.getText().equals("")
                    || views.txt_customer_telephone.getText().equals("")
                    || views.txt_customer_email.getText().equals("")) {
                JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios");
            } else {
                // Realizar inserción
                customer.setId(Integer.parseInt(views.txt_customer_id.getText().trim()));
                customer.setFull_name(views.txt_customer_full_name.getText().trim());
                customer.setAddress(views.txt_customer_adress.getText().trim());
                customer.setTelephone(views.txt_customer_telephone.getText().trim());
                customer.setEmail(views.txt_customer_email.getText().trim());

                if (customerDao.registerCustomerQuery(customer)) {
                    cleanTable();
                    listAllCustomers();
                    JOptionPane.showMessageDialog(null, "Cliente registrado con éxito");
                } else {
                    JOptionPane.showMessageDialog(null, "Ha ocurrido un error al registrar al cliente");
                }
            }
        } else if (e.getSource() == views.btn_update_customer) {
            if (views.txt_employee_id.equals("")) {
                JOptionPane.showMessageDialog(null, "Selecciona una fila para continuar");
            } else {
                //verificar si los campos estan vacios 
                if (views.txt_customer_id.getText().equals("")
                        || views.txt_customer_full_name.getText().equals("")) {

                    JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios");

                } else {
                    customer.setId(Integer.parseInt(views.txt_customer_id.getText().trim()));
                    customer.setFull_name(views.txt_customer_full_name.getText().trim());
                    customer.setAddress(views.txt_customer_adress.getText().trim());
                    customer.setTelephone(views.txt_customer_telephone.getText().trim());
                    customer.setEmail(views.txt_customer_email.getText().trim());

                    if (customerDao.updateCustomerQuery(customer)) {
                        cleanTable();
                        cleanFields();
                        listAllCustomers();
                        views.btn_register_customer.setEnabled(true);
                        JOptionPane.showMessageDialog(null, "datos del empleado modificados con exito");
                    } else {
                        JOptionPane.showMessageDialog(null, "Ha ocurrido un error al modificar al empleado");

                    }
                }
            }
        } else if (e.getSource() == views.btn_delete_customer) {
            int row = views.customers_table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(null, "Debes seleccionar un cliente para eliminar");

            } else {
                int id = Integer.parseInt(views.customers_table.getValueAt(row, 0).toString());
                int question = JOptionPane.showConfirmDialog(null, "¿En realidad quieres eliminar este cliente?");

                if (question == 0 && customerDao.deleteCustomerQuery(id) != false) {
                    cleanFields();
                    views.btn_register_customer.setEnabled(true);
                    listAllCustomers();
                    JOptionPane.showMessageDialog(null, "Cliente eliminado con exito");

                }
            }
        } else if (e.getSource() == views.btn_cancel_customer) {
            views.btn_register_customer.setEnabled(true);
            cleanFields();

        }
    }

    // Listar clientes
    public void listAllCustomers() {
        // Crear modelo con columnas definidas
        DefaultTableModel model = new DefaultTableModel(
                new Object[][]{},
                new String[]{"ID", "Nombre", "Dirección", "Teléfono", "Email"}
        );

        List<Customers> list = customerDao.listCustomerQuery(views.txt_search_customer.getText());

        for (Customers c : list) {
            Object[] row = new Object[5];
            row[0] = c.getId();
            row[1] = c.getFull_name();
            row[2] = c.getAddress();
            row[3] = c.getTelephone();
            row[4] = c.getEmail();
            model.addRow(row);
        }

        views.customers_table.setModel(model);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getSource() == views.customers_table) {
            int row = views.customers_table.rowAtPoint(e.getPoint());
            views.txt_customer_id.setText(views.customers_table.getValueAt(row, 0).toString());
            views.txt_customer_full_name.setText(views.customers_table.getValueAt(row, 1).toString());
            views.txt_customer_adress.setText(views.customers_table.getValueAt(row, 2).toString());
            views.txt_customer_telephone.setText(views.customers_table.getValueAt(row, 3).toString());
            views.txt_customer_email.setText(views.customers_table.getValueAt(row, 4).toString());
            // Deshabilitar botones
            views.btn_register_customer.setEnabled(false);
            views.txt_customer_id.setEditable(false);
        } else if (e.getSource() == views.jLabelCustomers) {
            views.jTabbedPane1.setSelectedIndex(1);
            //limpiar tabla
            cleanTable();
            //lompiar campos
            cleanFields();
            //listar empleados
            listAllCustomers();

        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getSource() == views.txt_search_customer) {
            cleanTable();
            listAllCustomers();
        }
    }

    public void cleanFields() {
        //limpiar campos
        views.txt_customer_id.setText("");
        views.txt_customer_id.setEditable(true);
        views.txt_customer_full_name.setText("");
        views.txt_customer_adress.setText("");
        views.txt_customer_telephone.setText("");
        views.txt_customer_email.setText("");

    }

    public void cleanTable() {
        DefaultTableModel model = (DefaultTableModel) views.customers_table.getModel();
        model.setRowCount(0);
    }
}
