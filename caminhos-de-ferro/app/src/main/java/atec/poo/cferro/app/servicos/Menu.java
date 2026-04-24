package atec.poo.cferro.app.servicos;

import atec.poo.cferro.core.CaminhoFerro;
import atec.poo.ui.Comando;

public class Menu extends atec.poo.ui.Menu {

    public Menu(CaminhoFerro cf) {
        super(Labels.MENU_SERVICOS , new Comando<?>[]{
                new DoShowTodasEstacoes(cf),
                new DoShowTodosServicos(cf),
                new DoShowServicoNumero(cf),
                new DoShowServicosOrigemEm(cf),
                new DoShowServicosFimEm(cf),
                new DoShowServicosServemEstacao(cf),
                new DoShowSegmentosServico(cf)
        });
    }
}