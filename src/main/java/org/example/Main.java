package org.example;
import org.example.connection.Conexao;
import org.example.dao.ProductDAO;
import org.example.menu.BuyMenu;
import org.example.menu.SellMenu;
import org.example.model.Product;
import service.SellService;

import java.sql.Connection;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SellService sellService = new SellService();
        SellMenu smenu = new SellMenu(sellService);
        BuyMenu bmenu = new BuyMenu(sellService);
        Connection conn = Conexao.getConnection();

        if(conn !=null){
            System.out.println("conectado");
        }

        int opc;
        do {
            System.out.println("1-Vendedor");
            System.out.println("2-Comprador");
            opc = (Integer.parseInt(sc.nextLine()));

            switch (opc){
                case 0:return;
                case 1:smenu.sellmenu();
                case 2:bmenu.buymenu();
            }
        }while(opc!=0);
        sc.close();
    }
}
