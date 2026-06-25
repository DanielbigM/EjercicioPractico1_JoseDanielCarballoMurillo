package gym.josedaniel.controllers;

import gym.josedaniel.domain.Reserva;
import gym.josedaniel.service.ReservaService;
import gym.josedaniel.service.ServicioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reserva")
public class ReservaController {

    private final ReservaService reservaService;
    private final ServicioService servicioService;

    public ReservaController(ReservaService reservaService, ServicioService servicioService) {
        this.reservaService = reservaService;
        this.servicioService = servicioService;
    }

    @GetMapping("/listado")
    public String listado(Model model) {
        var reservas = reservaService.getReservas();
        var servicios = servicioService.getServicios();

        model.addAttribute("reservas", reservas);
        model.addAttribute("totalReservas", reservas.size());
        model.addAttribute("servicios", servicios);
        model.addAttribute("reserva", new Reserva());

        return "/reserva/listado";
    }

    @PostMapping("/guardar")
    public String guardar(Reserva reserva) {
        reservaService.save(reserva);
        return "redirect:/reserva/listado";
    }

    @PostMapping("/eliminar")
    public String eliminar(Integer id) {
        reservaService.delete(id);
        return "redirect:/reserva/listado";
    }
}