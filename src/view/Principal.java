package view;

import controller.DistroController;
public class Principal {

	public static void main(String[] args) {
		DistroController dCon = new DistroController();
		
		dCon.os();
		dCon.listDist();
	}

}
