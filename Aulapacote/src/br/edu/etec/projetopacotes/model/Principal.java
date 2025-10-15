/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.etec.projetopacotes.model;

/**
 *
 * @author Admin
 */
 class Principal {
       public static void main(String[] args) {
           Aluno a1 = new Aluno("Kauan","268646398", "87872663","6986937","3A");
System.out.println("Dados do Aluno");
a1.exibirDados();

  System.out.println();

  Funcionario f1 = new Funcionario("Arthur","726i49478", "7838653","895488","Faxineiro");
  System.out.println("Dados do Funcionario");
  f1.exibirDados();

  System.out.println();

  Professor p1 = new Professor("lailsin","65482647","897495747","9876459684","Professor","História");
  System.out.println("Dados do professor");
  p1.exibirDados();
 
       }
    
}
