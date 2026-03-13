import java.util.ArrayList;
import java.util.List;

public class modulo {
    private String nombre;

    private int identificador;

    private List<Estudiante> listaEstudiantes = new ArrayList<Estudiante> ();

    private List<profesor> listaModulos = new ArrayList<profesor> ();

    private List<departamento> listaModulos = new ArrayList<departamento> ();

    public void setNombre(final String value) {
        // Automatically generated method. Please delete this comment before entering specific code.
        this.nombre = value;
    }

    public String getNombre() {
        // Automatically generated method. Please delete this comment before entering specific code.
        return this.nombre;
    }

    public void setIdentificador(final int value) {
        // Automatically generated method. Please delete this comment before entering specific code.
        this.identificador = value;
    }

    public int getIdentificador() {
        // Automatically generated method. Please delete this comment before entering specific code.
        return this.identificador;
    }

    public List<departamento> getListaModulos() {
        // Automatically generated method. Please delete this comment before entering specific code.
        return this.listaModulos;
    }

    public void setListaModulos(final List<departamento> value) {
        // Automatically generated method. Please delete this comment before entering specific code.
        this.listaModulos = value;
    }

}
