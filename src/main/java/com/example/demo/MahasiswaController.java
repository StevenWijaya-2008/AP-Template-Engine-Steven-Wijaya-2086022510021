package com.example.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;



@Controller
@RequestMapping(path="/mahasiswa")
public class MahasiswaController {
    @Autowired
    private MahasiswaRepository mahasiswaRepository;

    // URL: http://localhost:8080/mahasiswa/kehadiran
    @GetMapping(path="/kehadiran")
    public String getKehadiran(Model model) {
        Iterable<Mahasiswa> semuaMahasiswa = mahasiswaRepository.findAll();

        List<Mahasiswa> listHadir = new ArrayList<>();
        List<Mahasiswa> listTidakHadir = new ArrayList<>();

        for (Mahasiswa mhs : semuaMahasiswa) {
            if (mhs.getStatus().equalsIgnoreCase("Hadir")) {
                listHadir.add(mhs);
            } else {
                listTidakHadir.add(mhs); 
            }
        }

        model.addAttribute("hadir", listHadir);
        model.addAttribute("tidakHadir", listTidakHadir);

        return "kehadiran"; 
    }
}