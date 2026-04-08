package com.example.crud_invetariodeproductos;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.util.Optional;

public class HelloController {

    @FXML
    private TableView<Producto> tablaProductos;
    @FXML
    private TableColumn<Producto, String> colCodigo;
    @FXML
    private TableColumn<Producto, String> colNombre;
    @FXML
    private TableColumn<Producto, Double> colPrecio;
    @FXML
    private TableColumn<Producto, Integer> colStock;
    @FXML
    private TableColumn<Producto, String> colCategoria;

    @FXML
    private TextField txtCodigo, txtNombre, txtPrecio, txtStock, txtCategoria, txtBuscar;

    private RepositorioProducto repositorio = new RepositorioProducto();
    private ObservableList<Producto> listaProductos;
    private FilteredList<Producto> listaFiltrada;

    @FXML
    public void initialize() {
        // Configurar columnas
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));

        // Cargar datos
        listaProductos = FXCollections.observableArrayList(repositorio.cargar());

        // Configurar búsqueda (Requisito Extra)
        listaFiltrada = new FilteredList<>(listaProductos, b -> true);
        txtBuscar.textProperty().addListener((observable, oldValue, newValue) -> {
            listaFiltrada.setPredicate(producto -> {
                if (newValue == null || newValue.isEmpty()) return true;
                String filtro = newValue.toLowerCase();
                return producto.getNombre().toLowerCase().contains(filtro) ||
                        producto.getCodigo().toLowerCase().contains(filtro);
            });
        });

        SortedList<Producto> listaOrdenada = new SortedList<>(listaFiltrada);
        listaOrdenada.comparatorProperty().bind(tablaProductos.comparatorProperty());
        tablaProductos.setItems(listaOrdenada);

        // Detectar clic en la tabla para editar
        tablaProductos.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtCodigo.setText(newSelection.getCodigo());
                txtCodigo.setDisable(true); // Bloquear el código al editar el producto
                txtNombre.setText(newSelection.getNombre());
                txtPrecio.setText(String.valueOf(newSelection.getPrecio()));
                txtStock.setText(String.valueOf(newSelection.getStock()));
                txtCategoria.setText(newSelection.getCategoria());
            }
        });
    }

    @FXML
    protected void onBotonGuardarClick() {
        if (!validarCampos()) return;

        String cod = txtCodigo.getText().trim();
        String nom = txtNombre.getText().trim();
        double pre = Double.parseDouble(txtPrecio.getText().trim());
        int stk = Integer.parseInt(txtStock.getText().trim());
        String cat = txtCategoria.getText().trim();

        // aqui vamos a ver si es un producto nuevo o actualización de producto
        if (txtCodigo.isDisabled()) {
            // con esto vamos a actualizar el producto
            Producto p = tablaProductos.getSelectionModel().getSelectedItem();
            p.setNombre(nom);
            p.setPrecio(pre);
            p.setStock(stk);
            p.setCategoria(cat);
            tablaProductos.refresh();
            mostrarAlerta("listo", "tu producto se actualizo", Alert.AlertType.INFORMATION);
        } else {
            // aqui vamos a verificar si hay duplicados en los nuevos productos
            boolean existe = listaProductos.stream().anyMatch(p -> p.getCodigo().equalsIgnoreCase(cod));
            if (existe) {
                mostrarAlerta("error", "el codigo de tu producto ya existe", Alert.AlertType.ERROR);
                return;
            }
            // vamos a dar de alta un producto
            Producto nuevo = new Producto(cod, nom, pre, stk, cat);
            listaProductos.add(nuevo);
            mostrarAlerta("listo", "tu producto se guardo", Alert.AlertType.INFORMATION);
        }

        repositorio.guardar(listaProductos);
        limpiarFormulario();
    }

    @FXML
    protected void onBotonEliminarClick() {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta("por favor", "seleccione un producto para eliminar", Alert.AlertType.WARNING);
            return;
        }

        // confirmacion que piden los requerimientos
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("confirma tu eliminacion");
        confirmacion.setHeaderText("¿quieres eliminar el producto: " + seleccionado.getNombre() + "?");
        Optional<ButtonType> resultado = confirmacion.showAndWait();

        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            listaProductos.remove(seleccionado);
            repositorio.guardar(listaProductos);
            limpiarFormulario();
        }
    }

    @FXML
    protected void limpiarFormulario() {
        txtCodigo.clear();
        txtCodigo.setDisable(false);
        txtNombre.clear();
        txtPrecio.clear();
        txtStock.clear();
        txtCategoria.clear();
        tablaProductos.getSelectionModel().clearSelection();
    }

    // validaciones que piden
    private boolean validarCampos() {
        if (txtCodigo.getText().isEmpty() || txtNombre.getText().isEmpty() || txtPrecio.getText().isEmpty() ||
                txtStock.getText().isEmpty() || txtCategoria.getText().isEmpty()) {
            mostrarAlerta("error", "noo debe de estar ningun campo vacio", Alert.AlertType.ERROR);
            return false;
        }

        if (txtNombre.getText().trim().length() < 3) {
            mostrarAlerta("error", "el nombre del producto no es valido", Alert.AlertType.ERROR);
            return false;
        }

        try {
            double pre = Double.parseDouble(txtPrecio.getText().trim());
            int stk = Integer.parseInt(txtStock.getText().trim());

            if (pre <= 0) {
                mostrarAlerta("error", "el precio debe ser mayor a 0", Alert.AlertType.ERROR);
                return false;
            }
            if (stk < 0) {
                mostrarAlerta("error", "el stock no puede ser negativo", Alert.AlertType.ERROR);
                return false;
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("error", "el precio y el stock deben ser numeros", Alert.AlertType.ERROR);
            return false;
        }

        return true;
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}