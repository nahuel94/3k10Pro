import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {//TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("3k10");
        RegistroPropiedad registro1 = RegistroPropiedad.builder()
                .idRegistro(1)
                .nombreRegistro("Capital Mendoza")
                .build();

        //Crear lotes
        Lote lote1 = Lote.builder()
                .idPadron(123)
                .domicilio("suipacha 123")
                .superficie(100.0)
                .build();

        registro1.registrarLote(lote1, "02/08/2025");

        Edificio edificio1 = Edificio.builder()
                .idEdificio(1)
                .nombre("Presidente")
                .superficieConstruida(50)
                .build();

        registro1.construirEdificio(lote1, edificio1);

        Lote lote2 = Lote.builder()
                .idPadron(555)
                .domicilio("Rodriguez 390")
                .superficie(100.0)
                .build();

        Edificio edificio2 = Edificio.builder()
                .idEdificio(22)
                .nombre("Chioffi")
                .superficieConstruida(70)
                .build();



        registro1.construirEdificio(lote2, edificio2);

        registro1.getEscritura();

    }
}
