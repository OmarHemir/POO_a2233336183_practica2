package practica2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;


class concepto {
    String codigo, insumo, descripcion, unidadmedida;
}

class Insumo {
    String codigo;
    String costo; 
}

class Catalogoinsumo {
    ArrayList<Insumo> insumos = new ArrayList<>(); //
}

class catalogo {
    ArrayList<concepto> materiales = new ArrayList<>();
    ArrayList<concepto> manodeobra = new ArrayList<>();
    ArrayList<concepto> maquinariayequipo = new ArrayList<>();
    ArrayList<concepto> servicios = new ArrayList<>();
}

public class ejercicio1 {
    static catalogo catalogo;
    static Catalogoinsumo catalogoinsumo; 

    public static String mostrarmenu(String[] opciones) { 
        String cadena ="";
        for (String info:opciones)
            cadena = cadena + info + "\n";
        cadena = cadena + "Que opcion deseas";
        return cadena;
    }

    public static String dialogo(String texto) throws IOException {
        System.out.print(texto + " : ");
        BufferedReader lectura = new BufferedReader(new InputStreamReader(System.in));
        return lectura.readLine();
    }

    public static String desplegarMenu(String Titulo1, String[] menu) throws IOException {
        System.out.println(Titulo1 + "\n");
        return dialogo(mostrarmenu(menu));
    }


    public static void main(String[] args) throws IOException {
        String opcion = "";
        String membrete = "Sistema de Catalogo de Insumo";

        String[] datosmenu = {"1.-Altas", "2.-Bajas", "3.-Listado de Catalogo", "4.-Costo de Insumos", "5.-Modificar Concepto", "6.-Salida"};
        
        CrearCatalogo(); //
        
        do {
            opcion = desplegarMenu(membrete + "\n Menu de punto de Venta", datosmenu).trim();
            switch (opcion) {
                case "1": Altas(); break;
                case "2": 
                    System.out.println("Bajas de Conceptos del Catalogo\n\n");
                    BajasConceptos(); 
                    break;
                case "3": Listado(); break;
                case "4": 

                    if (catalogo.materiales.isEmpty() && catalogo.manodeobra.isEmpty() && 
                        catalogo.maquinariayequipo.isEmpty() && catalogo.servicios.isEmpty()) {
                        System.out.println("El catalogo esta vacio, no se puede gestionar costos.");
                    } else {
                        SubMenuCostoInsumos(); 
                    }
                    break;
                case "5": Modificar(); break;
                case "6": System.out.println("Elegiste salida"); break;
                default: System.out.println("Esta opcion no existe"); break;
            }
        } while ((opcion.compareTo("6") != 0) && (!opcion.isEmpty()));
        System.out.println("Hasta Pronto");
        System.exit(0);
    }


    public static void CrearCatalogo() {
        catalogo = new catalogo();
        catalogo.manodeobra = new ArrayList<>();
        catalogo.maquinariayequipo = new ArrayList<>();
        catalogo.materiales = new ArrayList<>();
        catalogo.servicios = new ArrayList<>();

        catalogoinsumo = new Catalogoinsumo(); //
    }


    public static boolean existe(String codigo) {
        return BuscarConcepto(codigo) != null;
    }


    public static concepto BuscarConcepto(String codigo) {
        for (concepto n : catalogo.materiales) if (n.codigo.equals(codigo)) return n;
        for (concepto n : catalogo.manodeobra) if (n.codigo.equals(codigo)) return n;
        for (concepto n : catalogo.maquinariayequipo) if (n.codigo.equals(codigo)) return n;
        for (concepto n : catalogo.servicios) if (n.codigo.equals(codigo)) return n;
        return null;
    }


    public static void BajasConceptos() throws IOException {
        String codigo = dialogo("Introduce el codigo del Concepto ");
        if (existe(codigo)) {
            concepto nodo = BuscarConcepto(codigo);
            String opcion = dialogo("Deseas eliminar a " + nodo.insumo + " [Y/N]").toUpperCase().trim();
            if (opcion.equals("Y")) {
                RemoverConceptos(codigo);
            }
        } else {
            System.out.println("el codigo no existe no se puede eliminar");
        }
    }

    public static void RemoverConceptos(String codigo) {
        borrarConIterador(catalogo.materiales, codigo);
        borrarConIterador(catalogo.manodeobra, codigo);
        borrarConIterador(catalogo.maquinariayequipo, codigo);
        borrarConIterador(catalogo.servicios, codigo);
        System.out.println("Registro eliminado.");
    }

    private static void borrarConIterador(ArrayList<concepto> lista, String codigo) {
        Iterator<concepto> it = lista.iterator();
        while (it.hasNext()) {
            if (it.next().codigo.equals(codigo)) {
                it.remove();
            }
        }
    }
    public static void Modificar() throws IOException {
        String codigo = dialogo("Introduce el codigo para modificar");
        if (existe(codigo)) {
            concepto nodo = BuscarConcepto(codigo);
            System.out.println("Concepto: " + nodo.insumo + " | Descripcion actual: " + nodo.descripcion);
            String confirm = dialogo("¿Desea modificar la descripción? [S/N]").toUpperCase().trim();
            if (confirm.equals("S")) {
                nodo.descripcion = dialogo("Introduce la nueva descripcion");
                System.out.println("Registro actualizado.");
            }
        } else {
            System.out.println("El codigo no existe.");
        }
    }


    public static void SubMenuCostoInsumos() throws IOException {
        String opcion = "";
        String[] datosmenu = {"1.-Alta Costo", "2.-Modificacion Costo", "3.-Listado de Costos", "6.-Salida"};
        do {
            opcion = desplegarMenu("\n Menu de Listado de Costo de Insumos", datosmenu).trim();
            switch (opcion) {
                case "1": EstablecerPrecio(); break;
                case "2": ModificarPrecio(); break;
                case "3": ListarPrecios(); break;
                case "6": System.out.println("Elegiste salida"); break;
                default: System.out.println("Esta opcion no existe"); break;
            }
        } while ((opcion.compareTo("6") != 0) && (!opcion.isEmpty()));
    }

    public static void EstablecerPrecio() throws IOException {
        String codigo = dialogo("Introduce el codigo del insumo");
        if (existe(codigo)) {
            Insumo nuevo = new Insumo();
            nuevo.codigo = codigo;
            nuevo.costo = dialogo("Introduce el precio");
            catalogoinsumo.insumos.add(nuevo);
            System.out.println("Precio establecido.");
        } else {
            System.out.println("El codigo no existe, no se puede agregar precio.");
        }
    }

    public static void ModificarPrecio() throws IOException {
        String codigo = dialogo("Introduce el codigo para modificar precio");
        Insumo encontrado = null;
        for (Insumo i : catalogoinsumo.insumos) {
            if (i.codigo.equals(codigo)) encontrado = i;
        }

        if (encontrado != null) {
            encontrado.costo = dialogo("Introduce el nuevo precio");
            System.out.println("Precio actualizado.");
        } else {
            System.out.println("No se encontro un precio registrado para este codigo.");
        }
    }

    public static void ListarPrecios() {
        System.out.println("\n--- LISTADO DE PRECIOS ---");
        for (Insumo i : catalogoinsumo.insumos) {
            System.out.println("Codigo: " + i.codigo + " | Costo: " + i.costo);
        }
    }

    // --- MÉTODOS DE SOPORTE (ALTAS Y LISTADO) ---
    public static void Altas() throws IOException {
        String[] menuA = {"1.-Materiales", "2.-Mano de Obra", "3.-Maquinaria", "4.-Servicios", "6.-Salida"};
        String op = desplegarMenu("\n Menu de Altas", menuA).trim();
        if (op.equals("1")) AltasConceptos(catalogo.materiales);
        else if (op.equals("2")) AltasConceptos(catalogo.manodeobra);
        else if (op.equals("3")) AltasConceptos(catalogo.maquinariayequipo);
        else if (op.equals("4")) AltasConceptos(catalogo.servicios);
    }

    public static void AltasConceptos(ArrayList<concepto> lista) throws IOException {
        concepto nodo = new concepto();
        nodo.codigo = dialogo("Codigo");
        if (!existe(nodo.codigo)) {
            nodo.insumo = dialogo("Nombre");
            nodo.descripcion = dialogo("Descripcion");
            nodo.unidadmedida = dialogo("Unidad");
            lista.add(nodo);
        } else System.out.println("Codigo ya existe.");
    }

    public static void Listado() {
        System.out.println("\n--- MATERIALES ---");
        for (concepto c : catalogo.materiales) System.out.println(c.codigo + " - " + c.insumo);
        System.out.println("\n--- MANO DE OBRA ---");
        for (concepto c : catalogo.manodeobra) System.out.println(c.codigo + " - " + c.insumo);
    }
}