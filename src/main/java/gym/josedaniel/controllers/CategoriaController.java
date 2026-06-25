package gym.josedaniel.controllers;

import gym.josedaniel.domain.Categoria;
import gym.josedaniel.service.CategoriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categoria")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping("/listado")
    public String listado(Model model) {
        var categorias = categoriaService.getCategorias();
        model.addAttribute("categorias", categorias);
        model.addAttribute("totalCategorias", categorias.size());
        model.addAttribute("categoria", new Categoria());
        return "/categoria/listado";
    }

    @PostMapping("/guardar")
    public String guardar(Categoria categoria) {
        categoriaService.save(categoria);
        return "redirect:/categoria/listado";
    }

    @GetMapping("/modificar/{id}")
    public String modificar(@PathVariable Integer id, Model model) {
        Categoria categoria = categoriaService.getCategoria(id);

        if (categoria == null) {
            return "redirect:/categoria/listado";
        }

        model.addAttribute("categoria", categoria);
        return "/categoria/modifica";
    }

    @PostMapping("/eliminar")
    public String eliminar(Integer id) {
        categoriaService.delete(id);
        return "redirect:/categoria/listado";
    }
}