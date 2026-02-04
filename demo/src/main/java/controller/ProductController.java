package controller;

import model.Producto;
import org.springframework.web.bind.annotation.*;
import service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<Producto> listar() {
        return service.listar();
    }

    @PostMapping
    public Producto crear(@RequestBody Producto producto) {
        return service.guardar(producto);
    }

    @GetMapping("/{id}")
    public Producto obtener(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }

    // 🛒 Comprar producto
    @PutMapping("/{id}/comprar")
    public Producto comprar(@PathVariable Long id) {
        return service.comprar(id);
    }

    // 📦 Reabastecer
    @PutMapping("/{id}/reabastecer")
    public Producto reabastecer(
            @PathVariable Long id,
            @RequestParam int cantidad) {
        return service.reabastecer(id, cantidad);
    }
}
