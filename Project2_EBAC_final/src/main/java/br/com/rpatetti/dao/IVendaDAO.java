/**
 * 
 */
package br.com.rpatetti.dao;

import br.com.rpatetti.dao.generic.IGenericDAO;
import br.com.rpatetti.domain.Venda;
import br.com.rpatetti.exceptions.TipoChaveNaoEncontradaException;

/**
 * @author rodrigo.pires
 *
 */
public interface IVendaDAO extends IGenericDAO<Venda, String> {

	public void finalizarVenda(Venda venda) throws TipoChaveNaoEncontradaException;
}
