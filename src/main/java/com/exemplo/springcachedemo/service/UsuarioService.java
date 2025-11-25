package com.exemplo.springcachedemo.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    /**
     * @Cacheable("usuarios")
     * Quando este método for chamado pela primeira vez, ele executa normalmente.
     * O resultado é armazenado no cache chamado "usuarios".
     * Nas próximas chamadas com o mesmo ID, NÃO executa novamente —
     * o retorno vem diretamente do cache.
     */
    @Cacheable("usuarios")
    public String buscarUsuarioPorId(Integer id) {
        simulateSlowService(); // Simula operação lenta
        return "Usuário encontrado! ID = " + id;
    }

    /**
     * @CacheEvict(value = "usuarios", allEntries = true)
     * Apaga TODAS as chaves do cache "usuarios".
     * Usado para demonstrar a limpeza do cache.
     */
    @CacheEvict(value = "usuarios", allEntries = true)
    public void limparCache() {
        System.out.println("🔥 Cache de usuários LIMPO!");
    }

    /**
     * Simula um tempo de processamento (ex.: consulta no banco)
     */
    private void simulateSlowService() {
        try {
            Thread.sleep(2000); // 2 segundos
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
