package Ex5;

import java.util.HashMap;
import java.util.Map;

public class DocumentoRegistry {

    private Map<String, DocumentoPrototype> prototipos;

    public DocumentoRegistry() {
        this.prototipos = new HashMap<>();
        inicializarPrototipos();
    }

    private void inicializarPrototipos() {
        prototipos.put("curriculo", new ModeloCurriculo());
        prototipos.put("relatorio", new ModeloRelatorio());
        prototipos.put("proposta", new ModeloPropostaComercial());
    }

    public DocumentoPrototype getDocumento(String tipo) {
        DocumentoPrototype prototipo = prototipos.get(tipo);
        if (prototipo != null) {
            return prototipo.clonar();
        }
        throw new IllegalArgumentException("Tipo de documento desconhecido: " + tipo);
    }

    public void adicionarPrototipo(String tipo, DocumentoPrototype prototipo) {
        prototipos.put(tipo, prototipo);
    }

    public void removerPrototipo(String tipo) {
        prototipos.remove(tipo);
    }
}
