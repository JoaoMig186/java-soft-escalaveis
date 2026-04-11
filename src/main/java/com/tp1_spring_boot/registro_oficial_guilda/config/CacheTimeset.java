package com.tp1_spring_boot.registro_oficial_guilda.config;

import com.tp1_spring_boot.registro_oficial_guilda.application.service.PainelTaticoMissaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class CacheTimeset {
    private final PainelTaticoMissaoService painelTaticoMissaoService;

    @Scheduled(cron = "0 0 2 * * *")
    public void resetCache() {
        System.out.println("Limpando o cache...");
        painelTaticoMissaoService.cacheEvict();
        System.out.println("Fazendo a consulta");
        painelTaticoMissaoService.buscarTopMissoes();
    }
}
