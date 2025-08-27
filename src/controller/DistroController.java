package controller;

import java.io.*;

public class DistroController {
	String so;

	public DistroController() {
		super();
	}

	public void os() {
		String os = System.getProperty("os.name");
		so = os;
		System.out.println("OS: " + os + ". ");
	}

	public void listDist() {
		String dist = null;
		if (so.toLowerCase().contains("linux")) {
			dist = "cat /etc/os-release";
		} else {
			System.out.println("O seu sistema não é linux.");
		}
		String[] distArr = dist.split(" ");
		try {
			Process p = Runtime.getRuntime().exec(distArr);
			InputStream fluxo = p.getInputStream();
			InputStreamReader leitor = new InputStreamReader(fluxo);
			BufferedReader buffer = new BufferedReader(leitor);
			System.out.println("==Informações da Distribuição==");
			String linha = buffer.readLine();
			while (linha != null) {
				if (linha.toLowerCase().contains("name") || linha.toLowerCase().contains("version")) {
					System.out.println(linha);
					linha = buffer.readLine();
				}else {
					break;
				}
			}
			

			buffer.close();
			leitor.close();
			fluxo.close();
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}
}
