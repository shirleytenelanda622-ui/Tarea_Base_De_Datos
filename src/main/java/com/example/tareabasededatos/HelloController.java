package com.example.tareabasededatos;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class HelloController {
    @FXML
    private Label welcomeText;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtPrecio;
    @FXML
    private TextField txtStock;
    @FXML
    private Label lblMsg;
    @FXML
    private TableView<Producto> tblProductos;
    @FXML
    private TableColumn<Producto, Integer> colID;
    @FXML
    private TableColumn<Producto, String> colNombre;
    @FXML
    private TableColumn<Producto, Double> colPrecios;
    @FXML
    private TableColumn<Producto, Integer> colStock;
    private ObservableList<Producto> listaProductos = FXCollections.observableArrayList();
    @FXML
    public void initialize(){
        colID.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecios.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleDoubleProperty(cellData.getValue().getPrecio()).asObject()
        );
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        mostrar();
    }

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    private void guardar() {
        if (txtNombre.getText().isEmpty() ||
                txtPrecio.getText().isEmpty() ||
                txtStock.getText().isEmpty()) {
            lblMsg.setText("Complete todos los campos.");
            return;
        }
        String sql = "INSERT INTO productos(nombre,precio,stock)"
                + " VALUES(?,?,?)";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, txtNombre.getText());
            ps.setDouble(2, Double.parseDouble(txtPrecio.getText()));
            ps.setInt(3, Integer.parseInt(txtStock.getText()));
            ps.executeUpdate();
            limpiar();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void limpiar(){
        txtNombre.clear();
        txtPrecio.clear();
        txtStock.clear();
        txtNombre.requestFocus();
    }
    @FXML
    private void mostrar(){
        listaProductos.clear();
        String sql = "SELECT * FROM productos";
        try(Connection con = Conexion.getConexion();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)){
            while(rs.next()){
                Producto p = new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("stock")
                );
                listaProductos.add(p);
            }
            tblProductos.setItems(listaProductos);
        } catch (Exception e){
            lblMsg.setText("Error al cargar los datos.");
            e.printStackTrace();
        }
    }
    @FXML
    private void salir(){
        Stage stage = (Stage) txtNombre.getScene().getWindow();
        stage.close();
    }
}