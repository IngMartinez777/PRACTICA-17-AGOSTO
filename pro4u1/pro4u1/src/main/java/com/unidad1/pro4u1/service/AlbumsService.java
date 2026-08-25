package com.unidad1.pro4u1.service;

import com.unidad1.pro4u1.domain.Albums;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AlbumsService {
    public List<Albums> buscarAlbums(){
        List<Albums> miMusica = new ArrayList<>();
        miMusica.add(new Albums("Kill 'Em All",
                "Primer álbum de Metallica, publicado por el sello independiente Megaforce Records.", 
                "https://cdn.media.amplience.net/i/metallica/kill-em-all_cover"));
        
        miMusica.add(new Albums("no hay truco",
                ": Su segunda gran maqueta antes de dar el salto al formato profesional.", 
                "https://cdn-images.dzcdn.net/images/cover/452694874a0914f41cf59f848b428b5c/0x1900-000000-80-0-0.jpg"));
        
        miMusica.add(new Albums("Redimidos (Momentum)",
                "Momentum es el decimoquinto álbum de estudio del cantante dominicano de música cristiana Redimi2, lanzado el 29 de octubre de 2021", 
                "https://i.scdn.co/image/ab67616d0000b2730e2b816b89ff4d7e120de7f8"));
        return miMusica;
    }
    
}
