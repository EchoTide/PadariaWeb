package br.com.padariaweb.dao.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;

import br.com.padariaweb.dao.IEncomendaDao;
import br.com.padariaweb.entity.Encomenda;

@Repository
public class EncomendaDao extends GenericoCRUDDAOJPA<Encomenda, Long> implements IEncomendaDao {

	public List<Encomenda> pesquisarEncomenda(Encomenda filtro, Date dtInicial, Date dtFinal, Integer first, Integer maxPerPage) {
		return createCriteriaPesquisar(filtro, dtInicial, dtFinal, first, maxPerPage);
	}

	@SuppressWarnings("unchecked")
	private List<Encomenda> createCriteriaPesquisar(Encomenda filtro, Date dtInicial, Date dtFinal, Integer first, Integer maxPerPage) {
		Criteria c = criteria();
		c.createAlias("cliente", "cliente");

		if (filtro.getSqEncomenda() != null)
			c.add(Restrictions.eq("sqEncomenda", filtro.getSqEncomenda()));

		if (dtInicial != null)
			c.add(Restrictions.ge("dtRetirada", dtInicial));
		
		if (dtFinal != null)
			c.add(Restrictions.le("dtRetirada", dtFinal));

		if (filtro.getCliente() != null && filtro.getCliente().getSqCliente() != null)
			c.add(Restrictions.eq("cliente.sqCliente", filtro.getCliente().getSqCliente()));

		if (first != null)
			c.setFirstResult(first);
		if (maxPerPage != null)
			c.setMaxResults(maxPerPage);

		return c.list();
	}

	@SuppressWarnings("unchecked")
	public List<Encomenda> verificaEncomendaExistente(Encomenda filtro) {
		Criteria c = criteria();

		if (filtro.getSqEncomenda() != null)
			c.add(Restrictions.ne("sqEncomenda", filtro.getSqEncomenda()));

		return c.list();
	}

}
