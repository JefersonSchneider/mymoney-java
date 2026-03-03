package com.mymoney.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mymoney.model.Despesa;
import com.mymoney.model.Receita;

public interface ReceitaRepository extends JpaRepository<Receita, Long> {
	// 1. Todas as receitas de um usuário
	List<Receita> findByUsuarioId(Long usuarioId);

	// 2. Receitas de um usuário em um período (relatórios mensais)
	List<Receita> findByUsuarioIdAndDataBetween(Long usuarioId, LocalDate dataInicio, LocalDate dataFim);

	// 3. Receitas de um usuário em uma categoria específica
	List<Receita> findByUsuarioIdAndCategoriaId(Long usuarioId, Long categoriaId);

	// 4. Total recebido por usuário em um período
	@Query("SELECT COALESCE(SUM(r.valor), 0) FROM Receita r " + "WHERE r.usuario.id = :usuarioId "
			+ "AND r.data BETWEEN :inicio AND :fim")
	BigDecimal calcularTotalReceitas(@Param("usuarioId") Long usuarioId, @Param("inicio") LocalDate inicio,
			@Param("fim") LocalDate fim);

	// 5. Busca por descrição/nome
	List<Receita> findByUsuarioIdAndNomeContainingIgnoreCase(Long usuarioId, String nome);

	// 6. Receitas recentes (últimos 30 dias, por exemplo)
	@Query("SELECT r FROM Receita r " + "WHERE r.usuario.id = :usuarioId " + "AND r.data >= :dataLimite "
			+ "ORDER BY r.data DESC")
	List<Receita> findReceitasRecentes(@Param("usuarioId") Long usuarioId, @Param("dataLimite") LocalDate dataLimite);

}
