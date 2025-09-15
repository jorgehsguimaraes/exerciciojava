/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.aula5alunogetset;

import javax.swing.JOptionPane;

/**
 *
 * @author 51133232025.3
 */
public class Aula5AlunoGetSet {
    private String nomeAluno, cpfAluno, situacao;
    private Double mediaAluno, prova01, prova02;
    
    public String getNomeAluno(){
        return nomeAluno;
    }
    public String getcpfAluno(){
        return cpfAluno;
    }
    public String getsituacao(){
        return situacao;
    }
    public Double getmediaAluno(){
        return mediaAluno;
    }
    public Double getprova01(){
        return prova01;
    }
    public Double getprova02(){
        return prova02;
    }
    
    public String setNomeAluno(String nomeAluno){
        this.nomeAluno = nomeAluno;
        return null;
    }
    public String setcpfAluno(String cpfAluno){
        this.cpfAluno = cpfAluno;
        return null;
    }
    public String setsituacao(String situacao){
        this.situacao = situacao;
        return null;
    }
    public Double setmediaAluno(Double mediaAluno){
        this.mediaAluno = mediaAluno ;
        return null;
    }
    public Double setprova01(Double prova01){
        this.prova01 = prova01 ;
        return null;
    }
    public Double setprova02(Double prova02){
        this.prova02 = prova02 ;
        return null;
    }

    public static void main(String[] args) {
        Aula5AlunoGetSet aluno = new Aula5AlunoGetSet();
        String nomeAluno = JOptionPane.showInputDialog("Digite seu nome:");
        aluno.setNomeAluno(nomeAluno);
        String cpfAluno = JOptionPane.showInputDialog("Digite seu cpf:");
        aluno.setcpfAluno(cpfAluno);
        Double prova01 = Double.parseDouble(JOptionPane.showInputDialog("Digite a nota da prova01:"));
        aluno.setprova01(prova01);
        Double prova02 = Double.parseDouble(JOptionPane.showInputDialog("Digite a nota da prova02:"));
        aluno.setprova02(prova02);
       
       aluno.setmediaAluno((aluno.getprova01()+aluno.getprova02())/2);
       
         if(aluno.getmediaAluno()>=7){
            aluno.setsituacao("APROVADO");
        }else{
            aluno.setsituacao("REPROVADO");
        }
       
        JOptionPane.showMessageDialog(null,"Nome: "+aluno.getNomeAluno()
                +"\nCPF: "+aluno.getcpfAluno()
                +"\n1ª Avaliação: "+aluno.getprova01()
                +"\n2ª Avaliação: "+aluno.getprova02()
                +"\nSituação: "+aluno.getsituacao());
        
        
       
        
        
    
      
    }
    
}
