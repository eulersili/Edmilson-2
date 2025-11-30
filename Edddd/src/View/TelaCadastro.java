package View;

import Model.Estudante;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TelaCadastro extends JFrame {

    private JTextField txtNome, txtIdade, txtCurso, txtDisciplina, txtTurma, txtNotaFinal;
    private JTable tabela;
    private DefaultTableModel modelo;

    // Lista estática conforme exigido
    public static ArrayList<Estudante> listaEstudantes = new ArrayList<>();

    public TelaCadastro() {
        setTitle("Cadastro de Estudantes");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel painelCampos = new JPanel(new GridLayout(7, 2, 5, 5));

        painelCampos.add(new JLabel("Nome completo:"));
        txtNome = new JTextField();
        painelCampos.add(txtNome);

        painelCampos.add(new JLabel("Idade:"));
        txtIdade = new JTextField();
        painelCampos.add(txtIdade);

        painelCampos.add(new JLabel("Curso:"));
        txtCurso = new JTextField();
        painelCampos.add(txtCurso);

        painelCampos.add(new JLabel("Disciplina:"));
        txtDisciplina = new JTextField();
        painelCampos.add(txtDisciplina);

        painelCampos.add(new JLabel("Turma:"));
        txtTurma = new JTextField();
        painelCampos.add(txtTurma);

        painelCampos.add(new JLabel("Nota Final (0-20):"));
        txtNotaFinal = new JTextField();
        painelCampos.add(txtNotaFinal);

        JButton btnCadastrar = new JButton("Cadastrar");
        JButton btnLimpar = new JButton("Limpar Campos");

        painelCampos.add(btnCadastrar);
        painelCampos.add(btnLimpar);

        add(painelCampos, BorderLayout.NORTH);

        modelo = new DefaultTableModel(new Object[]{
            "Nome", "Idade", "Curso", "Disciplina", "Turma", "Nota", "Status"
        }, 0);

        tabela = new JTable(modelo);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        btnCadastrar.addActionListener(e -> cadastrarEstudante());
        btnLimpar.addActionListener(e -> limparCampos());
    }

    private void cadastrarEstudante() {
        if (txtNome.getText().isEmpty() || txtIdade.getText().isEmpty() ||
            txtCurso.getText().isEmpty() || txtDisciplina.getText().isEmpty() ||
            txtTurma.getText().isEmpty() || txtNotaFinal.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Preencha todos os campos!",
                    "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int idade;
        double nota;

        try {
            idade = Integer.parseInt(txtIdade.getText());
            if (idade <= 0) throw new NumberFormatException();

            nota = Double.parseDouble(txtNotaFinal.getText());
            if (nota < 0 || nota > 20) throw new NumberFormatException();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Valores inválidos! Verifique idade e nota.",
                    "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Estudante est = new Estudante(
                txtNome.getText(),
                idade,
                txtCurso.getText(),
                txtDisciplina.getText(),
                txtTurma.getText(),
                nota
        );

        listaEstudantes.add(est);

        atualizarTabela();
        limparCampos();

        JOptionPane.showMessageDialog(this, "Estudante cadastrado com sucesso!");
    }

    private void limparCampos() {
        txtNome.setText("");
        txtIdade.setText("");
        txtCurso.setText("");
        txtDisciplina.setText("");
        txtTurma.setText("");
        txtNotaFinal.setText("");
    }

    private void atualizarTabela() {
        modelo.setRowCount(0);

        for (Estudante e : listaEstudantes) {
            modelo.addRow(new Object[]{
                e.getNome(),
                e.getIdade(),
                e.getCurso(),
                e.getDisciplina(),
                e.getTurma(),
                e.getNotaFinal(),
                e.getStatus()
            });
        }
    }
}
