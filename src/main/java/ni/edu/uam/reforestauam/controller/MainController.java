package ni.edu.uam.reforestauam.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.util.StringConverter;
import ni.edu.uam.reforestauam.dao.ArbolDAO;
import ni.edu.uam.reforestauam.dao.EspecieDAO;
import ni.edu.uam.reforestauam.dao.MantenimientoDAO;
import ni.edu.uam.reforestauam.model.Arbol;
import ni.edu.uam.reforestauam.model.Especie;
import ni.edu.uam.reforestauam.model.Mantenimiento;

import java.io.File;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class MainController {

    private final ArbolDAO arbolDAO = new ArbolDAO();
    private final EspecieDAO especieDAO = new EspecieDAO();
    private final MantenimientoDAO mantenimientoDAO = new MantenimientoDAO();

    // ===== PESTAÑA 1: RESUMEN AMBIENTAL =====
    @FXML private Label lblTotalArboles;
    @FXML private Label lblTotalCO2;
    @FXML private Label lblTotalO2;
    @FXML private Label lblSaludables;
    @FXML private PieChart chartEspecies;
    @FXML private BarChart<String, Number> chartEstados;

    // ===== PESTAÑA 2: GESTIÓN DE ÁRBOLES =====
    @FXML private TableView<Arbol> tblArboles;
    @FXML private TableColumn<Arbol, String> colCodigo;
    @FXML private TableColumn<Arbol, String> colEspecie;
    @FXML private TableColumn<Arbol, String> colUbicacion;
    @FXML private TableColumn<Arbol, LocalDate> colFecha;
    @FXML private TableColumn<Arbol, String> colEstado;
    @FXML private TableColumn<Arbol, String> colResponsable;

    @FXML private TextField txtCodigo;
    @FXML private ComboBox<Especie> cmbEspecie;
    @FXML private TextField txtUbicacion;
    @FXML private DatePicker dpFechaSiembra;
    @FXML private ComboBox<String> cmbEstado;
    @FXML private TextField txtResponsable;
    @FXML private TextField txtRutaFoto;
    @FXML private ImageView imgPreview;

    // ===== PESTAÑA 3: SEGUIMIENTO Y MANTENIMIENTO =====
    @FXML private ComboBox<Arbol> cmbArbolMantenimiento;
    @FXML private TableView<Mantenimiento> tblMantenimientos;
    @FXML private TableColumn<Mantenimiento, LocalDate> colMantFecha;
    @FXML private TableColumn<Mantenimiento, String> colMantActividad;
    @FXML private TableColumn<Mantenimiento, Double> colMantAltura;
    @FXML private TableColumn<Mantenimiento, String> colMantResponsable;
    @FXML private TableColumn<Mantenimiento, String> colMantObs;

    @FXML private DatePicker dpMantFecha;
    @FXML private ComboBox<String> cmbTipoActividad;
    @FXML private TextField txtAlturaCm;
    @FXML private ComboBox<String> cmbNuevoEstado;
    @FXML private TextField txtMantResponsable;
    @FXML private TextArea txtObservaciones;

    // ===== PESTAÑA 4: EDUCACIÓN AMBIENTAL (ESPECIES) =====
    @FXML private TableView<Especie> tblEspecies;
    @FXML private TableColumn<Especie, String> colEspNombre;
    @FXML private TableColumn<Especie, String> colEspCientifico;
    @FXML private TableColumn<Especie, Double> colEspCO2;
    @FXML private TableColumn<Especie, Double> colEspO2;

    @FXML private TextField txtEspNombre;
    @FXML private TextField txtEspCientifico;
    @FXML private TextField txtEspCO2;
    @FXML private TextField txtEspO2;
    @FXML private TextArea txtEspCuidados;
    @FXML private TextArea txtEspBeneficios;

    @FXML
    public void initialize() {
        configurarTablas();
        configurarCombos();
        configurarGraficos();
        configurarSelecciones();
        cargarDatos();
    }

    private void configurarGraficos() {
        if (chartEspecies != null) {
            chartEspecies.setAnimated(false);
            chartEspecies.setLabelsVisible(false);
            chartEspecies.setLegendVisible(true);
        }
        if (chartEstados != null) {
            chartEstados.setAnimated(false);
            chartEstados.setLegendVisible(false);
            if (chartEstados.getYAxis() instanceof NumberAxis yAxis) {
                yAxis.setTickLabelFormatter(new StringConverter<>() {
                    @Override
                    public String toString(Number object) {
                        return String.valueOf(object.intValue());
                    }

                    @Override
                    public Number fromString(String string) {
                        return Integer.parseInt(string);
                    }
                });
            }
        }
    }

    private void configurarTablas() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colEspecie.setCellValueFactory(new PropertyValueFactory<>("nombreEspecie"));
        colUbicacion.setCellValueFactory(new PropertyValueFactory<>("ubicacion"));
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fechaSiembra"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colResponsable.setCellValueFactory(new PropertyValueFactory<>("responsable"));

        colMantFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        colMantActividad.setCellValueFactory(new PropertyValueFactory<>("tipoActividad"));
        colMantAltura.setCellValueFactory(new PropertyValueFactory<>("alturaCm"));
        colMantResponsable.setCellValueFactory(new PropertyValueFactory<>("responsable"));
        colMantObs.setCellValueFactory(new PropertyValueFactory<>("observaciones"));

        colEspNombre.setCellValueFactory(new PropertyValueFactory<>("nombreComun"));
        colEspCientifico.setCellValueFactory(new PropertyValueFactory<>("nombreCientifico"));
        colEspCO2.setCellValueFactory(new PropertyValueFactory<>("co2AnualKg"));
        colEspO2.setCellValueFactory(new PropertyValueFactory<>("o2AnualKg"));
    }

    private void configurarCombos() {
        ObservableList<String> estados = FXCollections.observableArrayList(
                "Saludable", "En crecimiento", "Requiere atención", "Enfermo"
        );
        cmbEstado.setItems(estados);
        cmbEstado.setValue("Saludable");

        cmbNuevoEstado.setItems(estados);
        cmbNuevoEstado.setValue("Saludable");

        cmbTipoActividad.setItems(FXCollections.observableArrayList(
                "Riego", "Poda", "Fertilización", "Control de plagas", "Medición de crecimiento", "Limpieza"
        ));

        dpFechaSiembra.setValue(LocalDate.now());
        dpMantFecha.setValue(LocalDate.now());
    }

    private void configurarSelecciones() {
        tblArboles.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, sel) -> {
            if (sel != null) {
                txtCodigo.setText(sel.getCodigo());
                txtUbicacion.setText(sel.getUbicacion());
                dpFechaSiembra.setValue(sel.getFechaSiembra());
                cmbEstado.setValue(sel.getEstado());
                txtResponsable.setText(sel.getResponsable());
                txtRutaFoto.setText(sel.getRutaFoto() != null ? sel.getRutaFoto() : "");
                mostrarFoto(sel.getRutaFoto());

                for (Especie e : cmbEspecie.getItems()) {
                    if (e.getIdEspecie() == sel.getIdEspecie()) {
                        cmbEspecie.setValue(e);
                        break;
                    }
                }
            }
        });

        tblEspecies.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, sel) -> {
            if (sel != null) {
                txtEspNombre.setText(sel.getNombreComun());
                txtEspCientifico.setText(sel.getNombreCientifico());
                txtEspCO2.setText(String.valueOf(sel.getCo2AnualKg()));
                txtEspO2.setText(String.valueOf(sel.getO2AnualKg()));
                txtEspCuidados.setText(sel.getRecomendacionesCuidado());
                txtEspBeneficios.setText(sel.getBeneficios());
            }
        });
    }

    @FXML
    public void cargarDatos() {
        try {
            List<Especie> especies = especieDAO.listarTodas();
            ObservableList<Especie> obsEspecies = FXCollections.observableArrayList(especies);
            tblEspecies.setItems(obsEspecies);
            cmbEspecie.setItems(obsEspecies);

            List<Arbol> arboles = arbolDAO.listarTodos();
            ObservableList<Arbol> obsArboles = FXCollections.observableArrayList(arboles);
            tblArboles.setItems(obsArboles);
            cmbArbolMantenimiento.setItems(obsArboles);

            Map<String, Double> stats = arbolDAO.obtenerEstadisticasAmbientales();
            lblTotalArboles.setText(String.valueOf(stats.getOrDefault("total", 0.0).intValue()));
            lblTotalCO2.setText(String.format("%.2f kg", stats.getOrDefault("co2", 0.0)));
            lblTotalO2.setText(String.format("%.2f kg", stats.getOrDefault("o2", 0.0)));
            lblSaludables.setText(String.valueOf(stats.getOrDefault("saludables", 0.0).intValue()));

            // Gráfico de pastel: árboles por especie
            if (chartEspecies != null) {
                ObservableList<PieChart.Data> pieData = FXCollections.observableArrayList();
                arbolDAO.contarPorEspecie().forEach((especie, cant) ->
                        pieData.add(new PieChart.Data(especie + " (" + cant + ")", cant))
                );
                chartEspecies.setData(pieData);
            }

            // Gráfico de barras: árboles por estado
            if (chartEstados != null) {
                Map<String, Integer> porEstado = arbolDAO.contarPorEstado();
                XYChart.Series<String, Number> serieEstados = new XYChart.Series<>();
                int maxCantidad = 1;
                for (Map.Entry<String, Integer> entry : porEstado.entrySet()) {
                    serieEstados.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
                    if (entry.getValue() > maxCantidad) {
                        maxCantidad = entry.getValue();
                    }
                }

                if (chartEstados.getXAxis() instanceof CategoryAxis xAxis) {
                    xAxis.setAutoRanging(false);
                    xAxis.setCategories(FXCollections.observableArrayList(porEstado.keySet()));
                }

                if (chartEstados.getYAxis() instanceof NumberAxis yAxis) {
                    int upper = maxCantidad + 1;
                    yAxis.setAutoRanging(false);
                    yAxis.setLowerBound(0);
                    yAxis.setUpperBound(upper);
                    yAxis.setTickUnit(Math.max(1, (int) Math.ceil(upper / 5.0)));
                    yAxis.setMinorTickVisible(false);
                }

                chartEstados.getData().clear();
                chartEstados.getData().add(serieEstados);
            }
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de conexión", mensajeAmigableSQL(e));
        }
    }

    // ===== ACCIONES DE ÁRBOLES =====
    @FXML
    private void seleccionarFoto() {
        FileChooser fc = new FileChooser();
        fc.setTitle("Seleccionar fotografía del árbol");
        fc.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Imágenes", "*.png", "*.jpg", "*.jpeg")
        );
        File file = fc.showOpenDialog(txtRutaFoto.getScene().getWindow());
        if (file != null) {
            txtRutaFoto.setText(file.getAbsolutePath());
            mostrarFoto(file.getAbsolutePath());
        }
    }

    private void mostrarFoto(String ruta) {
        if (ruta != null && !ruta.isBlank()) {
            File f = new File(ruta);
            if (f.exists()) {
                imgPreview.setImage(new Image(f.toURI().toString()));
                return;
            }
        }
        imgPreview.setImage(null);
    }

    @FXML
    private void guardarArbol() {
        String codigo = txtCodigo.getText().trim();
        if (codigo.isEmpty() || cmbEspecie.getValue() == null || txtUbicacion.getText().isBlank()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campos incompletos",
                    "Por favor completa el código, la especie y la ubicación del árbol.");
            return;
        }

        boolean codigoRepetido = tblArboles.getItems().stream()
                .anyMatch(a -> a.getCodigo().equalsIgnoreCase(codigo));
        if (codigoRepetido) {
            mostrarAlerta(Alert.AlertType.WARNING, "Código duplicado",
                    "El código \"" + codigo + "\" ya está registrado en otro árbol.");
            return;
        }

        try {
            Arbol a = construirArbolDesdeFormulario();
            arbolDAO.insertar(a);
            limpiarFormArbol();
            cargarDatos();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Registro guardado",
                    "El árbol se registró correctamente.");
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "No se pudo guardar", mensajeAmigableSQL(e));
        }
    }

    @FXML
    private void actualizarArbol() {
        Arbol sel = tblArboles.getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida",
                    "Selecciona un árbol de la tabla para actualizar.");
            return;
        }

        String codigo = txtCodigo.getText().trim();
        if (codigo.isEmpty() || cmbEspecie.getValue() == null || txtUbicacion.getText().isBlank()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campos incompletos",
                    "Por favor completa el código, la especie y la ubicación del árbol.");
            return;
        }

        boolean codigoRepetido = tblArboles.getItems().stream()
                .anyMatch(a -> a.getIdArbol() != sel.getIdArbol() && a.getCodigo().equalsIgnoreCase(codigo));
        if (codigoRepetido) {
            mostrarAlerta(Alert.AlertType.WARNING, "Código duplicado",
                    "El código \"" + codigo + "\" ya pertenece a otro árbol.");
            return;
        }

        try {
            Arbol a = construirArbolDesdeFormulario();
            a.setIdArbol(sel.getIdArbol());
            arbolDAO.actualizar(a);
            limpiarFormArbol();
            cargarDatos();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Registro actualizado",
                    "Los datos del árbol se actualizaron correctamente.");
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "No se pudo actualizar", mensajeAmigableSQL(e));
        }
    }

    @FXML
    private void eliminarArbol() {
        Arbol sel = tblArboles.getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida",
                    "Selecciona un árbol de la tabla para eliminar.");
            return;
        }
        try {
            arbolDAO.eliminar(sel.getIdArbol());
            limpiarFormArbol();
            cargarDatos();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Registro eliminado",
                    "El árbol fue eliminado correctamente.");
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "No se pudo eliminar", mensajeAmigableSQL(e));
        }
    }

    @FXML
    private void limpiarFormArbol() {
        txtCodigo.clear();
        cmbEspecie.setValue(null);
        txtUbicacion.clear();
        dpFechaSiembra.setValue(LocalDate.now());
        cmbEstado.setValue("Saludable");
        txtResponsable.clear();
        txtRutaFoto.clear();
        imgPreview.setImage(null);
        tblArboles.getSelectionModel().clearSelection();
    }

    private Arbol construirArbolDesdeFormulario() {
        Arbol a = new Arbol();
        a.setCodigo(txtCodigo.getText().trim());
        a.setIdEspecie(cmbEspecie.getValue().getIdEspecie());
        a.setUbicacion(txtUbicacion.getText().trim());
        a.setFechaSiembra(dpFechaSiembra.getValue() != null ? dpFechaSiembra.getValue() : LocalDate.now());
        a.setEstado(cmbEstado.getValue());
        a.setResponsable(txtResponsable.getText().trim());
        a.setRutaFoto(txtRutaFoto.getText().trim());
        return a;
    }

    // ===== ACCIONES DE MANTENIMIENTO =====
    @FXML
    private void cargarMantenimientosDeArbol() {
        Arbol sel = cmbArbolMantenimiento.getValue();
        if (sel == null) return;
        try {
            tblMantenimientos.setItems(
                    FXCollections.observableArrayList(mantenimientoDAO.listarPorArbol(sel.getIdArbol()))
            );
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al cargar historial", mensajeAmigableSQL(e));
        }
    }

    @FXML
    private void guardarMantenimiento() {
        Arbol arbol = cmbArbolMantenimiento.getValue();
        if (arbol == null || cmbTipoActividad.getValue() == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campos incompletos",
                    "Selecciona un árbol y el tipo de actividad realizada.");
            return;
        }
        try {
            double altura = txtAlturaCm.getText().isBlank() ? 0.0 : Double.parseDouble(txtAlturaCm.getText().trim());
            if (altura < 0) {
                mostrarAlerta(Alert.AlertType.WARNING, "Dato inválido",
                        "La altura no puede ser un número negativo.");
                return;
            }

            Mantenimiento m = new Mantenimiento();
            m.setIdArbol(arbol.getIdArbol());
            m.setFecha(dpMantFecha.getValue() != null ? dpMantFecha.getValue() : LocalDate.now());
            m.setTipoActividad(cmbTipoActividad.getValue());
            m.setAlturaCm(altura);
            m.setResponsable(txtMantResponsable.getText().trim());
            m.setObservaciones(txtObservaciones.getText().trim());

            mantenimientoDAO.insertar(m);

            if (cmbNuevoEstado.getValue() != null) {
                arbolDAO.actualizarEstado(arbol.getIdArbol(), cmbNuevoEstado.getValue());
            }

            txtAlturaCm.clear();
            txtMantResponsable.clear();
            txtObservaciones.clear();
            cargarMantenimientosDeArbol();
            cargarDatos();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Seguimiento registrado",
                    "La actividad de mantenimiento se guardó correctamente.");
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Dato inválido",
                    "La altura debe ser un valor numérico (ejemplo: 145.5).");
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "No se pudo guardar", mensajeAmigableSQL(e));
        }
    }

    @FXML
    private void eliminarMantenimiento() {
        Mantenimiento sel = tblMantenimientos.getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida",
                    "Selecciona un registro de mantenimiento para eliminar.");
            return;
        }
        try {
            mantenimientoDAO.eliminar(sel.getIdMantenimiento());
            cargarMantenimientosDeArbol();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Registro eliminado",
                    "El mantenimiento fue eliminado correctamente.");
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "No se pudo eliminar", mensajeAmigableSQL(e));
        }
    }

    // ===== ACCIONES DE ESPECIES =====
    @FXML
    private void guardarEspecie() {
        String nombre = txtEspNombre.getText().trim();
        if (nombre.isEmpty() || txtEspCientifico.getText().isBlank()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campos incompletos",
                    "Ingresa el nombre común y el nombre científico de la especie.");
            return;
        }

        boolean nombreRepetido = tblEspecies.getItems().stream()
                .anyMatch(es -> es.getNombreComun().equalsIgnoreCase(nombre));
        if (nombreRepetido) {
            mostrarAlerta(Alert.AlertType.WARNING, "Especie duplicada",
                    "La especie \"" + nombre + "\" ya está registrada en el catálogo.");
            return;
        }

        try {
            Especie e = new Especie();
            e.setNombreComun(nombre);
            e.setNombreCientifico(txtEspCientifico.getText().trim());
            e.setCo2AnualKg(Double.parseDouble(txtEspCO2.getText().trim()));
            e.setO2AnualKg(Double.parseDouble(txtEspO2.getText().trim()));
            e.setRecomendacionesCuidado(txtEspCuidados.getText().trim());
            e.setBeneficios(txtEspBeneficios.getText().trim());

            especieDAO.insertar(e);
            limpiarFormEspecie();
            cargarDatos();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Especie registrada",
                    "La especie se agregó correctamente al catálogo.");
        } catch (NumberFormatException ex) {
            mostrarAlerta(Alert.AlertType.WARNING, "Dato inválido",
                    "Los valores de CO₂ y O₂ deben ser numéricos (ejemplo: 21.5).");
        } catch (SQLException ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "No se pudo guardar", mensajeAmigableSQL(ex));
        }
    }

    @FXML
    private void eliminarEspecie() {
        Especie sel = tblEspecies.getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida",
                    "Selecciona una especie de la tabla para eliminar.");
            return;
        }
        try {
            especieDAO.eliminar(sel.getIdEspecie());
            limpiarFormEspecie();
            cargarDatos();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Especie eliminada",
                    "La especie fue eliminada del catálogo.");
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "No se pudo eliminar", mensajeAmigableSQL(e));
        }
    }

    @FXML
    private void limpiarFormEspecie() {
        txtEspNombre.clear();
        txtEspCientifico.clear();
        txtEspCO2.clear();
        txtEspO2.clear();
        txtEspCuidados.clear();
        txtEspBeneficios.clear();
        tblEspecies.getSelectionModel().clearSelection();
    }

    // ===== UTILIDADES DE MENSAJES =====
    private String mensajeAmigableSQL(SQLException e) {
        String sqlState = e.getSQLState();
        if ("23505".equals(sqlState)) {
            return "Ya existe un registro con ese código o nombre. Verifica e intenta con otro.";
        }
        if ("23503".equals(sqlState)) {
            return "No se puede eliminar porque este registro está siendo utilizado por otros datos.";
        }
        if ("23502".equals(sqlState)) {
            return "Faltan datos obligatorios por completar.";
        }
        if ("08001".equals(sqlState) || "08006".equals(sqlState) || "57P01".equals(sqlState)) {
            return "No hay conexión con la base de datos. Verifica que PostgreSQL esté activo.";
        }
        return "Ocurrió un inconveniente al procesar la solicitud. Intenta nuevamente.";
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}