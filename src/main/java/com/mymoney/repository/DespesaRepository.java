package com.mymoney.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mymoney.model.Despesa;

public interface DespesaRepository extends JpaRepository<Despesa, Long> {
	// Exemplo de consulta customizada

	// 1. Todas as despesas de um usuário
    List<Despesa> findByUsuarioId(Long usuarioId);

    // 2. Despesas de um usuário em um período (muito usado para relatórios mensais)
    List<Despesa> findByUsuarioIdAndDataBetween(
            Long usuarioId,
            LocalDate dataInicio,
            LocalDate dataFim
    );

    // 3. Despesas de um usuário em uma categoria específica
    List<Despesa> findByUsuarioIdAndCategoriaId(
            Long usuarioId,
            Long categoriaId
    );

    // 4. Total gasto por usuário em um período (para soma rápida sem carregar lista)
    @Query("SELECT COALESCE(SUM(d.valor), 0) FROM Despesa d " +
           "WHERE d.usuario.id = :usuarioId " +
           "AND d.data BETWEEN :inicio AND :fim")
    BigDecimal calcularTotalDespesas(
            @Param("usuarioId") Long usuarioId,
            @Param("inicio") LocalDate inicio,
            @Param("fim") LocalDate fim
    );

    // 5. Busca por descrição (opcional, se quiser pesquisa livre)
    List<Despesa> findByUsuarioIdAndNomeContainingIgnoreCase(
            Long usuarioId,
            String nome
    );

    // 6. Despesas recentes (últimos 30 dias, por exemplo)
    @Query("SELECT d FROM Despesa d " +
           "WHERE d.usuario.id = :usuarioId " +
           "AND d.data >= :dataLimite " +
           "ORDER BY d.data DESC")
    List<Despesa> findDespesasRecentes(
            @Param("usuarioId") Long usuarioId,
            @Param("dataLimite") LocalDate dataLimite
    );
}