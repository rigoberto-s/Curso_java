package practica.udemy.tareasr.config;


//por que no hacemos esta calse component y nos ahorramos el bean
//dice el instructror que depende que que tal si esta en una libreria externa a la que
// yo no tengo acceso al codigo y puede que yo nesesite hacer una configuracion sobre esa clase
// modificando los atributos de la clase, llamdno algun metodo, devolviendo un objeto de esa clase configurado
// voy a nesesesitar clases a las que yo no tengo acceso voy a midificarlas y configurarlas para lo que yo quiero y inyectarlas
// y eso solo lo voy a poder hacer con un bean no con un component, no puedo definir esa clase como un component por qe ya esta definida, yo con el bean la modifico
// no la he midificado la he instanciado como yo he querido
public class ClasePrueba {

    private String nombre;

    public ClasePrueba(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
