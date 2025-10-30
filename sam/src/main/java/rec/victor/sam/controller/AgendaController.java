package rec.victor.sam.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rec.victor.sam.dto.request.AgendaDTORequest;
import rec.victor.sam.entity.Agenda;
import rec.victor.sam.entity.Usuario;
import rec.victor.sam.service.AgendaService;
import rec.victor.sam.service.UsuarioService;

import java.util.List;

@RestController
@RequestMapping("api/agenda")
@CrossOrigin("*")
public class AgendaController {

    private final AgendaService agendaService;
    private final UsuarioService usuarioService;

    public AgendaController(AgendaService agendaService, UsuarioService usuarioService){
        this.agendaService = agendaService;
        this.usuarioService = usuarioService;
    }

    @GetMapping("Listar")
    public ResponseEntity<List<Agenda>> listarAgendas(){
        List<Agenda>agendas = agendaService.listarAgendas();
        return ResponseEntity.ok(agendas);
    }

    @PostMapping("Criar-agenda")
    public ResponseEntity<Agenda> criar(@RequestBody AgendaDTORequest request){
        Agenda agenda = new Agenda();
        agenda.setNome(request.getNome());
        agenda.setEndereco(request.getEndereco());
        agenda.setTelefone(request.getTelefone());
        agenda.setStatus(request.getStatus());

        Usuario usuario = usuarioService.buscarPorId(request.getUsuarioId());
        agenda.setUsuario(usuario);

        Agenda novaAgenda = agendaService.criar(agenda);
        return ResponseEntity.ok(novaAgenda);
    }
}
