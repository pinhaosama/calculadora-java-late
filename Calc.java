import java.util.Scanner;

public class Calc {
    private double valor1, valor2;
    private String operador;
    private String[] componentes;
    
    public Calc() {}
    
    public void interpretarEntrada(String entrada){
        componentes = entrada.split(" ");
        
        if(componentes.length != 3){
            valor1 = 0;
            valor2 = 0;
            operador = ""; 
        }else{
            valor1 = Double.parseDouble(componentes[0]);
            operador = componentes[1];
            valor2 = Double.parseDouble(componentes[2]);
        }
    }
    
    public double soma(){
        return valor1 + valor2; 
    }
    public double sub(){
        return valor1 - valor2; 
    }
    public double mult(){
        return  valor1 * valor2; 
    }
    public double div(){
        return valor1 / valor2; 
    }
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Calc calc = new Calc();
        
        System.out.println("Entrada: ");
        String entrada = sc.nextLine();
        
        while(!entrada.equals("FIM")){
            calc.interpretarEntrada(entrada);
        
            switch(calc.operador){
                case "+" -> System.out.println("Resultado: " + calc.soma());
                case "-" -> System.out.println("Resultado: " + calc.sub());
                case "*" -> System.out.println("Resultado: " + calc.mult());
                case "/" -> System.out.println("Resultado: " + calc.div());
                default -> System.out.println("Erro");
            }
            
            System.out.print("Entrada: ");
            entrada = sc.nextLine();
        }
        sc.close();
    }
}