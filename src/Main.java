import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		menu(scanner);
		scanner.close();
	}	
	
	public static void menu(Scanner scanner) {
	  
	    int op;
	  
	    do {
	    System.out.println("===MENU===");
	    System.out.println("1- CALCULADORA");
	    System.out.println("2- EQUACOES");
	    System.out.println("3- SAIR DO SISTEMA");
	    
	    System.out.print("ESCOLHA UMA DAS OPCOES: ");
	    op = scanner.nextInt();
	    
	    switch (op){
	        case 1: 
	           calculadora(scanner);
	        break;
	        
	        case 2:
	            equacoes(scanner);
	            break;
	            
	       case 3: 
	           System.out.println("SAINDO DO SISTEMA...");
	           break;
	           
	       default: 
	          System.out.println("ERRO...");
	          break;
	    }
	    } while(op!=3);
	   
	}
	
	public static void calculadora(Scanner scanner){
	    
	     double resultado = 0;
        char op;

        System.out.print("ESCOLHA UMA OPERACAO (+ - * /): ");
        op = scanner.next().charAt(0);

        while (true) {

            System.out.print("Digite um numero ou '=' para terminar: ");
            String entrada = scanner.next();

            if (entrada.equals("=")) {
                break;
            }

            double num = Double.parseDouble(entrada);

            if (op == '+') {
                resultado += num;
            } else if (op == '-') {
                resultado -= num;
            } else if (op == '*') {
                if (resultado == 0) resultado = 1;
                resultado *= num;
            } else if (op == '/') {
                if (resultado == 0) resultado = num;
                else resultado /= num;
            }
        }

        System.out.println("Resultado: " + resultado);
        
	}
	
	public static void equacoes(Scanner scanner){
	    
	    double a,b,y,c,x;
	double x1 = 0;
	double x2 = 0;
	
	System.out.println ("===CALCULADORA DE EQUACAO===");
	
	System.out.println ("DIGITE O VALOR DE A: ");
	a = scanner.nextDouble();
	
	System.out.println("DIGITE O VALOR DE B: ");
	b = scanner.nextDouble();
	
	System.out.println("DIGITE O VALOR DE C (DIGITE 0 PARA EQUACAO DE PRIMEIRO GRAU)");
	c = scanner.nextDouble();
	
	if (c != 0){
	    y= (b*b) - 4*a*c;
	    
	    if (y>0){
	    x1= ((-b)+y)/2*a;
	     x2= ((-b)-y)/2*a;
	    } else {
	        System.out.println("RAIZ NAO EXISTE");
	    }
	     System.out.println("RAIZ 1: " + x1);
	     System.out.println("RAIZ 2: "+ x2);
	} else if (c == 0){
	    x= (-b)/a;
	    System.out.println("RESULTADO: "+ x);
	} else {
	    System.out.println("ERRO");
    	}
	}
}