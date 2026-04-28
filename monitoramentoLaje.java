import java.util.Scanner;

public class monitoramentoLaje {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double cargaProjeto = 15.0;
        double limiteSeguranca = cargaProjeto * 0.8;

        System.out.println("--- Sistema SafeBuild: Monitoramento de Carga ---");
        System.out.print("Digite a leitura atual do sensor (kN/m): ");
        double cargaAtual = entrada.nextDouble();

        if (cargaAtual < limiteSeguranca) {

            System.out.println("Status: VERDE");
            System.out.println("Decisão: Operação normal. Carga dentro dos parâmetros de segurança");

        } else if (cargaAtual >= limiteSeguranca && cargaAtual <= cargaProjeto ) {
            System.out.println("Status: AMAELO (ALERTA)");
            System.out.println("Decisão: Reduzir velocidade de concretagem e evacuar pessoal não essencial");
        
        } else {
            System.out.println("Status: VERMELHO (CRÍTICO)");
            System.out.println("Decisão: IMTERROMPER IMEDIATAMENTE! Risco de colapso das escoras");

            if(cargaAtual > (cargaProjeto * 1.2)) {
                System.out.println("ALERTA ADICIONAL: Possivel falha catastrofica iminente. Evacuar área total. ");
            
            }

    }
}
}