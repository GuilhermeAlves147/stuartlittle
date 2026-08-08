package org.example.menu;
import org.example.model.Product;
import service.CartService;
import service.SellService;

import java.util.*;

public class BuyMenu {
    private SellService sellService;
    private Scanner sc = new Scanner(System.in);
    private CartService cartService = new CartService();

    public  BuyMenu(SellService sellService){
        this.sellService = sellService;
    }
    public void buymenu(){
        int opc;
        do {
            System.out.println("0-Sair");
            System.out.println("1-Adicionar ao carrinho");
            System.out.println("2-Excluir do carrinho");
            System.out.println("3-Ver carrinho");
            System.out.println("4-Gerar nota");
            opc = Integer.parseInt(sc.nextLine());

            switch (opc){
                case 0:return;
                case 1:cartRegisterMenu();break;
                case 2:cartRemoveMenu();break;
                case 3:cartListMenu();break;
                case 4:gerarNota();break;
                default:
                    System.out.println("invalido,saindo...");
                    return;

            }
        }while(opc!=0);
    }
    public void cartListMenu(){
        ArrayList<Product> cart = cartService.list();

        System.out.println("###-Produtos Carrinho-### ");
        for(Product product: cart) {
           System.out.println("Nome " + product.getName());
           System.out.println("Preço " + product.getValue());
           System.out.println("Quantidade " + product.getQuantity());
           System.out.println("Id " + product.getId());
           System.out.println("");
        }
        sc.nextLine();
    }
    public void cartRemoveMenu(){
        int target;
        Product cartproduct;
        Product sellproduct;
        System.out.println("Digite o id do produto que deseja deletar:");
        target= (Integer.parseInt(sc.nextLine()));
        cartproduct = cartService.find(target);
        sellproduct = sellService.find(target);
        if (cartproduct == null) {
            System.out.println("Produto não encontrado!");
            return;
        }
        sellproduct.setQuantity(sellproduct.getQuantity()+cartproduct.getQuantity());
        cartService.delete(cartproduct);
        System.out.println("produto deletado removido com sucesso");

    }
    public void cartRegisterMenu(){
        ArrayList<Product> cart = sellService.list();

        int anwser;
        do{
            System.out.println("###-Produtos disponiveis-### ");
            for(Product product: cart) {
                System.out.println("Nome " + product.getName());
                System.out.println("Preço " + product.getValue());
                System.out.println("Quantidade " + product.getQuantity());
                System.out.println("Id " + product.getId());
                System.out.println("");
            }

            System.out.println("Digite o id do item que deseja comprar?");
            anwser = Integer.parseInt(sc.nextLine());

            Product product = sellService.find(anwser);

            if (product == null) {
                System.out.println("Produto não encontrado");
                break;
            }

            if (product.getQuantity() <= 0) {
                System.out.println("Produto sem estoque");
                break;
            }
            product.setQuantity(product.getQuantity() - 1);
            Product cartProduct = cartService.find(product.getId());

            if(cartProduct == null){
                Product newProduct = new Product
                        (product.getName(), product.getValue(), 1, product.getId());

                cartService.register(newProduct);
                System.out.println("Produto adicionado com sucesso.");
            }else{
                cartProduct.setQuantity(cartProduct.getQuantity()+1);
                cartService.setTotalValue(cartService.getTotalValue()+cartProduct.getValue());
                System.out.println("Produto adicionado com sucesso.");
            }


            System.out.println("Deseja continuar? 1=Sim 0=Não");
            anwser = Integer.parseInt(sc.nextLine());
        }while(anwser!=0);
    }
    public void gerarNota(){
        ArrayList<Product> cart = cartService.list();
        System.out.println("Itens comprados:");
        System.out.println("Nome/Preço/Quantidade");
        for(Product product : cart){
            System.out.println("-" + product.getName()+"-"+product.getValue()+"-"+product.getQuantity());
        }
        System.out.println("Valor total: "+cartService.getTotalValue()+" Quantidade de itens: "+cartService.getItemQuantity());
    }
}
