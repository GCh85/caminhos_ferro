package atec.poo.ui;

import atec.poo.ui.exceptions.FormatoInvalidoException;
import atec.poo.ui.exceptions.TipoEntradaInvalidoException;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class LerHora extends Ler<LocalTime>{
    public LerHora(String pedido) {
        super(pedido, null);
    }

    @Override
    public void parse(String in) throws FormatoInvalidoException, TipoEntradaInvalidoException {
        try{
            //Formato HH:mm
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
            this.valor=LocalTime.parse(in, formatter);
        }catch (DateTimeParseException e){
            throw new FormatoInvalidoException("Horas aceites no formato <HH:mm>: ");
        }
    }
}
