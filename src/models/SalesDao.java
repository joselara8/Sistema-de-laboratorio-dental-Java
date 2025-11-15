
package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author Jose Lara
 */
public class SalesDao {
    //instanciar conexion
    ConnectionMySQL cn = new ConnectionMySQL();
    Connection conn;
    PreparedStatement pst;
    ResultSet rs;
    
    //registrar una nueva venta 
    public boolean registerSaleQuery(int customer_id, int employee_id, double total){
        String query="INSERT INTO sales (customer_id, employee_id, total, sale_date)"
                + "VALUES (?,?,?,?)";
        Timestamp datetime = new Timestamp (new Date().getTime());
        try{
            conn=cn.getConnection();
            pst=conn.prepareStatement(query);
            pst.setInt(1, customer_id);
            pst.setInt(2, employee_id);
            pst.setDouble(3, total);
            pst.setTimestamp(4, datetime);
            pst.execute();
            return true;
        }catch(SQLException e ){
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
            
        }
    }
    
    
    //registrar los detalles de la venta
    public boolean registerSaleDetailQuery(int product_id, double sale_id, int sale_quantity, double sale_price, double sale_subtotal){
        String query="INSERT INTO sale_details(product_id, sale_id, sale_quantity, sale_price, sale_subtotal)"
                + "VALUES (?,?,?,?,?)";
        Timestamp datetime = new Timestamp (new Date().getTime());
        try{
            conn=cn.getConnection();
            pst=conn.prepareStatement(query);
            pst.setInt(1, product_id);
            pst.setDouble(2, sale_id);
            pst.setInt(3, sale_quantity);
            pst.setDouble(4, sale_price);
            pst.setDouble(5, sale_subtotal);
            pst.execute();
            return true;
        }catch(SQLException e ){
            JOptionPane.showMessageDialog(null, e.toString());
            return false;
            
        }
    }
        
        
    //obtener el id maximo de las ventas y relacionar tablas sales
    public int saleId(){
            int id=0;
            String query="SELECT MAX(id) AS id FROM sales";
        try{
            conn=cn.getConnection();
            pst=conn.prepareStatement(query);
            rs=pst.executeQuery();
            if(rs.next()){
                id=rs.getInt("id");
                
            }
        }catch(SQLException e){
            System.err.println(e.getMessage());
        }return id;

        }
    
       //listar las ventas realizadas
    public List listAllSalesQuery(){
        List<Sales> list_sale = new ArrayList();
        String query=" SELECT s.id AS invoice, c.full_name AS customer, e.full_name AS employee,"
                + " s.total, s.sale_date FROM sales s INNER JOIN"
                + " customers c ON s.customer_id=c.id INNER JOIN"
                + " employees e ON s.employee_id=e.id ORDER BY s.id ASC;";
        
        try{
            conn = cn.getConnection();
            pst=conn.prepareStatement(query);
            rs=pst.executeQuery();

            while(rs.next()){
                Sales sale=new Sales();
                
                list_sale.add(sale);
            }
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return list_sale;

    }

        }
        
 
    



