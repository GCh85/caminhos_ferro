package atec.poo.ui;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import atec.poo.ui.exceptions.FormatoInvalidoException;
import atec.poo.ui.exceptions.TipoEntradaInvalidoException;

public class LerData extends Ler<LocalDate> {

    public LerData(String pedido) {
        super(pedido, null);
    }

    @Override
    public void parse(String in) throws FormatoInvalidoException, TipoEntradaInvalidoException {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            this.valor=LocalDate.parse(in, formatter);
        } catch (DateTimeParseException e) {
            throw new FormatoInvalidoException("Data aceites no formato <yyyy-MM-dd>: ");
        }

    }

}
