/**
 * com operações usando JOp�onPane que permita
ao usuário inserir números e consultar as chamadas perdidas.
 */

package view;

import javax.swing.JOptionPane;
import br.gui.filagenerica.*;
import controller.TelefoneController;

public class Principal {

	public static void main(String[] args) {
		Fila<String> f = new Fila<>();
		TelefoneController t = new TelefoneController();
		
		String menu = "1 - Inserir chamada\n"
				+ "2 - Consultar chamadas perdidas\n"
				+ "0 - Sair";
		
		int opc;
		do {
			opc = Integer.parseInt(JOptionPane.showInputDialog(menu));
			
			switch(opc) {
				case 1:
					String numeroTelefone = JOptionPane.showInputDialog("Digite o n° de tel");
					t.insereLigacao(f, numeroTelefone);
					break;
				case 2:
					t.consultaLigacoes(f);
					break;
				case 0:
					//JOptionPane.showMessageDialog(null, "FIM");
					break;
				default:
					JOptionPane.showMessageDialog(null, "Escolher umas das opções!");
			}
			
		}while(opc != 0);
	}

}
