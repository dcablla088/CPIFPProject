import java.util.ArrayList;
import java.util.List;
import com.modeliosoft.modelio.javadesigner.annotations.objid;

@objid ("1cec0c72-1bf2-4a45-b2ba-c4650b1f251e")
public class Estudiante {
    @objid ("efefe703-017b-4e30-a1cf-b09471593f33")
    private String nombre;

    @objid ("53cacbaa-0ba8-4f80-b5a1-91dda2af2ea8")
    private int identificador;

    @objid ("520ec57f-8cec-47da-b150-d3d7e75a5b3f")
    private List<modulo> listaModulos = new ArrayList<modulo> ();

    @objid ("2b6adb65-4085-4265-9a31-d0e4c927fe90")
    private CPIFP cpifp;

}
