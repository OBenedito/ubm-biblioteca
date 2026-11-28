package biblioteca.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class Acervo {

    private final List<ItemAcervo> itens = new ArrayList<>();

    public void adicionar(ItemAcervo item) {
        if (contem(item)) {
            throw new IllegalArgumentException("Item ja existe no acervo: " + item);
        }
        itens.add(item);
    }

    public boolean remover(ItemAcervo item) {
        return itens.remove(item);
    }

    public boolean contem(ItemAcervo item) {
        return itens.contains(item);
    }

    public int tamanho() {
        return itens.size();
    }

    public ItemAcervo buscarPorTitulo(String titulo) throws ItemNaoEncontradoException {
        for (ItemAcervo item : itens) {
            if (item.getTitulo().equalsIgnoreCase(titulo)) {
                return item;
            }
        }
        throw new ItemNaoEncontradoException(titulo);
    }

    public int removerExtraviados() {
        int removidos = 0;
        Iterator<ItemAcervo> it = itens.iterator();
        while (it.hasNext()) {
            ItemAcervo item = it.next();
            if (item.getStatus() == StatusItem.EXTRAVIADO) {
                it.remove();
                removidos++;
            }
        }
        return removidos;
    }

    public void ordenarPorTitulo() {
        Collections.sort(itens);
    }

    public void ordenarPorAno() {
        Comparator<ItemAcervo> porAno =
                (a, b) -> Integer.compare(a.getAnoPublicacao(), b.getAnoPublicacao());
        Collections.sort(itens, porAno);
    }

    public Map<String, Integer> contarPorTipo() {
        Map<String, Integer> contagem = new HashMap<>();
        for (ItemAcervo item : itens) {
            String tipo = item.getTipo();
            contagem.put(tipo, contagem.getOrDefault(tipo, 0) + 1);
        }
        return contagem;
    }

    public List<ItemAcervo> listarDisponiveis() {
        List<ItemAcervo> disponiveis = new ArrayList<>();
        for (ItemAcervo item : itens) {
            if (item.estaDisponivel()) {
                disponiveis.add(item);
            }
        }
        return disponiveis;
    }

    public List<ItemAcervo> listarAtrasados(LocalDate data) {
        List<ItemAcervo> atrasados = new ArrayList<>();
        for (ItemAcervo item : itens) {
            if (item.estaAtrasado(data)) {
                atrasados.add(item);
            }
        }
        return atrasados;
    }

    public Map<StatusItem, Integer> contarPorStatus() {
        Map<StatusItem, Integer> contagem = new HashMap<>();
        for (StatusItem status : StatusItem.values()) {
            contagem.put(status, 0);
        }
        for (ItemAcervo item : itens) {
            StatusItem status = item.getStatus();
            contagem.put(status, contagem.getOrDefault(status, 0) + 1);
        }
        return contagem;
    }

    public List<ItemAcervo> getItens() {
        return new ArrayList<>(itens);
    }
}