package gym.josedaniel.controllers;

import gym.josedaniel.domain.Servicio;
import gym.josedaniel.service.CategoriaService;
import gym.josedaniel.service.ServicioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/servicio")
public class ServicioController {

    private final ServicioService servicioService;
    private final CategoriaService categoriaService;

    public ServicioController(ServicioService servicioService, CategoriaService categoriaService) {
        this.servicioService = servicioService;
        this.categoriaService = categoriaService;
    }

    @GetMapping("/listado")
    public String listado(Model model) {
        var servicios = servicioService.getServicios();
        var categorias = categoriaService.getCategorias();

        model.addAttribute("servicios", servicios);
        model.addAttribute("totalServicios", servicios.size());
        model.addAttribute("categorias", categorias);
        model.addAttribute("servicio", new Servicio());

        return "/servicio/listado";
    }

    @PostMapping("/guardar")
    public String guardar(Servicio servicio) {
        servicioService.save(servicio);
        return "redirect:/servicio/listado";
    }

    @GetMapping("/modificar/{id}")
    public String modificar(@PathVariable Integer id, Model model) {
        Servicio servicio = servicioService.getServicio(id);

        if (servicio == null) {
            return "redirect:/servicio/listado";
        }

        model.addAttribute("servicio", servicio);
        model.addAttribute("categorias", categoriaService.getCategorias());

        return "/servicio/modifica";
    }

    @PostMapping("/eliminar")
    public String eliminar(Integer id) {
        servicioService.delete(id);
        return "redirect:/servicio/listado";
    }
}