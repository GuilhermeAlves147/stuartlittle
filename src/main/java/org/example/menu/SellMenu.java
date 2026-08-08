package org.example.menu;
import org.example.dao.ProductDAO;
import org.example.model.Product;
import service.SellService;

import java.sql.SQLException;
import java.util.*;

public class SellMenu {
    private SellService sellService;
    private Scanner sc = new Scanner(System.in);

    public SellMenu(SellService sellService){
        this.sellService= sellService;
    }
    public void sellmenu(){
        int opc;
        do {
            System.out.println("1-Adicionar produto");
            System.out.println("2-Remover produto");
            System.out.println("3-Editar produto");
            System.out.println("4-Listar produto");
            System.out.println("0-Sair");
            opc = (Integer.parseInt(sc.nextLine()));

            switch (opc){
                case 0:return;
                case 1:registerMenu();break;
                case 2:removeMenu();break;
                case 3:editMenu();break;
                case 4:listMenu();break;
                default:
                    System.out.println("invalido, saindo...");
                    return;
            }
        }while(opc!=0);
    }
    public void removeMenu(){
        int target;
        Product product;
        System.out.println("Digite o id do produto que deseja deletar:");
        target= (Integer.parseInt(sc.nextLine()));
        product = sellService.find(target);
        if (product == null) {
            System.out.println("Produto não encontrado!");
            return;
        }
        sellService.delete(target);
    }
    public void editMenu(){
        int target,quantity;
        Product product;
        System.out.println("Digite o id do produto que deseja editar:");
        target= (Integer.parseInt(sc.nextLine()));
        product = sellService.find(target);

        if (product == null) {
            System.out.println("Produto não encontrado!");
            return;
        }

        System.out.println("Digite a quantidade do produto que deseja adicionar:");
        quantity = (Integer.parseInt(sc.nextLine()));
        sellService.update(target,quantity);

        System.out.println("editado com sucesso");

    }
    public void registerMenu(){
        int answer;
        do{
            Product product = new Product();
            System.out.println("Digite o nome do produto:");
            product.setName(sc.nextLine());

            System.out.println("Digite o valor do produto:");
            product.setValue(Double.parseDouble(sc.nextLine()));

            System.out.println("Digite a quantidade do produto:");
            product.setQuantity(Integer.parseInt(sc.nextLine()));


            sellService.register(product);


            System.out.println("Deseja continuar? 0=Não 1=Sim");
            answer=(Integer.parseInt(sc.nextLine()));
        }while(answer !=0);
    }
    public void listMenu(){
        ArrayList<Product> products = sellService.list();
        if(products.isEmpty()){
            System.out.println("Nenhum produto cadastrado");
            return;
        }
        for(Product product : products){
            System.out.println("Nome " +product.getName());
            System.out.println("Preço " +product.getValue());
            System.out.println("Quantidade " +product.getQuantity());
            System.out.println("Id "+product.getId());
            System.out.println("");
        }

    }

}
