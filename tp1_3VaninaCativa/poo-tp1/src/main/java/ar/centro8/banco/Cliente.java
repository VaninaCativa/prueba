package ar.centro8.banco;

import lombok.AllArgsConstructor;
import lombok.Data;
@Data
//evita crear anotacion de cada funcion por separado 
//getter,setter,toString,atributos equals() y hascode()
@AllArgsConstructor
//genera constructor completo
public abstract class Cliente {
    private int numeroCliente;
}
