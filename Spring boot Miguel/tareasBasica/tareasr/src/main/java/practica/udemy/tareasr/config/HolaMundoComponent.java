package practica.udemy.tareasr.config;

import org.springframework.stereotype.Component;

@Component
public class HolaMundoComponent {
    
    public int numero;



    public HolaMundoComponent(){
        this.numero = (int)Math.floor(Math.random()*10+1);
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public HolaMundoComponent(int numero){
        this.numero=numero;
    }
}
