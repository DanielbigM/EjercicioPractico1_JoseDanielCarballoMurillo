package gym.josedaniel.service;

import gym.josedaniel.domain.Reserva;
import gym.josedaniel.repository.ReservaRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    @Transactional(readOnly = true)
    public List<Reserva> getReservas() {
        return reservaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Reserva getReserva(Integer id) {
        return reservaRepository.findById(id).orElse(null);
    }

    @Transactional
    public void save(Reserva reserva) {
        reservaRepository.save(reserva);
    }

    @Transactional
    public void delete(Integer id) {
        reservaRepository.deleteById(id);
    }
}