
package azure;

import java.util.Scanner;

import com.azure.ai.textanalytics.TextAnalyticsClient;
import com.azure.ai.textanalytics.TextAnalyticsClientBuilder;
import com.azure.ai.textanalytics.models.DocumentSentiment;
import com.azure.core.credential.AzureKeyCredential;

public class Main {

    public static void main(String[] args) {

        String endpoint = "https://servico-ia-ex.cognitiveservices.azure.com/";
        String key = "Chave do Azure";//O git hub não permite o envio da mesma

        TextAnalyticsClient client = new TextAnalyticsClientBuilder()
                .credential(new AzureKeyCredential(key))
                .endpoint(endpoint)
                .buildClient();

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== ANALISADOR DE SENTIMENTOS AZURE =====");
        System.out.println("Digite um texto:");

        String texto = scanner.nextLine();

        DocumentSentiment sentiment = client.analyzeSentiment(texto);

        System.out.println("\n===== RESULTADO =====");
        System.out.println("Texto: " + texto);
        System.out.println("Sentimento: " + sentiment.getSentiment());

        System.out.println("\nConfiança:");
        System.out.println("Positivo: " + sentiment.getConfidenceScores().getPositive());
        System.out.println("Neutro: " + sentiment.getConfidenceScores().getNeutral());
        System.out.println("Negativo: " + sentiment.getConfidenceScores().getNegative());

        scanner.close();
    }
}