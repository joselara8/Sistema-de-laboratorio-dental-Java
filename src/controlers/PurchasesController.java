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
import models.DynamicCombobox;
import static models.EmployeesDao.id_user;
import static models.EmployeesDao.rol_user;
import models.Products;
import models.ProductsDao;
import models.Purchases;
import models.PurchasesDao;
import views.Print;
import views.SystemView;

public class PurchasesController implements KeyListener, ActionListener, MouseListener {

    private Purchases purchase;
    private PurchasesDao purchaseDao;
    private SystemView views;
    private int getIdSupplier = 0;

    private Products product = new Products();
    private ProductsDao productDao = new ProductsDao();
    private String rol = rol_user;

    public PurchasesController(Purchases purchase, PurchasesDao purchaseDao, SystemView views) {
        this.purchase = purchase;
        this.purchaseDao = purchaseDao;
        this.views = views;

        this.views.txt_purchases_product_code.addKeyListener(this);
        this.views.txt_purchase_price.addKeyListener(this);
        this.views.addKeyListener(this);
        // Botón agregar producto
        this.views.btn_add_product_to_buy.addActionListener(this);
        // Botón confirmar compra
        this.views.btn_confirm_purchase.addActionListener(this);
        //boton eliminar compra 
        this.views.btn_remove_purchase.addActionListener(this);
        //boton nuevo
        this.views.btn_new_purchase.addActionListener(this);
        this.views.jLabelPurchases.addMouseListener(this);
        this.views.jLabelReports.addMouseListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == views.btn_add_product_to_buy) {

            // Obtener proveedor desde el combo (DynamicCombobox)
            DynamicCombobox supplier = (DynamicCombobox) views.cmb_purchase_supplier.getSelectedItem();
            if (supplier == null) {
                JOptionPane.showMessageDialog(null, "Seleccione un proveedor válido");
                return;
            }

            int supplier_id = supplier.getId();
            String supplier_name = supplier.getName();

            if (getIdSupplier == 0) {
                getIdSupplier = supplier_id;
            }

            if (getIdSupplier != supplier_id && getIdSupplier != 0) {
                JOptionPane.showMessageDialog(null, "No puede realizar una misma compra a varios proveedores");
                return;
            }

            try {
                int amount = Integer.parseInt(views.txt_purchase_amount.getText());
                String product_name = views.txt_purchase_product_name.getText();
                double price = Double.parseDouble(views.txt_purchase_price.getText());
                int purchase_id = Integer.parseInt(views.txt_purchase_id.getText());

                if (amount <= 0) {
                    JOptionPane.showMessageDialog(null, "La cantidad debe ser mayor a 0");
                    return;
                }

                DefaultTableModel temp = (DefaultTableModel) views.purchase_table.getModel();

                // Evitar productos duplicados
                for (int i = 0; i < temp.getRowCount(); i++) {
                    Object cell = temp.getValueAt(i, 1);
                    if (cell != null && cell.equals(product_name)) {
                        JOptionPane.showMessageDialog(null, "El producto ya está registrado en la tabla de compras");
                        return;
                    }
                }

                // Crear fila con todos los valores requeridos
                Object[] row = new Object[6];
                row[0] = purchase_id;
                row[1] = product_name;
                row[2] = amount;
                row[3] = price;
                row[4] = amount * price;
                row[5] = supplier_name;

                temp.insertRow(0, row);

                cleanFieldsPurchases();
                views.cmb_purchase_supplier.setEditable(false);
                views.txt_purchases_product_code.requestFocus();

                calculatePurchase();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Ingrese valores válidos para cantidad y precio");
            }

        } else if (e.getSource() == views.btn_confirm_purchase) {
            insertPurchase();
        } else if (e.getSource() == views.btn_remove_purchase) {
            DefaultTableModel model = (DefaultTableModel) views.purchase_table.getModel();
            model.removeRow(views.purchase_table.getSelectedRow());
            calculatePurchase();
            views.txt_purchases_product_code.requestFocus();
        } else if (e.getSource() == views.btn_new_purchase) {
            CleanTableTemp();
            cleanFieldsPurchases();

        }
    }

    private void insertPurchase() {
        if (views.purchase_table.getRowCount() == 0) {
            JOptionPane.showMessageDialog(null, "No hay productos en la tabla de compras");
            return;
        }

        double total = 0.0;
        try {
            total = Double.parseDouble(views.txt_purchase_pay.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Error al calcular el total de la compra");
            return;
        }

        int employee_id = id_user;

        if (purchaseDao.registerPurchaseQuery(getIdSupplier, employee_id, total)) {
            int purchase_id = purchaseDao.purchaseId();

            for (int i = 0; i < views.purchase_table.getRowCount(); i++) {
                Object idObj = views.purchase_table.getValueAt(i, 0);
                Object amountObj = views.purchase_table.getValueAt(i, 2);
                Object priceObj = views.purchase_table.getValueAt(i, 3);

                // Evitar valores nulos
                if (idObj == null || amountObj == null || priceObj == null) {
                    continue;
                }

                int product_id = Integer.parseInt(idObj.toString());
                int purchase_amount = Integer.parseInt(amountObj.toString());
                double purchase_price = Double.parseDouble(priceObj.toString());
                double purchase_subtotal = purchase_amount * purchase_price;

                // Registrar detalles de la compra
                purchaseDao.registerPurchaseDetailQuery(
                        purchase_id, purchase_price, purchase_amount, purchase_subtotal, product_id
                );
                //traer la cantidad de productos
                product = productDao.searchId(product_id);
                int amount = product.getProduct_quantity() + purchase_amount;
                productDao.updateStockQuery(amount, product_id);
            }

            CleanTableTemp();
            JOptionPane.showMessageDialog(null, "Compra registrada exitosamente");
            cleanFieldsPurchases();
            getIdSupplier = 0;
            Print print=new Print(purchase_id);
            print.setVisible(true);
        }
    }
    
//metodo pa listar compras realizadas
public void listAllPurchases() {
    if ("ADMINISTRADOR".equals(rol) || "AUXILIAR".equals(rol)) {
        List<Purchases> list = purchaseDao.listAllPurchasesQuery();
        DefaultTableModel model = (DefaultTableModel) views.table_all_purchases.getModel();
        model.setRowCount(0); // limpiar tabla

        for (int i = 0; i < list.size(); i++) {
            Object[] row = new Object[4];
            row[0] = list.get(i).getId();
            row[1] = list.get(i).getSupplier_name_product();
            row[2] = list.get(i).getTotal();
            row[3] = list.get(i).getCreated();
            model.insertRow(i, row); // insert en posición i
        }

        views.table_all_purchases.setModel(model);
        System.out.println("Se listaron " + list.size() + " compras.");
    } else {
        System.out.println("No tiene permisos para listar las compras. Rol: " + rol);
    }
}



    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getSource() == views.jLabelPurchases) {
            if ("ADMINISTRADOR".equals(rol) || "AUXILIAR".equals(rol)) {
                views.jTabbedPane1.setSelectedIndex(7);
                cleanTable();
            } else {
                views.jTabbedPane1.setEnabledAt(1, false);
                JOptionPane.showMessageDialog(null, "No tienes acceso de administrador para esta vista");
            }
        } else if (e.getSource() == views.jLabelReports) {
            views.jTabbedPane1.setSelectedIndex(4);
            cleanTable();
            listAllPurchases();
        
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
        if (e.getSource() == views.txt_purchases_product_code) {
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                if (views.txt_purchases_product_code.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Ingresa el código de producto a ingresar");
                } else {
                    try {
                        int id = Integer.parseInt(views.txt_purchases_product_code.getText());
                        product = productDao.searchCode(id);
                        if (product != null) {
                            views.txt_purchase_product_name.setText(product.getName());
                            views.txt_purchase_id.setText("" + product.getId());
                            views.txt_purchase_amount.requestFocus();
                        } else {
                            JOptionPane.showMessageDialog(null, "Producto no encontrado");
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Código de producto inválido");
                    }
                }
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getSource() == views.txt_purchase_price) {
            int quantity = 1;
            double price = 0.0;

            if (!views.txt_purchase_amount.getText().isEmpty()) {
                try {
                    quantity = Integer.parseInt(views.txt_purchase_amount.getText());
                    price = Double.parseDouble(views.txt_purchase_price.getText());
                } catch (NumberFormatException ex) {
                    quantity = 1;
                    price = 0.0;
                }
            }

            views.txt_purchase_subtotal.setText("" + (quantity * price));
        }
    }

    public void cleanFieldsPurchases() {
        views.txt_purchase_product_name.setText("");
        views.txt_purchase_price.setText("");
        views.txt_purchase_amount.setText("");
        views.txt_purchases_product_code.setText("");
        views.txt_purchase_subtotal.setText("");
        views.txt_purchase_id.setText("");
        views.txt_purchase_pay.setText("");
    }

    public void calculatePurchase() {
        double total = 0.0;
        DefaultTableModel temp = (DefaultTableModel) views.purchase_table.getModel();
        for (int i = 0; i < temp.getRowCount(); i++) {
            Object value = temp.getValueAt(i, 4);
            if (value != null) {
                total += Double.parseDouble(value.toString());
            }
        }
        views.txt_purchase_pay.setText("" + total);
    }

    public void CleanTableTemp() {
        DefaultTableModel temp = (DefaultTableModel) views.purchase_table.getModel();
        temp.setRowCount(0);
    }

    public void cleanTable() {
        DefaultTableModel model = (DefaultTableModel) views.table_all_purchases.getModel();
        model.setRowCount(0);
    }
}
