package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import modelo.Persona;
import java.io.*;
import java.util.ArrayList;

public class VentanaPrincipal extends JFrame {
    
    private JTextField txtNombre, txtCarrera, txtSemestre, txtEdad, txtCorreo, txtNumero;
    private JComboBox<String> cmbGenero;
    private JButton btnAgregar, btnLimpiar, btnSalir, btnGuardar, btnCargar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JList<String> listaResumen;
    private DefaultListModel<String> modeloLista;
    private ButtonGroup grupoOpciones;
    private ArrayList<Persona> personas;
    private final String CARPETA_DATOS = "data";
    private String ARCHIVO;
    
    public VentanaPrincipal() {
        personas = new ArrayList<>();
        
        try {
            inicializarArchivo();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                "Error al inicializar el sistema de archivos:\n" + e.getMessage(),
                "Error Critico",
                JOptionPane.ERROR_MESSAGE);
        }
        
        inicializarComponentes();
        configurarVentana();
    }
    
    private void inicializarArchivo() throws IOException {
        String rutaProyecto = System.getProperty("user.dir");
        System.out.println("Ruta del proyecto: " + rutaProyecto);
        
        File carpeta = new File(rutaProyecto, CARPETA_DATOS);
        
        if (!carpeta.exists()) {
            boolean creada = carpeta.mkdir();
            if (creada) {
                System.out.println("Carpeta 'data' creada exitosamente en: " + carpeta.getAbsolutePath());
            } else {
                throw new IOException("No se pudo crear la carpeta: " + carpeta.getAbsolutePath());
            }
        } else {
            System.out.println("Carpeta 'data' ya existe en: " + carpeta.getAbsolutePath());
        }
        
        ARCHIVO = carpeta.getAbsolutePath() + File.separator + "personas.txt";
        System.out.println("Archivo configurado en: " + ARCHIVO);
        
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            boolean creado = archivo.createNewFile();
            if (creado) {
                System.out.println("Archivo 'personas.txt' creado exitosamente");
            } else {
                throw new IOException("No se pudo crear el archivo: " + ARCHIVO);
            }
        } else {
            System.out.println("Archivo 'personas.txt' ya existe");
        }
        
        if (!archivo.canRead() || !archivo.canWrite()) {
            throw new IOException("No hay permisos de lectura/escritura en: " + ARCHIVO);
        }
        
        System.out.println("Sistema de archivos inicializado correctamente");
    }
    
    private void inicializarComponentes() {
        setLayout(new BorderLayout(10, 10));
        
        JPanel contenedorPrincipal = new JPanel(new BorderLayout(10, 10));
        contenedorPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        contenedorPrincipal.add(crearPanelFormulario(), BorderLayout.NORTH);
        contenedorPrincipal.add(crearPanelTabla(), BorderLayout.CENTER);
        contenedorPrincipal.add(crearPanelBotones(), BorderLayout.SOUTH);
        
        add(contenedorPrincipal, BorderLayout.CENTER);
        add(crearPanelLateral(), BorderLayout.EAST);
    }
    
    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel(new GridLayout(4, 4, 10, 10));
        
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(100, 149, 237)),
            "Registro de Estudiante"
        ));
        
        panel.add(new JLabel("Nombre:"));
        txtNombre = new JTextField(15);
        panel.add(txtNombre);
        
        panel.add(new JLabel("Edad:"));
        txtEdad = new JTextField(15);
        panel.add(txtEdad);
        
        panel.add(new JLabel("Correo:"));
        txtCorreo = new JTextField(15);
        panel.add(txtCorreo);
        
        panel.add(new JLabel("Carrera:"));
        txtCarrera = new JTextField(15);
        panel.add(txtCarrera);
        
        panel.add(new JLabel("Semestre:"));
        txtSemestre = new JTextField(15);
        panel.add(txtSemestre);
        
        panel.add(new JLabel("Genero:"));
        cmbGenero = new JComboBox<>(new String[]{"Masculino", "Femenino", "Otro"});
        panel.add(cmbGenero);
        
        panel.add(new JLabel("Numero de Contacto:"));
        txtNumero = new JTextField(15);
        panel.add(txtNumero);
        
        panel.add(new JLabel(""));
        panel.add(new JLabel(""));
        
        return panel;
    }
    
    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(100, 149, 237)), 
            "Personas Registradas"
        ));
        
        String[] columnas = {"Nombre", "Carrera", "Semestre", "Edad", "Genero", "Correo"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.setRowHeight(25);
        
        JScrollPane scrollTabla = new JScrollPane(tabla);
        panel.add(scrollTabla, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        grupoOpciones = new ButtonGroup();
        JRadioButton rbArchivo = new JRadioButton("Modo Archivo", true);
        JRadioButton rbMemoria = new JRadioButton("Modo Memoria");
        grupoOpciones.add(rbArchivo);
        grupoOpciones.add(rbMemoria);
        
        btnAgregar = new JButton("Agregar");
        btnLimpiar = new JButton("Limpiar");
        btnGuardar = new JButton("Guardar");
        btnCargar = new JButton("Cargar");
        btnSalir = new JButton("Salir");
        
        btnAgregar.setBackground(new Color(76, 175, 80));
        btnAgregar.setForeground(Color.WHITE);
        btnAgregar.setFocusPainted(false);
        
        btnGuardar.setBackground(new Color(33, 150, 243));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        
        btnSalir.setBackground(new Color(244, 67, 54));
        btnSalir.setForeground(Color.WHITE);
        btnSalir.setFocusPainted(false);
        
        rbArchivo.addActionListener(e -> {
            btnGuardar.setEnabled(true);
            btnCargar.setEnabled(true);
            JOptionPane.showMessageDialog(VentanaPrincipal.this,
                "Modo Archivo activado\nLos datos se guardaran en 'personas.txt'",
                "Modo Archivo",
                JOptionPane.INFORMATION_MESSAGE);
        });
        
        rbMemoria.addActionListener(e -> {
            btnGuardar.setEnabled(false);
            btnCargar.setEnabled(false);
            JOptionPane.showMessageDialog(VentanaPrincipal.this,
                "Modo Memoria activado\nLos datos solo existiran mientras la app este abierta.\nAl cerrar, se perderan todos los datos.",
                "Modo Memoria",
                JOptionPane.WARNING_MESSAGE);
        });
        
        btnAgregar.addActionListener(e -> agregarPersona());
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        btnGuardar.addActionListener(e -> guardarArchivo());
        btnCargar.addActionListener(e -> cargarArchivo());
        btnSalir.addActionListener(e -> salir());
        
        panel.add(rbArchivo);
        panel.add(rbMemoria);
        panel.add(new JSeparator(SwingConstants.VERTICAL));
        panel.add(btnAgregar);
        panel.add(btnLimpiar);
        panel.add(btnGuardar);
        panel.add(btnCargar);
        panel.add(btnSalir);
        
        return panel;
    }
    
    private JPanel crearPanelLateral() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(100, 149, 237)), 
            "Resumen (JList)"
        ));
        
        modeloLista = new DefaultListModel<>();
        listaResumen = new JList<>(modeloLista);
        listaResumen.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollLista = new JScrollPane(listaResumen);
        scrollLista.setPreferredSize(new Dimension(250, 0));
        panel.add(scrollLista, BorderLayout.CENTER);
        
        JButton btnEliminarLista = new JButton("Eliminar Seleccionado");
        btnEliminarLista.addActionListener(e -> eliminarPersonaSeleccionada());
        panel.add(btnEliminarLista, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private void agregarPersona() {
        if (!validarCampos()) {
            return;
        }
        
        try {
            String nombre = txtNombre.getText().trim();
            String carrera = txtCarrera.getText().trim();
            int semestre = Integer.parseInt(txtSemestre.getText().trim());
            int edad = Integer.parseInt(txtEdad.getText().trim());
            String genero = (String) cmbGenero.getSelectedItem();
            String correo = txtCorreo.getText().trim();
            int numero = Integer.parseInt(txtNumero.getText().trim());
            
            // Crear persona con el orden del constructor: nombre, semestre, carrera, genero, correo, edad, numero
            Persona persona = new Persona(nombre, semestre, carrera, genero, correo, edad, numero);
            personas.add(persona);
            
            // Agregar fila en el orden de las columnas: Nombre, Carrera, Semestre, Edad, Genero, Correo
            Object[] fila = {nombre, carrera, semestre, edad, genero, correo};
            modeloTabla.addRow(fila);
            
            // Agregar a la lista
            modeloLista.addElement(nombre + " (" + edad + " años - " + carrera + ")");
            
            limpiarFormulario();
            
            JOptionPane.showMessageDialog(this, 
                "Persona agregada correctamente", 
                "Exito", 
                JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Error: Semestre y Edad deben ser numeros validos", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private boolean validarCampos() {
        if (txtNombre.getText().trim().isEmpty()) {
            mostrarError("El nombre no puede estar vacio");
            txtNombre.requestFocus();
            return false;
        }
        
        String nombre = txtNombre.getText().trim();
        for (char c : nombre.toCharArray()) {
            if (!Character.isLetter(c) && !Character.isWhitespace(c)) {
                mostrarError("El nombre solo debe contener letras y espacios");
                txtNombre.requestFocus();
                return false;
            }
        }
        
        if (txtEdad.getText().trim().isEmpty()) {
            mostrarError("La edad no puede estar vacia");
            txtEdad.requestFocus();
            return false;
        }
        
        try {
            int edad = Integer.parseInt(txtEdad.getText().trim());
            if (edad <= 0 || edad > 100) {
                mostrarError("La edad debe estar entre 1 y 100");
                txtEdad.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            mostrarError("La edad debe ser un numero valido");
            txtEdad.requestFocus();
            return false;
        }
        
        if (txtCorreo.getText().trim().isEmpty()) {
            mostrarError("El correo no puede estar vacio");
            txtCorreo.requestFocus();
            return false;
        }
        
        String correo = txtCorreo.getText().trim();
        if (!correo.contains("@") || !correo.contains(".")) {
            mostrarError("El correo debe tener un formato valido (ejemplo@dominio.com)");
            txtCorreo.requestFocus();
            return false;
        }
        
        if (txtCarrera.getText().trim().isEmpty()) {
            mostrarError("La carrera no puede estar vacia");
            txtCarrera.requestFocus();
            return false;
        }
        
        if (txtSemestre.getText().trim().isEmpty()) {
            mostrarError("El semestre no puede estar vacio");
            txtSemestre.requestFocus();
            return false;
        }
        
        try {
            int semestre = Integer.parseInt(txtSemestre.getText().trim());
            if (semestre <= 0 || semestre > 12) {
                mostrarError("El semestre debe estar entre 1 y 12");
                txtSemestre.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            mostrarError("El semestre debe ser un numero valido");
            txtSemestre.requestFocus();
            return false;
        }
        
        if (txtNumero.getText().trim().isEmpty()) {
            mostrarError("El numero de contacto no puede estar vacio");
            txtNumero.requestFocus();
            return false;
        }
        
        try {
            int numero = Integer.parseInt(txtNumero.getText().trim());
            if (numero <= 0) {
                mostrarError("El numero de contacto debe ser un numero positivo");
                txtNumero.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            mostrarError("El numero de contacto debe ser un numero valido");
            txtNumero.requestFocus();
            return false;
        }
        
        return true;
    }
    
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, 
            mensaje, 
            "Validacion", 
            JOptionPane.WARNING_MESSAGE);
    }
    
    private void limpiarFormulario() {
        txtNombre.setText("");
        txtEdad.setText("");
        txtCorreo.setText("");
        txtCarrera.setText("");
        txtSemestre.setText("");
        txtNumero.setText("");
        cmbGenero.setSelectedIndex(0);
        txtNombre.requestFocus();
    }
    
    private void guardarArchivo() {
        if (personas.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "No hay personas para guardar", 
                "Advertencia", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO, false))) {
            int contador = 0;
            
            for (Persona p : personas) {
                // Formato según toString(): nombre,carrera,semestre,edad,genero,correo,numero
                String linea = String.format("%s,%s,%d,%d,%s,%s,%d",
                    p.getNombre(),
                    p.getCarrera(),
                    p.getSemestre(),
                    p.getEdad(),
                    p.getGenero(),
                    p.getCorreo(),
                    p.getNumero()
                );
                
                bw.write(linea);
                bw.newLine();
                contador++;
                
                System.out.println("Guardando: " + linea);
            }
            
            bw.flush();
            
            File archivo = new File(ARCHIVO);
            System.out.println("Archivo guardado exitosamente: " + archivo.getAbsolutePath());
            System.out.println("Tamaño del archivo: " + archivo.length() + " bytes");
            
            JOptionPane.showMessageDialog(this, 
                "Datos guardados correctamente\n\n" +
                "Archivo: personas.txt\n" +
                "Ubicacion: " + archivo.getParent() + "\n" +
                "Personas guardadas: " + contador + "\n" +
                "Tamaño: " + archivo.length() + " bytes", 
                "Guardado Exitoso", 
                JOptionPane.INFORMATION_MESSAGE);
                
        } catch (IOException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Error al guardar el archivo\n\nError: " + ex.getMessage(), 
                "Error de Guardado", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void cargarArchivo() {
        File archivo = new File(ARCHIVO);
        
        System.out.println("Intentando cargar desde: " + archivo.getAbsolutePath());
        System.out.println("¿Archivo existe? " + archivo.exists());
        System.out.println("¿Es legible? " + archivo.canRead());
        System.out.println("Tamaño: " + archivo.length() + " bytes");
        
        if (!archivo.exists()) {
            int opcion = JOptionPane.showConfirmDialog(this, 
                "El archivo 'personas.txt' no existe\n\n" +
                "Ruta esperada:\n" + archivo.getAbsolutePath() + "\n\n" +
                "¿Desea crearlo ahora?", 
                "Archivo No Encontrado", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            
            if (opcion == JOptionPane.YES_OPTION) {
                try {
                    archivo.getParentFile().mkdirs();
                    archivo.createNewFile();
                    JOptionPane.showMessageDialog(this,
                        "Archivo creado exitosamente\n\nYa puede guardar datos.",
                        "Archivo Creado",
                        JOptionPane.INFORMATION_MESSAGE);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this,
                        "Error al crear archivo:\n" + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
            return;
        }
        
        if (archivo.length() == 0) {
            JOptionPane.showMessageDialog(this,
                "El archivo existe pero esta vacio\n\nAgregue personas y guardelas primero.",
                "Archivo Vacio",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            personas.clear();
            modeloTabla.setRowCount(0);
            modeloLista.clear();
            
            String linea;
            int contador = 0;
            int lineaNum = 0;
            
            while ((linea = br.readLine()) != null) {
                lineaNum++;
                System.out.println("Leyendo linea " + lineaNum + ": " + linea);
                
                if (linea.trim().isEmpty()) {
                    continue;
                }
                
                String[] datos = linea.split(",");
                System.out.println("Datos separados: " + datos.length + " campos");
                
                if (datos.length == 7) {
                    try {
                        // Orden según toString(): nombre,carrera,semestre,edad,genero,correo,numero
                        String nombre = datos[0].trim();
                        String carrera = datos[1].trim();
                        int semestre = Integer.parseInt(datos[2].trim());
                        int edad = Integer.parseInt(datos[3].trim());
                        String genero = datos[4].trim();
                        String correo = datos[5].trim();
                        int numero = Integer.parseInt(datos[6].trim());
                        
                        // Crear persona con el orden del constructor: nombre, semestre, carrera, genero, correo, edad, numero
                        Persona persona = new Persona(nombre, semestre, carrera, genero, correo, edad, numero);
                        personas.add(persona);
                        
                        // Agregar a tabla en el orden de las columnas: Nombre, Carrera, Semestre, Edad, Genero, Correo
                        Object[] fila = {nombre, carrera, semestre, edad, genero, correo};
                        modeloTabla.addRow(fila);
                        
                        // Agregar a lista
                        modeloLista.addElement(nombre + " (" + edad + " años - " + carrera + ")");
                        
                        contador++;
                        System.out.println("Persona cargada: " + nombre + ", " + edad + " años, " + correo);
                        
                    } catch (NumberFormatException ex) {
                        System.err.println("Error al parsear numeros en linea " + lineaNum + ": " + linea);
                        ex.printStackTrace();
                    }
                } else {
                    System.err.println("Formato incorrecto en linea " + lineaNum + " (esperado 7 campos, encontrado " + datos.length + "): " + linea);
                }
            }
            
            System.out.println("Carga completada: " + contador + " personas cargadas");
            
            JOptionPane.showMessageDialog(this, 
                "Datos cargados correctamente\n\n" +
                "Personas cargadas: " + contador + "\n" +
                "Desde: personas.txt", 
                "Carga Exitosa", 
                JOptionPane.INFORMATION_MESSAGE);
                
        } catch (IOException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Error al cargar el archivo\n\nError: " + ex.getMessage(), 
                "Error de Carga", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void eliminarPersonaSeleccionada() {
        int indiceSeleccionado = listaResumen.getSelectedIndex();
        
        if (indiceSeleccionado == -1) {
            JOptionPane.showMessageDialog(this,
                "Seleccione una persona de la lista",
                "Advertencia",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Esta seguro de eliminar esta persona?",
            "Confirmar Eliminacion",
            JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            personas.remove(indiceSeleccionado);
            modeloTabla.removeRow(indiceSeleccionado);
            modeloLista.remove(indiceSeleccionado);
            
            JOptionPane.showMessageDialog(this,
                "Persona eliminada correctamente",
                "Exito",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void salir() {
        int respuesta = JOptionPane.showConfirmDialog(this,
            "¿Esta seguro que desea salir?\n(Los datos no guardados se perderan)", 
            "Confirmar Salida", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        
        if (respuesta == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        }
    }
    
    private void configurarVentana() {
        setTitle("Gestion de Personas - Taller Parcial II");
        setSize(1200, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(900, 500));
    }
}