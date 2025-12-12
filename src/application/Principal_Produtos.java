package application;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Produtos;

public class Principal_Produtos {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Entre com o caminho do arquivo:");
		String path = sc.nextLine();
		
		
		List<Produtos> lista= new ArrayList <>();
		
		
		File pasta = new File(path);
		String  pastaOrigem = pasta.getParent();
		
		boolean sucesso= new File (pastaOrigem +"\\out").mkdir();
		
		String caminhoSaida = pastaOrigem +"\\out\\summary.csv";
		
		
		
		
		
		try(BufferedReader br = new BufferedReader(new FileReader(path))){
			
			String linha = br.readLine();
			while (linha != null) {
				
				String[] campos=linha.split(",");
				String produto = campos[0];
				Double preco = Double.parseDouble(campos[1]);
				Integer quantidade = Integer.parseInt(campos[2]);
				
				
				lista.add(new Produtos(produto, preco, quantidade));
				
				
				linha = br.readLine();
				
					}
			try(BufferedWriter wr = new BufferedWriter(new FileWriter(caminhoSaida))) {
				
				for (Produtos l : lista) {
					
					wr.write(l.getProduto()+","+ String.format("%.2f",l.total()));
					wr.newLine();
				}
				
				System.out.println("Arquivo Criado!");
			
			}
			catch(IOException e) {
				System.out.println("Error: "+ e.getMessage());
			
		    }	
	     }
	     catch(IOException e) {
			    System.out.println("Error: "+ e.getMessage());
	     } 
				
				
		
		
		
	}

}
