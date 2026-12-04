package br.ufpb.dcx.lp.guilda;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class ProgramaGuilda extends JFrame {

    private SistemaGuilda guilda;
    private boolean modoEscuro = true;

    private JPanel painelRaiz;
    private JPanel painelCabecalho;
    private JPanel painelTickerBar;
    private JPanel painelEsquerdo;
    private JPanel painelDireito;
    private JPanel painelDetalhesMestre;
    private JPanel painelRodape;

    private JLabel lblTitulo;
    private JLabel lblSubtitulo;
    private JLabel lblStatus;

    private JLabel lblCardMediaValor;
    private JLabel lblCardMediaVar;
    private JLabel lblCardTopoValor;
    private JLabel lblCardTopoVar;
    private JLabel lblCardBaseValor;
    private JLabel lblCardBaseVar;
    private JLabel lblCardTotalValor;

    private JTextField txtId;
    private JTextField txtNome;
    private JTextField txtClasse;
    private JTextField txtNivel;
    private JTextField txtRecompensa;
    private JTextField txtForca;
    private JTextField txtAgilidade;
    private JTextField txtInteligencia;
    private JTextField txtVantagens;
    private JTextField txtDesvantagens;
    private JTextField txtFraquezas;
    private JTextField txtNotasMestre;
    private JTextField txtBusca;

    private JTextArea areaInspecaoMestre;

    private JButton btnTema;
    private JButton btnCadastrar;
    private JButton btnBuscarId;
    private JButton btnFiltrarClasse;
    private JButton btnListarTodos;
    private JButton btnComparar;
    private JButton btnRemover;

    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private JScrollPane scrollTabela;
    private JScrollPane scrollFormulario;

    public ProgramaGuilda() {
        this.guilda = new MinhaGuilda();
        inicializarJanela();
        construirComponentes();
        carregarDadosIniciaisExemplo();
        aplicarTema();
    }

    private void inicializarJanela() {
        setTitle("GUILD TERMINAL // Painel Tático do Mestre");
        setSize(1160, 720);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void carregarDadosIniciaisExemplo() {
        try {
            guilda.cadastrarAventureiro(new Aventureiro(
                    "AV-01", "Kaelen", "Espadachim", 12, 4200.0,
                    18, 16, 11, "Reflexos Rápidos, Mestre de Lâmina", "Impulsivo", "Magia Arcana", "Líder da vanguarda"
            ));
            guilda.cadastrarAventureiro(new Aventureiro(
                    "AV-02", "Lyra", "Arcanista", 14, 5800.0,
                    7, 13, 20, "Afinidade Elemental, Concentração", "Baixa Vigor", "Combate Corpo-a-Corpo", "Controle de área"
            ));
            guilda.cadastrarAventureiro(new Aventureiro(
                    "AV-03", "Doran", "Guardião", 10, 3100.0,
                    19, 9, 10, "Pele de Ferro, Postura Inabalável", "Lento, Armadura Pesada", "Ataques Psíquicos", "Tanque principal"
            ));
            atualizarTabela(guilda.listarTodosAventureiros(), "Terminal inicializado com 3 registros ativos.");
        } catch (AventureiroJaExisteException ignored) {
        }
    }

    private void construirComponentes() {
        painelRaiz = new JPanel(new BorderLayout(0, 0));
        setContentPane(painelRaiz);

        JPanel topoAgrupado = new JPanel(new BorderLayout());
        topoAgrupado.setOpaque(false);

        painelCabecalho = new JPanel(new BorderLayout());
        painelCabecalho.setBorder(new EmptyBorder(14, 22, 14, 22));

        JPanel blocoTitulo = new JPanel();
        blocoTitulo.setLayout(new BoxLayout(blocoTitulo, BoxLayout.Y_AXIS));
        blocoTitulo.setOpaque(false);

        lblTitulo = new JLabel("GUILD TERMINAL  |  PAINEL DO MESTRE");
        lblTitulo.setFont(new Font("Monospaced", Font.BOLD, 16));

        lblSubtitulo = new JLabel("Análise de Índice de Poder, Vantagens, Fraquezas e Spread Comparativo");
        lblSubtitulo.setFont(new Font("SansSerif", Font.PLAIN, 12));

        blocoTitulo.add(lblTitulo);
        blocoTitulo.add(Box.createVerticalStrut(2));
        blocoTitulo.add(lblSubtitulo);

        btnTema = new JButton("Modo Claro");
        btnTema.setFont(new Font("SansSerif", Font.PLAIN, 12));
        btnTema.setFocusPainted(false);
        btnTema.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnTema.setPreferredSize(new Dimension(115, 30));
        btnTema.addActionListener(e -> {
            modoEscuro = !modoEscuro;
            btnTema.setText(modoEscuro ? "Modo Claro" : "Modo Escuro");
            aplicarTema();
            tabela.repaint();
        });

        painelCabecalho.add(blocoTitulo, BorderLayout.WEST);
        painelCabecalho.add(btnTema, BorderLayout.EAST);
        topoAgrupado.add(painelCabecalho, BorderLayout.NORTH);

        painelTickerBar = new JPanel(new GridLayout(1, 4, 12, 0));
        painelTickerBar.setBorder(new EmptyBorder(12, 22, 4, 22));
        painelTickerBar.setOpaque(false);

        lblCardMediaValor = new JLabel("0.00 PTS");
        lblCardMediaVar = new JLabel("▲ BASELINE DA MESA");
        painelTickerBar.add(criarCardMetrica("ÍNDICE MÉDIO (IDX)", lblCardMediaValor, lblCardMediaVar));

        lblCardTopoValor = new JLabel("---");
        lblCardTopoVar = new JLabel("▲ 0.0%");
        painelTickerBar.add(criarCardMetrica("MAIOR ÍNDICE (TOP TIER)", lblCardTopoValor, lblCardTopoVar));

        lblCardBaseValor = new JLabel("---");
        lblCardBaseVar = new JLabel("▼ 0.0%");
        painelTickerBar.add(criarCardMetrica("MENOR ÍNDICE (RISCO)", lblCardBaseValor, lblCardBaseVar));

        lblCardTotalValor = new JLabel("0");
        JLabel lblCardTotalVar = new JLabel("ATIVOS EM MESA");
        painelTickerBar.add(criarCardMetrica("EFETIVO DA GUILDA", lblCardTotalValor, lblCardTotalVar));

        topoAgrupado.add(painelTickerBar, BorderLayout.SOUTH);
        painelRaiz.add(topoAgrupado, BorderLayout.NORTH);

        JPanel painelCentro = new JPanel(new BorderLayout(16, 0));
        painelCentro.setOpaque(false);
        painelCentro.setBorder(new EmptyBorder(12, 22, 12, 22));
        painelRaiz.add(painelCentro, BorderLayout.CENTER);

        painelEsquerdo = new JPanel();
        painelEsquerdo.setLayout(new BoxLayout(painelEsquerdo, BoxLayout.Y_AXIS));
        painelEsquerdo.setBorder(new EmptyBorder(14, 16, 14, 16));

        JLabel lblSecaoCadastro = new JLabel("FICHA DO PERSONAGEM");
        lblSecaoCadastro.setFont(new Font("Monospaced", Font.BOLD, 13));
        lblSecaoCadastro.setAlignmentX(Component.LEFT_ALIGNMENT);
        painelEsquerdo.add(lblSecaoCadastro);
        painelEsquerdo.add(Box.createVerticalStrut(10));

        JPanel gridIdentificacao = new JPanel(new GridLayout(1, 2, 8, 0));
        gridIdentificacao.setOpaque(false);
        gridIdentificacao.setAlignmentX(Component.LEFT_ALIGNMENT);
        gridIdentificacao.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        txtId = criarBlocoCampo(gridIdentificacao, "ID (ex: AV-04)");
        txtNivel = criarBlocoCampo(gridIdentificacao, "Nível");
        painelEsquerdo.add(gridIdentificacao);
        painelEsquerdo.add(Box.createVerticalStrut(8));

        txtNome = adicionarCampoFormulario(painelEsquerdo, "Nome do Personagem");

        JPanel gridClasseOuro = new JPanel(new GridLayout(1, 2, 8, 0));
        gridClasseOuro.setOpaque(false);
        gridClasseOuro.setAlignmentX(Component.LEFT_ALIGNMENT);
        gridClasseOuro.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        txtClasse = criarBlocoCampo(gridClasseOuro, "Classe");
        txtRecompensa = criarBlocoCampo(gridClasseOuro, "Recompensa");
        painelEsquerdo.add(gridClasseOuro);
        painelEsquerdo.add(Box.createVerticalStrut(8));

        JPanel gridAtributos = new JPanel(new GridLayout(1, 3, 6, 0));
        gridAtributos.setOpaque(false);
        gridAtributos.setAlignmentX(Component.LEFT_ALIGNMENT);
        gridAtributos.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        txtForca = criarBlocoCampo(gridAtributos, "FOR");
        txtAgilidade = criarBlocoCampo(gridAtributos, "AGI");
        txtInteligencia = criarBlocoCampo(gridAtributos, "INT");
        painelEsquerdo.add(gridAtributos);
        painelEsquerdo.add(Box.createVerticalStrut(8));

        txtVantagens = adicionarCampoFormulario(painelEsquerdo, "Vantagens (separe por vírgula)");
        txtDesvantagens = adicionarCampoFormulario(painelEsquerdo, "Desvantagens (separe por vírgula)");
        txtFraquezas = adicionarCampoFormulario(painelEsquerdo, "Fraquezas Críticas");
        txtNotasMestre = adicionarCampoFormulario(painelEsquerdo, "Notas Táticas do Mestre");

        painelEsquerdo.add(Box.createVerticalStrut(6));

        btnCadastrar = new JButton("+ Registrar na Mesa");
        btnCadastrar.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnCadastrar.setFocusPainted(false);
        btnCadastrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCadastrar.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnCadastrar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        btnCadastrar.addActionListener(e -> acaoCadastrar());
        painelEsquerdo.add(btnCadastrar);

        scrollFormulario = new JScrollPane(painelEsquerdo);
        scrollFormulario.setPreferredSize(new Dimension(330, 0));
        scrollFormulario.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollFormulario.getVerticalScrollBar().setUnitIncrement(12);
        painelCentro.add(scrollFormulario, BorderLayout.WEST);

        painelDireito = new JPanel(new BorderLayout(0, 10));
        painelDireito.setBorder(new EmptyBorder(14, 16, 14, 16));

        JPanel barraFerramentas = new JPanel(new BorderLayout(8, 0));
        barraFerramentas.setOpaque(false);

        JPanel esquerdaFerramentas = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        esquerdaFerramentas.setOpaque(false);

        txtBusca = new JTextField(14);
        txtBusca.setPreferredSize(new Dimension(160, 30));
        txtBusca.setFont(new Font("SansSerif", Font.PLAIN, 12));

        btnBuscarId = criarBotaoDiscreto("Buscar ID");
        btnFiltrarClasse = criarBotaoDiscreto("Classe");
        btnListarTodos = criarBotaoDiscreto("Todos");

        btnBuscarId.addActionListener(e -> acaoBuscarPorId());
        btnFiltrarClasse.addActionListener(e -> acaoFiltrarPorClasse());
        btnListarTodos.addActionListener(e -> atualizarTabela(guilda.listarTodosAventureiros(), "Exibindo todos os registros."));

        esquerdaFerramentas.add(txtBusca);
        esquerdaFerramentas.add(btnBuscarId);
        esquerdaFerramentas.add(btnFiltrarClasse);
        esquerdaFerramentas.add(btnListarTodos);

        JPanel direitaFerramentas = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        direitaFerramentas.setOpaque(false);

        btnComparar = criarBotaoDiscreto("⇄ Comparar (A vs B)");
        btnComparar.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnComparar.addActionListener(e -> acaoAbrirComparador());

        btnRemover = criarBotaoDiscreto("Remover");
        btnRemover.addActionListener(e -> acaoRemover());

        direitaFerramentas.add(btnComparar);
        direitaFerramentas.add(btnRemover);

        barraFerramentas.add(esquerdaFerramentas, BorderLayout.WEST);
        barraFerramentas.add(direitaFerramentas, BorderLayout.EAST);

        painelDireito.add(barraFerramentas, BorderLayout.NORTH);

        String[] colunas = {"ID", "Personagem", "Classe", "NVL", "FOR/AGI/INT", "Índice (PTS)", "Spread vs Média"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabela = new JTable(modeloTabela);
        tabela.setRowHeight(32);
        tabela.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tabela.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        tabela.setShowVerticalLines(false);
        tabela.setIntercellSpacing(new Dimension(0, 1));
        tabela.getTableHeader().setReorderingAllowed(false);
        tabela.getTableHeader().setFont(new Font("Monospaced", Font.BOLD, 11));

        tabela.getColumnModel().getColumn(0).setPreferredWidth(65);
        tabela.getColumnModel().getColumn(1).setPreferredWidth(135);
        tabela.getColumnModel().getColumn(2).setPreferredWidth(105);
        tabela.getColumnModel().getColumn(3).setPreferredWidth(45);
        tabela.getColumnModel().getColumn(4).setPreferredWidth(95);
        tabela.getColumnModel().getColumn(5).setPreferredWidth(95);
        tabela.getColumnModel().getColumn(6).setPreferredWidth(130);

        tabela.getColumnModel().getColumn(6).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                String texto = value != null ? value.toString() : "";
                setFont(new Font("Monospaced", Font.BOLD, 12));
                if (texto.startsWith("▲")) {
                    setForeground(new Color(46, 204, 113));
                } else if (texto.startsWith("▼")) {
                    setForeground(new Color(235, 87, 87));
                } else {
                    setForeground(modoEscuro ? new Color(180, 185, 195) : new Color(90, 95, 105));
                }
                return c;
            }
        });

        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                atualizarPainelInspecao();
            }
        });

        scrollTabela = new JScrollPane(tabela);
        painelDireito.add(scrollTabela, BorderLayout.CENTER);

        painelDetalhesMestre = new JPanel(new BorderLayout(0, 6));
        painelDetalhesMestre.setPreferredSize(new Dimension(0, 125));
        painelDetalhesMestre.setBorder(new EmptyBorder(10, 12, 10, 12));

        JLabel lblInspecaoTitulo = new JLabel("RAIO-X TÁTICO DO MESTRE (Selecione 1 linha para inspecionar ou 2 com Ctrl para comparar)");
        lblInspecaoTitulo.setFont(new Font("Monospaced", Font.BOLD, 11));

        areaInspecaoMestre = new JTextArea("Nenhum personagem selecionado na tabela.");
        areaInspecaoMestre.setEditable(false);
        areaInspecaoMestre.setLineWrap(true);
        areaInspecaoMestre.setWrapStyleWord(true);
        areaInspecaoMestre.setFont(new Font("SansSerif", Font.PLAIN, 12));
        areaInspecaoMestre.setOpaque(false);

        painelDetalhesMestre.add(lblInspecaoTitulo, BorderLayout.NORTH);
        painelDetalhesMestre.add(areaInspecaoMestre, BorderLayout.CENTER);

        painelDireito.add(painelDetalhesMestre, BorderLayout.SOUTH);
        painelCentro.add(painelDireito, BorderLayout.CENTER);

        painelRodape = new JPanel(new BorderLayout());
        painelRodape.setBorder(new EmptyBorder(8, 22, 10, 22));

        lblStatus = new JLabel("Pronto.");
        lblStatus.setFont(new Font("Monospaced", Font.PLAIN, 11));
        painelRodape.add(lblStatus, BorderLayout.WEST);

        painelRaiz.add(painelRodape, BorderLayout.SOUTH);
    }

    private JPanel criarCardMetrica(String titulo, JLabel lblValor, JLabel lblVariacao) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(10, 14, 10, 14));

        JLabel lblTit = new JLabel(titulo);
        lblTit.setFont(new Font("Monospaced", Font.PLAIN, 10));

        lblValor.setFont(new Font("Monospaced", Font.BOLD, 16));
        lblVariacao.setFont(new Font("Monospaced", Font.BOLD, 11));

        card.add(lblTit);
        card.add(Box.createVerticalStrut(4));
        card.add(lblValor);
        card.add(Box.createVerticalStrut(2));
        card.add(lblVariacao);

        return card;
    }

    private JTextField criarBlocoCampo(JPanel containerPai, String rotulo) {
        JPanel bloco = new JPanel();
        bloco.setLayout(new BoxLayout(bloco, BoxLayout.Y_AXIS));
        bloco.setOpaque(false);

        JLabel lbl = new JLabel(rotulo);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField campo = new JTextField();
        campo.setFont(new Font("SansSerif", Font.PLAIN, 12));
        campo.setAlignmentX(Component.LEFT_ALIGNMENT);
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        bloco.add(lbl);
        bloco.add(Box.createVerticalStrut(3));
        bloco.add(campo);
        containerPai.add(bloco);
        return campo;
    }

    private JTextField adicionarCampoFormulario(JPanel container, String rotulo) {
        JLabel label = new JLabel(rotulo);
        label.setFont(new Font("SansSerif", Font.PLAIN, 11));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField campo = new JTextField();
        campo.setFont(new Font("SansSerif", Font.PLAIN, 12));
        campo.setAlignmentX(Component.LEFT_ALIGNMENT);
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        container.add(label);
        container.add(Box.createVerticalStrut(3));
        container.add(campo);
        container.add(Box.createVerticalStrut(8));

        return campo;
    }

    private JButton criarBotaoDiscreto(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 12));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(btn.getPreferredSize().width + 14, 30));
        return btn;
    }

    private void acaoCadastrar() {
        String id = txtId.getText().trim();
        String nome = txtNome.getText().trim();
        String classe = txtClasse.getText().trim();

        if (id.isEmpty() || nome.isEmpty() || classe.isEmpty()) {
            definirStatus("ID, Nome e Classe são obrigatórios.", true);
            return;
        }

        try {
            int nivel = txtNivel.getText().trim().isEmpty() ? 1 : Integer.parseInt(txtNivel.getText().trim());
            double recompensa = txtRecompensa.getText().trim().isEmpty() ? 0.0 : Double.parseDouble(txtRecompensa.getText().trim().replace(",", "."));
            int forca = txtForca.getText().trim().isEmpty() ? 10 : Integer.parseInt(txtForca.getText().trim());
            int agilidade = txtAgilidade.getText().trim().isEmpty() ? 10 : Integer.parseInt(txtAgilidade.getText().trim());
            int inteligencia = txtInteligencia.getText().trim().isEmpty() ? 10 : Integer.parseInt(txtInteligencia.getText().trim());

            String vantagens = txtVantagens.getText().trim().isEmpty() ? "Nenhuma" : txtVantagens.getText().trim();
            String desvantagens = txtDesvantagens.getText().trim().isEmpty() ? "Nenhuma" : txtDesvantagens.getText().trim();
            String fraquezas = txtFraquezas.getText().trim().isEmpty() ? "Nenhuma" : txtFraquezas.getText().trim();
            String notas = txtNotasMestre.getText().trim();

            Aventureiro novo = new Aventureiro(id, nome, classe, nivel, recompensa,
                    forca, agilidade, inteligencia, vantagens, desvantagens, fraquezas, notas);

            guilda.cadastrarAventureiro(novo);
            limparCamposCadastro();
            atualizarTabela(guilda.listarTodosAventureiros(), "Ativo " + id + " (" + nome + ") registrado na mesa.");
        } catch (AventureiroJaExisteException e) {
            definirStatus(e.getMessage(), true);
        } catch (NumberFormatException e) {
            definirStatus("Nível, Recompensa, FOR, AGI e INT devem ser numéricos.", true);
        }
    }

    private void acaoBuscarPorId() {
        String termo = txtBusca.getText().trim();
        if (termo.isEmpty()) {
            definirStatus("Informe um ID para pesquisa.", true);
            return;
        }

        try {
            Aventureiro encontrado = guilda.buscarAventureiroPorId(termo);
            List<Aventureiro> unica = List.of(encontrado);
            atualizarTabela(unica, "Ativo localizado: " + encontrado.getNome());
            tabela.setRowSelectionInterval(0, 0);
        } catch (AventureiroInexistenteException e) {
            definirStatus(e.getMessage(), true);
        }
    }

    private void acaoFiltrarPorClasse() {
        String termo = txtBusca.getText().trim();
        if (termo.isEmpty()) {
            definirStatus("Informe uma classe para filtrar.", true);
            return;
        }
        List<Aventureiro> filtrados = guilda.pesquisarPorClasse(termo);
        atualizarTabela(filtrados, filtrados.size() + " registro(s) na classe " + termo + ".");
    }

    private void acaoRemover() {
        int linha = tabela.getSelectedRow();
        String idAlvo = linha >= 0 ? modeloTabela.getValueAt(linha, 0).toString() : txtBusca.getText().trim();

        if (idAlvo.isEmpty()) {
            definirStatus("Selecione uma linha ou digite um ID para remover.", true);
            return;
        }

        try {
            guilda.removerAventureiro(idAlvo);
            atualizarTabela(guilda.listarTodosAventureiros(), "Registro " + idAlvo + " removido da mesa.");
        } catch (AventureiroInexistenteException e) {
            definirStatus(e.getMessage(), true);
        }
    }

    private void atualizarPainelInspecao() {
        int[] linhas = tabela.getSelectedRows();
        if (linhas.length == 0) {
            areaInspecaoMestre.setText("Nenhum personagem selecionado na tabela.");
            return;
        }

        try {
            String id = modeloTabela.getValueAt(linhas[0], 0).toString();
            Aventureiro a = guilda.buscarAventureiroPorId(id);
            String resumo = String.format(
                    "[%s] %s (%s - Nível %d)  |  Recompensa: %.2f  |  Índice de Poder: %.2f PTS\n" +
                    "▲ VANTAGENS: %s\n" +
                    "▼ DESVANTAGENS: %s   ||   ⚠ FRAQUEZAS: %s\n" +
                    "NOTAS DO MESTRE: %s",
                    a.getId(), a.getNome(), a.getClasseCombate(), a.getNivel(), a.getRecompensaAcumulada(), a.calcularIndicePoder(),
                    a.getVantagens(), a.getDesvantagens(), a.getFraquezas(),
                    a.getNotasMestre().isEmpty() ? "Sem anotações adicionais." : a.getNotasMestre()
            );
            areaInspecaoMestre.setText(resumo);
        } catch (AventureiroInexistenteException ignored) {
        }
    }

    private void acaoAbrirComparador() {
        List<Aventureiro> todos = guilda.listarTodosAventureiros();
        if (todos.size() < 2) {
            definirStatus("Cadastre ao menos 2 personagens para realizar uma comparação.", true);
            return;
        }

        Aventureiro a1 = null;
        Aventureiro a2 = null;

        int[] selecionados = tabela.getSelectedRows();
        try {
            if (selecionados.length >= 2) {
                a1 = guilda.buscarAventureiroPorId(modeloTabela.getValueAt(selecionados[0], 0).toString());
                a2 = guilda.buscarAventureiroPorId(modeloTabela.getValueAt(selecionados[1], 0).toString());
            } else {
                String[] opcoes = new String[todos.size()];
                for (int i = 0; i < todos.size(); i++) {
                    opcoes[i] = todos.get(i).getId() + " - " + todos.get(i).getNome();
                }
                JComboBox<String> combo1 = new JComboBox<>(opcoes);
                JComboBox<String> combo2 = new JComboBox<>(opcoes);
                combo2.setSelectedIndex(1);

                JPanel seletor = new JPanel(new GridLayout(2, 2, 8, 8));
                seletor.add(new JLabel("Ativo A (Base):"));
                seletor.add(combo1);
                seletor.add(new JLabel("Ativo B (Alvo):"));
                seletor.add(combo2);

                int res = JOptionPane.showConfirmDialog(this, seletor, "Selecionar Combatentes para Análise",
                        JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
                if (res != JOptionPane.OK_OPTION) {
                    return;
                }
                String id1 = combo1.getSelectedItem().toString().split(" - ")[0];
                String id2 = combo2.getSelectedItem().toString().split(" - ")[0];
                a1 = guilda.buscarAventureiroPorId(id1);
                a2 = guilda.buscarAventureiroPorId(id2);
            }
            exibirJanelaComparativaTrade(a1, a2);
        } catch (AventureiroInexistenteException e) {
            definirStatus(e.getMessage(), true);
        }
    }

    private void exibirJanelaComparativaTrade(Aventureiro a1, Aventureiro a2) {
        JDialog dialog = new JDialog(this, "ANÁLISE COMPARATIVA // " + a1.getId() + " vs " + a2.getId(), true);
        dialog.setSize(760, 520);
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(this);

        Color bg = modoEscuro ? new Color(18, 20, 24) : new Color(245, 246, 248);
        Color cardBg = modoEscuro ? new Color(26, 29, 35) : new Color(255, 255, 255);
        Color borda = modoEscuro ? new Color(46, 50, 60) : new Color(220, 224, 230);
        Color txtPri = modoEscuro ? new Color(235, 238, 242) : new Color(25, 28, 32);
        Color txtSec = modoEscuro ? new Color(145, 152, 165) : new Color(100, 105, 115);
        Color verdeTrade = new Color(46, 204, 113);
        Color vermelhoTrade = new Color(235, 87, 87);

        JPanel root = new JPanel(new BorderLayout(0, 12));
        root.setBackground(bg);
        root.setBorder(new EmptyBorder(18, 20, 18, 20));
        dialog.setContentPane(root);

        double p1 = a1.calcularIndicePoder();
        double p2 = a2.calcularIndicePoder();
        double diff = p1 - p2;
        double perc = p2 != 0 ? (diff / p2) * 100.0 : 0.0;
        boolean a1Vence = diff >= 0;

        JPanel topo = new JPanel(new BorderLayout());
        topo.setBackground(cardBg);
        topo.setBorder(BorderFactory.createCompoundBorder(new LineBorder(borda, 1), new EmptyBorder(12, 16, 12, 16)));

        JLabel lblPar = new JLabel(a1.getNome().toUpperCase() + " (" + a1.getId() + ")  /  " + a2.getNome().toUpperCase() + " (" + a2.getId() + ")");
        lblPar.setFont(new Font("Monospaced", Font.BOLD, 15));
        lblPar.setForeground(txtPri);

        String setaSpread = a1Vence ? String.format("▲ +%.2f PTS (+%.1f%%)", diff, perc) : String.format("▼ %.2f PTS (%.1f%%)", diff, perc);
        JLabel lblSpread = new JLabel("SPREAD: " + setaSpread);
        lblSpread.setFont(new Font("Monospaced", Font.BOLD, 14));
        lblSpread.setForeground(a1Vence ? verdeTrade : vermelhoTrade);

        topo.add(lblPar, BorderLayout.WEST);
        topo.add(lblSpread, BorderLayout.EAST);
        root.add(topo, BorderLayout.NORTH);

        JPanel centroGrid = new JPanel(new GridLayout(1, 2, 14, 0));
        centroGrid.setOpaque(false);

        centroGrid.add(criarColunaCombatente(a1, a2, cardBg, borda, txtPri, txtSec, verdeTrade, vermelhoTrade));
        centroGrid.add(criarColunaCombatente(a2, a1, cardBg, borda, txtPri, txtSec, verdeTrade, vermelhoTrade));

        root.add(centroGrid, BorderLayout.CENTER);

        JPanel rodape = new JPanel(new BorderLayout());
        rodape.setBackground(cardBg);
        rodape.setBorder(BorderFactory.createCompoundBorder(new LineBorder(borda, 1), new EmptyBorder(10, 14, 10, 14)));

        String favorito = a1Vence ? a1.getNome() : a2.getNome();
        String alvoFraqueza = a1Vence ? a2.getFraquezas() : a1.getFraquezas();
        JLabel lblParecer = new JLabel("PARECER TÁTICO: Vantagem estatística para " + favorito + ". Ponto de exploração: " + alvoFraqueza + ".");
        lblParecer.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblParecer.setForeground(txtPri);

        rodape.add(lblParecer, BorderLayout.CENTER);
        root.add(rodape, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }

    private JPanel criarColunaCombatente(Aventureiro alvo, Aventureiro oponente,
                                         Color cardBg, Color borda, Color txtPri, Color txtSec,
                                         Color verde, Color vermelho) {
        JPanel col = new JPanel();
        col.setLayout(new BoxLayout(col, BoxLayout.Y_AXIS));
        col.setBackground(cardBg);
        col.setBorder(BorderFactory.createCompoundBorder(new LineBorder(borda, 1), new EmptyBorder(14, 14, 14, 14)));

        JLabel nome = new JLabel(alvo.getNome() + "  [" + alvo.getClasseCombate() + " - Nvl " + alvo.getNivel() + "]");
        nome.setFont(new Font("SansSerif", Font.BOLD, 14));
        nome.setForeground(txtPri);
        nome.setAlignmentX(Component.LEFT_ALIGNMENT);

        double idxAlvo = alvo.calcularIndicePoder();
        double idxOp = oponente.calcularIndicePoder();
        boolean maior = idxAlvo >= idxOp;

        JLabel ticker = new JLabel(String.format("ÍNDICE: %.2f PTS  %s", idxAlvo, maior ? "▲ LÍDER" : "▼ DESVANTAGEM"));
        ticker.setFont(new Font("Monospaced", Font.BOLD, 12));
        ticker.setForeground(maior ? verde : vermelho);
        ticker.setAlignmentX(Component.LEFT_ALIGNMENT);

        col.add(nome);
        col.add(Box.createVerticalStrut(4));
        col.add(ticker);
        col.add(Box.createVerticalStrut(12));

        col.add(criarLinhaStat("FORÇA", alvo.getForca(), oponente.getForca(), txtPri, verde, vermelho));
        col.add(Box.createVerticalStrut(6));
        col.add(criarLinhaStat("AGILIDADE", alvo.getAgilidade(), oponente.getAgilidade(), txtPri, verde, vermelho));
        col.add(Box.createVerticalStrut(6));
        col.add(criarLinhaStat("INTELIGÊNCIA", alvo.getInteligencia(), oponente.getInteligencia(), txtPri, verde, vermelho));
        col.add(Box.createVerticalStrut(12));

        JTextArea detalhes = new JTextArea(
                "▲ VANTAGENS:\n" + alvo.getVantagens() + "\n\n" +
                "▼ DESVANTAGENS:\n" + alvo.getDesvantagens() + "\n\n" +
                "⚠ FRAQUEZAS:\n" + alvo.getFraquezas()
        );
        detalhes.setEditable(false);
        detalhes.setLineWrap(true);
        detalhes.setWrapStyleWord(true);
        detalhes.setFont(new Font("SansSerif", Font.PLAIN, 12));
        detalhes.setForeground(txtSec);
        detalhes.setOpaque(false);
        detalhes.setAlignmentX(Component.LEFT_ALIGNMENT);

        col.add(detalhes);
        return col;
    }

    private JPanel criarLinhaStat(String nomeStat, int valorAlvo, int valorOponente, Color txtPri, Color verde, Color vermelho) {
        JPanel linha = new JPanel(new BorderLayout());
        linha.setOpaque(false);
        linha.setMaximumSize(new Dimension(Integer.MAX_VALUE, 22));
        linha.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblNome = new JLabel(nomeStat);
        lblNome.setFont(new Font("Monospaced", Font.PLAIN, 11));
        lblNome.setForeground(txtPri);

        int diff = valorAlvo - valorOponente;
        String indicador;
        Color cor;
        if (diff > 0) {
            indicador = valorAlvo + "  (▲ +" + diff + ")";
            cor = verde;
        } else if (diff < 0) {
            indicador = valorAlvo + "  (▼ " + diff + ")";
            cor = vermelho;
        } else {
            indicador = valorAlvo + "  (= 0)";
            cor = txtPri;
        }

        JLabel lblVal = new JLabel(indicador);
        lblVal.setFont(new Font("Monospaced", Font.BOLD, 11));
        lblVal.setForeground(cor);

        linha.add(lblNome, BorderLayout.WEST);
        linha.add(lblVal, BorderLayout.EAST);
        return linha;
    }

    private void atualizarTabela(List<Aventureiro> lista, String mensagemStatus) {
        modeloTabela.setRowCount(0);
        double media = guilda.calcularMediaPoderGuilda();

        for (Aventureiro a : lista) {
            double poder = a.calcularIndicePoder();
            double variacao = media > 0 ? ((poder - media) / media) * 100.0 : 0.0;
            String textoSpread;
            if (variacao > 0.05) {
                textoSpread = String.format("▲ +%.1f%%", variacao);
            } else if (variacao < -0.05) {
                textoSpread = String.format("▼ %.1f%%", variacao);
            } else {
                textoSpread = "— 0.0%";
            }

            modeloTabela.addRow(new Object[]{
                    a.getId(),
                    a.getNome(),
                    a.getClasseCombate(),
                    a.getNivel(),
                    a.getForca() + " / " + a.getAgilidade() + " / " + a.getInteligencia(),
                    String.format("%.2f", poder),
                    textoSpread
            });
        }

        atualizarCardsMercado(media);
        definirStatus(mensagemStatus, false);
    }

    private void atualizarCardsMercado(double media) {
        List<Aventureiro> todos = guilda.listarTodosAventureiros();
        lblCardTotalValor.setText(String.valueOf(todos.size()));
        lblCardMediaValor.setText(String.format("%.2f PTS", media));

        Aventureiro topo = guilda.obterMaisForte();
        Aventureiro base = guilda.obterMaisFraco();

        if (topo != null && media > 0) {
            double varTopo = ((topo.calcularIndicePoder() - media) / media) * 100.0;
            lblCardTopoValor.setText(topo.getNome() + " (" + String.format("%.1f", topo.calcularIndicePoder()) + ")");
            lblCardTopoVar.setText(String.format("▲ +%.1f%% ACIMA DA MÉDIA", varTopo));
        } else {
            lblCardTopoValor.setText("---");
            lblCardTopoVar.setText("▲ 0.0%");
        }

        if (base != null && media > 0) {
            double varBase = ((base.calcularIndicePoder() - media) / media) * 100.0;
            lblCardBaseValor.setText(base.getNome() + " (" + String.format("%.1f", base.calcularIndicePoder()) + ")");
            lblCardBaseVar.setText(String.format("▼ %.1f%% ABAIXO DA MÉDIA", varBase));
        } else {
            lblCardBaseValor.setText("---");
            lblCardBaseVar.setText("▼ 0.0%");
        }
    }

    private void limparCamposCadastro() {
        txtId.setText("");
        txtNome.setText("");
        txtClasse.setText("");
        txtNivel.setText("");
        txtRecompensa.setText("");
        txtForca.setText("");
        txtAgilidade.setText("");
        txtInteligencia.setText("");
        txtVantagens.setText("");
        txtDesvantagens.setText("");
        txtFraquezas.setText("");
        txtNotasMestre.setText("");
        txtId.requestFocus();
    }

    private void definirStatus(String texto, boolean erro) {
        lblStatus.setText("> " + texto);
        if (erro) {
            lblStatus.setForeground(new Color(235, 87, 87));
        } else {
            lblStatus.setForeground(modoEscuro ? new Color(145, 152, 165) : new Color(90, 95, 105));
        }
    }

    private void aplicarTema() {
        Color fundoPrincipal = modoEscuro ? new Color(17, 19, 23) : new Color(244, 246, 249);
        Color fundoSuperficie = modoEscuro ? new Color(25, 28, 34) : new Color(255, 255, 255);
        Color fundoCampo = modoEscuro ? new Color(33, 37, 45) : new Color(249, 250, 252);
        Color bordaSutil = modoEscuro ? new Color(46, 50, 60) : new Color(222, 226, 232);
        Color textoPrimario = modoEscuro ? new Color(235, 238, 242) : new Color(24, 27, 32);
        Color textoSecundario = modoEscuro ? new Color(145, 152, 165) : new Color(100, 106, 118);
        Color destaque = modoEscuro ? new Color(46, 125, 92) : new Color(34, 110, 78);
        Color textoDestaque = new Color(245, 248, 246);
        Color linhaGrade = modoEscuro ? new Color(36, 40, 48) : new Color(235, 238, 242);
        Color selecaoTabela = modoEscuro ? new Color(45, 52, 64) : new Color(226, 232, 240);

        Color verdeTrade = new Color(46, 204, 113);
        Color vermelhoTrade = new Color(235, 87, 87);

        painelRaiz.setBackground(fundoPrincipal);
        painelCabecalho.setBackground(fundoSuperficie);
        painelCabecalho.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, bordaSutil),
                new EmptyBorder(14, 22, 14, 22)
        ));

        for (Component c : painelTickerBar.getComponents()) {
            if (c instanceof JPanel card) {
                card.setBackground(fundoSuperficie);
                card.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(bordaSutil, 1),
                        new EmptyBorder(10, 14, 10, 14)
                ));
                for (Component sub : card.getComponents()) {
                    if (sub instanceof JLabel lbl) {
                        lbl.setForeground(textoSecundario);
                    }
                }
            }
        }

        lblCardMediaValor.setForeground(textoPrimario);
        lblCardMediaVar.setForeground(textoSecundario);
        lblCardTopoValor.setForeground(textoPrimario);
        lblCardTopoVar.setForeground(verdeTrade);
        lblCardBaseValor.setForeground(textoPrimario);
        lblCardBaseVar.setForeground(vermelhoTrade);
        lblCardTotalValor.setForeground(textoPrimario);

        painelEsquerdo.setBackground(fundoSuperficie);
        scrollFormulario.getViewport().setBackground(fundoSuperficie);
        scrollFormulario.setBorder(new LineBorder(bordaSutil, 1));

        painelDireito.setBackground(fundoSuperficie);
        painelDireito.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(bordaSutil, 1),
                new EmptyBorder(14, 16, 14, 16)
        ));

        painelDetalhesMestre.setBackground(fundoCampo);
        painelDetalhesMestre.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(bordaSutil, 1),
                new EmptyBorder(10, 12, 10, 12)
        ));
        areaInspecaoMestre.setForeground(textoPrimario);
        for (Component c : painelDetalhesMestre.getComponents()) {
            if (c instanceof JLabel lbl) {
                lbl.setForeground(textoSecundario);
            }
        }

        painelRodape.setBackground(fundoPrincipal);
        painelRodape.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, bordaSutil),
                new EmptyBorder(8, 22, 10, 22)
        ));

        lblTitulo.setForeground(textoPrimario);
        lblSubtitulo.setForeground(textoSecundario);
        lblStatus.setForeground(textoSecundario);

        atualizarLabelsRecursivo(painelEsquerdo, textoPrimario, textoSecundario);

        JTextField[] campos = {
                txtId, txtNome, txtClasse, txtNivel, txtRecompensa,
                txtForca, txtAgilidade, txtInteligencia,
                txtVantagens, txtDesvantagens, txtFraquezas, txtNotasMestre, txtBusca
        };
        for (JTextField campo : campos) {
            campo.setBackground(fundoCampo);
            campo.setForeground(textoPrimario);
            campo.setCaretColor(textoPrimario);
            campo.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(bordaSutil, 1),
                    new EmptyBorder(4, 8, 4, 8)
            ));
        }

        JButton[] botoesDiscretos = {btnTema, btnBuscarId, btnFiltrarClasse, btnListarTodos, btnComparar, btnRemover};
        for (JButton btn : botoesDiscretos) {
            btn.setBackground(fundoCampo);
            btn.setForeground(textoPrimario);
            btn.setBorder(new LineBorder(bordaSutil, 1));
        }

        btnCadastrar.setBackground(destaque);
        btnCadastrar.setForeground(textoDestaque);
        btnCadastrar.setBorder(new LineBorder(destaque, 1));

        tabela.setBackground(fundoSuperficie);
        tabela.setForeground(textoPrimario);
        tabela.setGridColor(linhaGrade);
        tabela.setSelectionBackground(selecaoTabela);
        tabela.setSelectionForeground(textoPrimario);

        JTableHeader cabecalhoTabela = tabela.getTableHeader();
        cabecalhoTabela.setBackground(fundoCampo);
        cabecalhoTabela.setForeground(textoSecundario);
        cabecalhoTabela.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, bordaSutil));

        scrollTabela.getViewport().setBackground(fundoSuperficie);
        scrollTabela.setBorder(new LineBorder(bordaSutil, 1));

        repaint();
    }

    private void atualizarLabelsRecursivo(Container container, Color primario, Color secundario) {
        for (Component comp : container.getComponents()) {
            if (comp instanceof JLabel lbl) {
                if (lbl.getFont().isBold()) {
                    lbl.setForeground(primario);
                } else {
                    lbl.setForeground(secundario);
                }
            } else if (comp instanceof Container sub) {
                atualizarLabelsRecursivo(sub, primario, secundario);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ProgramaGuilda app = new ProgramaGuilda();
            app.setVisible(true);
        });
    }
}