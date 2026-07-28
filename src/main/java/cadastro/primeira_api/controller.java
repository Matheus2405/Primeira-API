package cadastro.primeira_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

    @Controller
    public class controller {

        @Autowired
        private Repositorio repositorio;

        @GetMapping("/cliente")
        public String client(Model model) {
            model.addAttribute("base",new base());
            return "pagina";
        }
        @PostMapping("/sucesso")
        public String salvar(@ModelAttribute("base") base base) {
            repositorio.save(base);
            return "redirect:/sucesso";
        }
        @GetMapping("/sucesso")
        public String sucesso(){
            return"sucesso";
        }
    }


