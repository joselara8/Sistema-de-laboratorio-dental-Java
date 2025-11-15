/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import models.Employees;
import models.EmployeesDao;
import views.SystemView;
import views.loginView;

/**
 *
 * @author Jose Lara
 */
public class LoginControler implements ActionListener {

    private Employees employee;
    private EmployeesDao employees_dao;
    private loginView login_view;

    public LoginControler(Employees employee, EmployeesDao employees_dao, loginView login_view) {
        this.employee = employee;
        this.employees_dao = employees_dao;
        this.login_view = login_view;
        this.login_view.btn_enter.addActionListener(this);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //obtener los datos de la vista 
        String user = login_view.txt_username.getText().trim();
        String pass = String.valueOf(login_view.txt_password.getPassword());

        if (e.getSource() == login_view.btn_enter) {
            //validar los campos no esten vacios 
            if (!user.equals("") || !pass.equals("")) {
                //pasar los parametros al metodo login
                employee = employees_dao.loginQuery(user, pass);
                //verificar la existencia del usuario
                if (employee.getUsername() != null) {
                    if (employee.getRol().equals("Administrador")) {
                        SystemView admin = new SystemView();
                        admin.setVisible(true);

                    } else {
                        SystemView aux = new SystemView();
                        aux.setVisible(true);
                    }
                    this.login_view.dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrecta");
                }

            } else {
                JOptionPane.showMessageDialog(null, "Los campos estan vacios");

            }
        }

    }
}


    
    

