package rec.victor.sam.service;

import org.springframework.stereotype.Service;
import rec.victor.sam.entity.Agenda;
import rec.victor.sam.repository.AgendaRepository;

import java.util.List;

@Service
public class AgendaService {

    private final AgendaRepository agendaRepository;

    public AgendaService(AgendaRepository agendaRepository){
        this.agendaRepository = agendaRepository;
    }

    public List<Agenda> listarAgendas(){
        return agendaRepository.findAll();
    }

    public Agenda criar(Agenda agenda){
        return agendaRepository.save(agenda);
    }
}
