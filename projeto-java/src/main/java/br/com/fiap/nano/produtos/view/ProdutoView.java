package br.com.fiap.nano.produtos.view;

import br.com.fiap.nano.produtos.model.Categoria;
import br.com.fiap.nano.produtos.model.Produto;
import br.com.fiap.nano.produtos.repository.ProdutoCollectionRepository;
import javax.swing.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ProdutoView {

    public static Produto select() {
        return (Produto) JOptionPane.showInputDialog(
                null,
                "Selecione um produto",
                "Menu",
                JOptionPane.QUESTION_MESSAGE,
                null,
                ProdutoCollectionRepository.findAll().toArray(),
                1);
    }

    public static Produto form() {
        Categoria categoria = null;
        do { categoria = CategoriaView.select(null); } while (categoria == null);

        String nome = "";
        do {
            nome = JOptionPane.showInputDialog("Nome do Produto");
            if (nome == null) nome = "";
            if (nome.length() < 3)
                JOptionPane.showMessageDialog(null, "O nome precisa ter no minimo 3 caracteres");
        } while (nome.length() < 3);

        String descricao = "";
        do {
            descricao = JOptionPane.showInputDialog("Descricao do Produto");
            if (descricao == null) descricao = "";
            if (descricao.length() < 5)
                JOptionPane.showMessageDialog(null, "A descricao precisa ter no minimo 5 caracteres");
        } while (descricao.length() < 5);

        double p = 0;
        do {
            try { p = Double.parseDouble(JOptionPane.showInputDialog("Preco do Produto")); }
            catch (NumberFormatException e) { p = 0; }
            if (p <= 0) JOptionPane.showMessageDialog(null, "Valor invalido");
        } while (p <= 0);

        Produto ret = new Produto();
        ret.setNome(nome).setCategoria(categoria).setDescricao(descricao)
           .setPreco(BigDecimal.valueOf(p)).setDataCadastro(LocalDateTime.now());
        return ret;
    }

    public static void update(Produto produto) {
        Categoria categoria = null;
        do {
            categoria = CategoriaView.select(produto.getCategoria());
            produto.setCategoria(categoria);
        } while (categoria == null);

        String nome = "";
        do {
            nome = JOptionPane.showInputDialog("Nome do Produto", produto.getNome());
            if (nome == null) nome = "";
            if (nome.length() < 3)
                JOptionPane.showMessageDialog(null, "O nome precisa ter no minimo 3 caracteres");
            produto.setNome(nome);
        } while (nome.length() < 3);

        String descricao = "";
        do {
            descricao = JOptionPane.showInputDialog("Descricao do Produto", produto.getDescricao());
            if (descricao == null) descricao = "";
            if (descricao.length() < 5)
                JOptionPane.showMessageDialog(null, "A descricao precisa ter no minimo 5 caracteres");
            produto.setDescricao(descricao);
        } while (descricao.length() < 5);

        double p = 0;
        do {
            try { p = Double.parseDouble(JOptionPane.showInputDialog("Preco do Produto", produto.getPreco())); }
            catch (NumberFormatException e) { p = 0; }
            if (p <= 0) JOptionPane.showMessageDialog(null, "Valor invalido");
        } while (p <= 0);

        produto.setPreco(BigDecimal.valueOf(p));
        sucesso(produto);
        show(produto);
    }

    public static void sucesso() {
        JOptionPane.showMessageDialog(null, "Produto salvo com sucesso!");
    }

    public static void sucesso(Produto produto) {
        System.out.println(produto);
        JOptionPane.showMessageDialog(null,
                "Produto " + produto.getNome().toUpperCase() + " salvo com sucesso!");
    }

    public static void show(Produto p) {
        System.out.println(p);
        String s = String.format(
            "PRODUTO: " + p.getNome() + System.lineSeparator() +
            "DESCRICAO: " + p.getDescricao() + System.lineSeparator() +
            "CATEGORIA: " + p.getCategoria().toString() + System.lineSeparator() +
            "PRECO: %,.2f", p.getPreco());
        JOptionPane.showMessageDialog(null, s);
    }
}
