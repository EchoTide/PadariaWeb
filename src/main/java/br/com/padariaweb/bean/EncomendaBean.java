package br.com.padariaweb.bean;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;

import org.primefaces.context.RequestContext;

import br.com.padariaweb.entity.Cliente;
import br.com.padariaweb.entity.Encomenda;
import br.com.padariaweb.exception.ValidacaoException;
import br.com.padariaweb.service.IClienteService;
import br.com.padariaweb.service.IEncomendaService;
import br.com.padariaweb.util.AbstractView;
import lombok.Getter;
import lombok.Setter;

@ViewScoped
@ManagedBean
public class EncomendaBean extends AbstractView implements Serializable {

	private static final long serialVersionUID = -5954041217952634247L;

    @ManagedProperty("#{encomendaService}")
    private @Setter IEncomendaService encomendaService;

    @ManagedProperty("#{clienteService}")
    private @Setter IClienteService clienteService;

    private @Getter @Setter List<Encomenda> encomendas;
    private @Getter @Setter Encomenda filtro;
    private @Getter @Setter Encomenda encomendaSelecionada;
    private @Getter @Setter Date dtInicial;
    private @Getter @Setter Date dtFinal;
    private @Getter @Setter List<Cliente> clientes;

    @PostConstruct
    public void init() {
        filtro = new Encomenda();
        encomendaSelecionada = new Encomenda();

        clientes = clienteService.pesquisarCliente(
            new Cliente(), null, 500
        );

        pesquisar();
    }
	
	
	public void limpar() {
		filtro = new Encomenda();
		encomendaSelecionada = new Encomenda();
		pesquisar();
	}

	public void pesquisar() {
		encomendas = encomendaService.pesquisarEncomenda(filtro, dtInicial, dtFinal, null, 500);
	}

	public void cancelarEncomenda() throws ValidacaoException {
		RequestContext context = RequestContext.getCurrentInstance();
		
		encomendaService.cancelarEncomenda(encomendaSelecionada);
		
		context.addCallbackParam("retorno", "ok"); 
	}
	
	public BigDecimal calcularSaldo(Encomenda encomenda) {

	    if (encomenda == null) {
	        return BigDecimal.ZERO;
	    }

	    BigDecimal valorTotal = encomenda.getValorTotal() != null
	            ? encomenda.getValorTotal()
	            : BigDecimal.ZERO;

	    BigDecimal valorEntrada = encomenda.getValorEntrada() != null
	            ? encomenda.getValorEntrada()
	            : BigDecimal.ZERO;

	    return valorTotal.subtract(valorEntrada);
	}

}
