package ar.centro8.banco;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class Cheque {
    private String bancoEmisor;
    private LocalDate fecha;
    private double montoCheque;

}
