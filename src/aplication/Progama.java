package aplication;

import entities.Funcionario;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Progama {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc =  new Scanner(System.in);
        List<Funcionario> list =  new ArrayList<>();

        System.out.print("Quantas pessoas serao registradas? ");
        int N = sc.nextInt();

        for (int i = 0; i < N; i++){
            System.out.println("Funcionario #" + (i + 1) + ": ");
            System.out.println("Id ");
            Integer id = sc.nextInt();
            System.out.println("Nome ");
            String nome = sc.next();
            System.out.println("Salario ");
            Double salario = sc.nextDouble();

            Funcionario f = new Funcionario(id, nome, salario);

            list.add(f);
        }
        System.out.println("Entre com o id do funcionario qual deseja ver o salario imposto: ");
        int id = sc.nextInt();
        Integer pos = possuiId(list, id);
        if  (pos == null){
            System.out.println("Funcionario nao encontrado! ");
        }
        else {
            System.out.println("Fale uma porcentagem para o aumento ");
            double porcentagem = sc.nextDouble();
            list.get(pos).aumentoSalario(porcentagem);
        }
        System.out.println();
        System.out.println("Lista de funcionarios: ");
        for (Funcionario f : list){
            System.out.println(f);
        }




         sc.close();
    }

    public static Integer possuiId(List<Funcionario> list, int id){
        for (int i = 0; i < list.size(); i++){
            if (list.get(i).getIdFuncionario() == id){
                return i;
            }
        }
        return null;


    }

}
