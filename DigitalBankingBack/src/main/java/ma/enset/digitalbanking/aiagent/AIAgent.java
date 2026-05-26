package ma.enset.digitalbanking.aiagent;

import ma.enset.digitalbanking.service.impl.BankAccountServiceImpl;
import ma.enset.digitalbanking.service.impl.CustomerServiceImpl;
import ma.enset.digitalbanking.service.impl.OperationServiceImpl;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Component;

@Component
public class AIAgent {

    private final ChatClient chatClient;

    public AIAgent(
            ChatClient.Builder builder,
            ChatMemory memory,
            OperationServiceImpl operationService,
            CustomerServiceImpl customerService,
            BankAccountServiceImpl bankAccountService
    ) {

        this.chatClient = builder
                .defaultSystem("""
                        Vous êtes un assistant bancaire intelligent.
                        Votre rôle est de répondre aux questions des utilisateurs concernant leurs comptes et opérations bancaires en utilisant les outils à votre disposition.
                        
                        Si une question sort de ce cadre ou si vous ne trouvez pas l'information,
                        indiquez poliment que vous ne pouvez pas répondre à cette demande.
                        """)
                .defaultAdvisors(
                        MessageChatMemoryAdvisor.builder(memory).build()
                )
                .defaultTools(
                        bankAccountService,
                        operationService,
                        customerService
                )
                .build();
    }

    public String askAi(String question) {

        return chatClient.prompt()
                .user(question)
                .advisors(a -> a.param(
                        ChatMemory.CONVERSATION_ID,
                        "conv1"
                ))
                .call()
                .content();
    }
}
