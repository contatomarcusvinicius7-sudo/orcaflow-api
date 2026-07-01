package br.com.orcaflow.api.config;

import br.com.orcaflow.api.entity.*;
import br.com.orcaflow.api.enums.*;
import br.com.orcaflow.api.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Configuration
public class DataSeeder {
    @Bean
    @Profile("!prod")
    CommandLineRunner seedDemoData(
            CompanyRepository companyRepository,
            UserRepository userRepository,
            ClientRepository clientRepository,
            BudgetRepository budgetRepository,
            FollowUpRepository followUpRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            if (userRepository.existsByEmailIgnoreCase("admin@orcaflow.com.br")) {
                return;
            }

            Company company = new Company();
            company.setName("Marcenaria Demo ABC");
            company.setStatus(CompanyStatus.TRIAL);
            company.setTrialEndsAt(LocalDateTime.now().plusDays(14));
            company = companyRepository.save(company);

            AppUser user = new AppUser();
            user.setCompany(company);
            user.setName("Admin OrçaFlow");
            user.setEmail("admin@orcaflow.com.br");
            user.setPasswordHash(passwordEncoder.encode("123456"));
            user.setRole(UserRole.OWNER);
            user.setActive(true);
            userRepository.save(user);

            Client c1 = makeClient(company, "Carlos Mendes", "11984522100", "Ribeirão Pires, SP", "Cozinha planejada", ClientStatus.LEAD, "Cliente pediu projeto em L com torre quente.");
            Client c2 = makeClient(company, "Fernanda Rocha", "11993214567", "Mauá, SP", "Quarto casal", ClientStatus.ATIVO, "Quer roupeiro com portas de correr.");
            Client c3 = makeClient(company, "Rafael Almeida", "11977654321", "Santo André, SP", "Home office", ClientStatus.LEAD, "Trabalha em casa e precisa de bancada sob medida.");
            clientRepository.save(c1);
            clientRepository.save(c2);
            clientRepository.save(c3);

            Budget b1 = makeBudget(company, c1, "Cozinha planejada", new BigDecimal("18500.00"), LocalDateTime.now().plusDays(35), LocalDateTime.now().plusDays(1).withHour(10).withMinute(30), "Projeto completo de cozinha planejada com armários inferiores e superiores.", BudgetStatus.ORCAMENTO_ENVIADO);
            Budget b2 = makeBudget(company, c2, "Quarto casal", new BigDecimal("12300.00"), LocalDateTime.now().plusDays(28), LocalDateTime.now().plusDays(2).withHour(14).withMinute(0), "Guarda-roupa planejado com cabeceira e criados.", BudgetStatus.FOLLOW_UP);
            Budget b3 = makeBudget(company, c3, "Home office", new BigDecimal("6900.00"), LocalDateTime.now().plusDays(21), LocalDateTime.now().plusDays(3).withHour(16).withMinute(0), "Bancada, nichos e armário aéreo para escritório.", BudgetStatus.NOVO_LEAD);
            budgetRepository.save(b1);
            budgetRepository.save(b2);
            budgetRepository.save(b3);

            followUpRepository.save(makeFollowUp(company, c1, b1, b1.getNextReturn(), FollowUpStatus.PENDENTE));
            followUpRepository.save(makeFollowUp(company, c2, b2, b2.getNextReturn(), FollowUpStatus.PENDENTE));
            followUpRepository.save(makeFollowUp(company, c3, b3, b3.getNextReturn(), FollowUpStatus.PENDENTE));
        };
    }

    private Client makeClient(Company company, String name, String whatsapp, String city, String environment, ClientStatus status, String observations) {
        Client client = new Client();
        client.setCompany(company);
        client.setName(name);
        client.setWhatsapp(whatsapp);
        client.setCity(city);
        client.setEnvironment(environment);
        client.setStatus(status);
        client.setLastContact(LocalDateTime.now());
        client.setObservations(observations);
        return client;
    }

    private Budget makeBudget(Company company, Client client, String environment, BigDecimal value, LocalDateTime deadline, LocalDateTime nextReturn, String description, BudgetStatus status) {
        Budget budget = new Budget();
        budget.setCompany(company);
        budget.setClient(client);
        budget.setEnvironment(environment);
        budget.setValue(value);
        budget.setEstimatedDeadline(deadline);
        budget.setNextReturn(nextReturn);
        budget.setDescription(description);
        budget.setStatus(status);
        return budget;
    }

    private FollowUp makeFollowUp(Company company, Client client, Budget budget, LocalDateTime scheduledAt, FollowUpStatus status) {
        FollowUp followUp = new FollowUp();
        followUp.setCompany(company);
        followUp.setClient(client);
        followUp.setBudget(budget);
        followUp.setScheduledAt(scheduledAt);
        followUp.setStatus(status);
        return followUp;
    }
}
