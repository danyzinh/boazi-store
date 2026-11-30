package br.com.baozistore.baozi_store.controller;


import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import br.com.baozistore.baozi_store.repository.PedidoRepository;
import br.com.baozistore.baozi_store.model.Pedido;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
	private final PedidoRepository pedidoRepository;

	public PedidoController(PedidoRepository pedidoRepository) {
	    this.pedidoRepository = pedidoRepository;
	}
	@PostMapping
	public Pedido salvar(@RequestBody Pedido pedido) {
	    return pedidoRepository.save(pedido);
	}
	@GetMapping
	public List<Pedido> listar() {
	    return pedidoRepository.findAll();
	}
	@GetMapping("/{id}")
	public Pedido buscarPorId(@PathVariable Long id) {
	    return pedidoRepository.findById(id).orElse(null);
	}
	@PutMapping("/{id}")
	public Pedido atualizar(@PathVariable Long id, @RequestBody Pedido pedido) {
	    pedido.setId(id);
	    return pedidoRepository.save(pedido);
	}
	@DeleteMapping("/{id}")
	public void excluir(@PathVariable Long id) {
	    pedidoRepository.deleteById(id);
	}
	

}
