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
import models.Employees;
import models.EmployeesDao;
import static models.EmployeesDao.id_user;
import static models.EmployeesDao.rol_user;
import views.SystemView;

public class EmployeesController implements ActionListener, MouseListener, KeyListener {

    private Employees employee;
    private EmployeesDao employeeDao;
    private SystemView views;
    //rol
    String rol = rol_user;

    public EmployeesController(Employees employee, EmployeesDao employeeDao, SystemView views) {
        this.employee = employee;
        this.employeeDao = employeeDao;
        this.views = views;
        //boton de registrar empleado
        this.views.btn_register_employee.addActionListener(this);
        //boton de modificar empleado
        this.views.btn_update_employee.addActionListener(this);
        //boton eliminar empleados
        this.views.btn_delete_employee.addActionListener(this);
        //boton de cancelar 
        this.views.btn_cancel_employee.addActionListener(this);
        //boton de cambiar contraseña
        this.views.btn_modify_data.addActionListener(this);
        //colocar label en escucha
        this.views.jLabelEmployes.addMouseListener(this);
        this.views.employee_table.addMouseListener(this);
        this.views.txt_search_employee.addKeyListener(this);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == views.btn_register_employee) {
            //verificar si los campos estan vacios 
            if (views.txt_employee_id.getText().equals("")
                    || views.txt_employee_full_name.getText().equals("")
                    || views.txt_employee_username.getText().equals("")
                    || views.txt_employee_adress.getText().equals("")
                    || views.txt_employee_telephone.getText().equals("")
                    || views.txt_employee_email.getText().equals("")
                    || views.cmb_rol.getSelectedItem().toString().equals("")
                    || String.valueOf(views.txt_employee_password.getPassword()).equals("")) {
                JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios");
            } else {
                //realizar insercion
                employee.setId(Integer.parseInt(views.txt_employee_id.getText().trim()));
                employee.setFull_name(views.txt_employee_full_name.getText().trim());
                employee.setUsername(views.txt_employee_username.getText().trim());
                employee.setAddress(views.txt_employee_adress.getText().trim());
                employee.setTelephone(views.txt_employee_telephone.getText().trim());
                employee.setEmail(views.txt_employee_email.getText().trim());
                employee.setPassword(String.valueOf(views.txt_employee_password.getPassword()));
                employee.setRol(views.cmb_rol.getSelectedItem().toString());

                if (employeeDao.registerEmployeeQuery(employee)) {
                    cleanTable();
                    cleanFields();
                    listAllEmployees();
                    JOptionPane.showMessageDialog(null, "Empleado registrado exitosamente");
                } else {
                    JOptionPane.showMessageDialog(null, "Ha ocurrido un error al registrar al empleado");
                }
            }
        } else if (e.getSource() == views.btn_update_employee) {
            if (views.txt_employee_id.equals("")) {
                JOptionPane.showMessageDialog(null, "Selecciona una fila para continuar");
            } else {
                //verificar si los campos estan vacios 
                if (views.txt_employee_id.getText().equals("")
                        || views.txt_employee_full_name.getText().equals("")
                        || views.cmb_rol.getSelectedItem().toString().equals("")) {

                    JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios");

                } else {
                    employee.setId(Integer.parseInt(views.txt_employee_id.getText().trim()));
                    employee.setFull_name(views.txt_employee_full_name.getText().trim());
                    employee.setUsername(views.txt_employee_username.getText().trim());
                    employee.setAddress(views.txt_employee_adress.getText().trim());
                    employee.setTelephone(views.txt_employee_telephone.getText().trim());
                    employee.setEmail(views.txt_employee_email.getText().trim());
                    employee.setPassword(String.valueOf(views.txt_employee_password.getPassword()));
                    employee.setRol(views.cmb_rol.getSelectedItem().toString());

                    if (employeeDao.updateEmployeeQuery(employee)) {
                        cleanTable();
                        cleanFields();
                        listAllEmployees();
                        views.btn_register_employee.setEnabled(true);
                        JOptionPane.showMessageDialog(null, "datos del empleado modificados con exito");
                    } else {
                        JOptionPane.showMessageDialog(null, "Ha ocurrido un error al modificar al empleado");

                    }
                }
            }

        } else if (e.getSource() == views.btn_delete_employee) {
            int row = views.employee_table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(null, "Debes seleccionar un empleado para eliminar");

            } else if (views.employee_table.getValueAt(row, 0).equals(id_user)) {
                JOptionPane.showMessageDialog(null, "No puede eliminar al usuario autenticado");

            } else {
                int id = Integer.parseInt(views.employee_table.getValueAt(row, 0).toString());
                int question = JOptionPane.showConfirmDialog(null, "¿En realidad quieres eliminar este empleaod?");

                if (question == 0 && employeeDao.deleteEmployeeQuery(id) != false) {
                    cleanFields();
                    views.btn_register_employee.setEnabled(true);
                    views.txt_employee_password.setEnabled(true);
                    listAllEmployees();
                    JOptionPane.showMessageDialog(null, "Empleado eliminado con exito");

                }
            }
        } else if (e.getSource() == views.btn_cancel_employee) {
            cleanFields();
            views.btn_register_employee.setEnabled(true);
            views.txt_employee_password.setEnabled(true);
            views.txt_employee_id.setEnabled(true);

        } else if (e.getSource() == views.btn_modify_data) {
            //recolectar informacion de las cajas password
            String password = String.valueOf(views.txt_password_modify.getPassword());
            String confirm_password = String.valueOf(views.txt_password_modify_confirm.getPassword());
            //verificar  que las cajas de texto estan vacias
            if(password.equals("")|| !confirm_password.equals("")){
                //verificar  que las contraseñas sean iguales
                if(password.equals(confirm_password)){
                    employee.setPassword(String.valueOf(views.txt_password_modify.getPassword()));
                    //validar que todo esta bien
                    if(employeeDao.updateEmployeePassword(employee)!= false){
                        JOptionPane.showMessageDialog(null, "Se a cambiado la contraseña correctamente");
                    }else{
                        JOptionPane.showMessageDialog(null, "Ha ocurrido un error al modificar la contraseña");
                    }
                }else{
                    JOptionPane.showMessageDialog(null, "Las contraseñas no coinciden");
                }
            }else {
                JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios");
            }

        }
    }

    //listar los empleados 
    public void listAllEmployees() {
        if (rol.equals("ADMINISTRADOR")) {
            // Crear modelo con las columnas
            DefaultTableModel model = new DefaultTableModel(
                    new Object[][]{},
                    new String[]{
                        "ID", "Nombre", "Usuario", "Dirección", "Teléfono", "Correo", "Rol"
                    }
            );

            List<Employees> list = employeeDao.listEmployeesQuery(views.txt_search_employee.getText());

            for (Employees emp : list) {
                Object[] row = new Object[7];
                row[0] = emp.getId();
                row[1] = emp.getFull_name();
                row[2] = emp.getUsername();
                row[3] = emp.getAddress();
                row[4] = emp.getTelephone();
                row[5] = emp.getEmail();
                row[6] = emp.getRol();
                model.addRow(row);
            }

            // Asignar el modelo a la tabla
            views.employee_table.setModel(model);
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getSource() == views.employee_table) {
            int row = views.employee_table.rowAtPoint(e.getPoint());
            views.txt_employee_id.setText(views.employee_table.getValueAt(row, 0).toString());
            views.txt_employee_full_name.setText(views.employee_table.getValueAt(row, 1).toString());
            views.txt_employee_username.setText(views.employee_table.getValueAt(row, 2).toString());
            views.txt_employee_adress.setText(views.employee_table.getValueAt(row, 3).toString());
            views.txt_employee_telephone.setText(views.employee_table.getValueAt(row, 4).toString());
            views.txt_employee_email.setText(views.employee_table.getValueAt(row, 5).toString());
            views.cmb_rol.setSelectedItem(views.employee_table.getValueAt(row, 6).toString());

            //deshabilitar
            views.txt_employee_id.setEditable(false);
            views.txt_employee_password.setEnabled(false);
            views.btn_register_employee.setEnabled(false);
        }else if(e.getSource()==views.jLabelEmployes){
            if(rol.equals("ADMINISTRADOR")){
                views.jTabbedPane1.setSelectedIndex(2);
                //limpiar la tabla
                cleanTable();
                //lompiar campos
                cleanFields();
                //listar empleados
                listAllEmployees();
            }else{
                views.jTabbedPane1.setEnabledAt(3, false);
                views.jLabelEmployes.setEnabled(false);
                JOptionPane.showMessageDialog(null, "No tienes derecho de administrador para acceder a esta vista");
                
            }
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
        if (e.getSource() == views.txt_search_employee) {
            cleanTable();
            listAllEmployees();
        }
    }

    public void cleanFields() {
        //limpiar campos
        views.txt_employee_id.setText("");
        views.txt_employee_id.setEditable(true);
        views.txt_employee_full_name.setText("");
        views.txt_employee_username.setText("");
        views.txt_employee_adress.setText("");
        views.txt_employee_telephone.setText("");
        views.txt_employee_email.setText("");
        views.txt_employee_password.setText("");
        views.cmb_rol.setSelectedIndex(0);

    }

    public void cleanTable() {
        DefaultTableModel model = (DefaultTableModel) views.employee_table.getModel();
        model.setRowCount(0);
    }
}
