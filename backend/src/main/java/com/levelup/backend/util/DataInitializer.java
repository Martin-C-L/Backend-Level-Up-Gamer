package com.levelup.backend.util;

import com.levelup.backend.entity.Producto;
import com.levelup.backend.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

        @Bean
        CommandLineRunner initDatabase(ProductoRepository repository) {
                return args -> {
                        // Guardamos los productos. Al usar 'create-drop' en properties,
                        // la base de datos estará vacía al iniciar, así que esto se ejecutará siempre.

                        // 1. Ajedrez
                        crearProducto(repository, "Ajedrez Nación", "juegos", 29990,
                                        "https://nacionajedrez.cl/cdn/shop/files/DSC016357_5000x.jpg?v=1702304297",
                                        "Juego de ajedrez de alta calidad.");

                        // 2. Mouse Logitech
                        crearProducto(repository, "Mouse Logitech G203", "mouse", 15990,
                                        "https://resource.logitech.com/w_692,c_lpad,ar_4:3,q_auto:best,f_auto,dpr_auto/content/dam/gaming/en/products/g203/g203-gallery-1.png?v=1",
                                        "Mouse gamer con iluminación RGB.");

                        // 3. Silla Gamer
                        crearProducto(repository, "Silla Gamer Cougar", "sillas", 89990,
                                        "https://media.falabella.com/falabellaCL/125222405_01/w=1500,h=1500,fit=pad",
                                        "Silla ergonómica para gamers.");

                        // 4. Polera
                        crearProducto(repository, "Polera personalizada", "poleras", 12990,
                                        "https://m.media-amazon.com/images/I/61-PblYntsL._AC_SL1500_.jpg",
                                        "Polera de algodón con diseño exclusivo.");

                        // 5. PS5
                        crearProducto(repository, "PS5", "consolas", 500990,
                                        "https://gmedia.playstation.com/is/image/SIEPDC/ps5-product-thumbnail-01-en-14sep21?$facebook$",
                                        "Consola de última generación Sony.");

                        // 6. Monitor
                        crearProducto(repository, "Monitor Curvo", "computadores", 250000,
                                        "https://img.global.news.samsung.com/mx/wp-content/uploads/2022/02/Odyssey-Neo-G9_2.jpg",
                                        "Monitor Full HD ideal para gaming.");

                        // 7. Teclado (EL NUEVO)
                        crearProducto(repository, "Teclado Mecánico Redragon", "teclados", 34990,
                                        "https://media.solotodo.com/media/products/754633_picture_1528247905.png",
                                        "Teclado mecánico con retroiluminación RGB.");

                        // 8. Nintendo Switch (EL NUEVO)
                        crearProducto(repository, "Nintendo Switch OLED", "consolas", 379990,
                                        "https://m.media-amazon.com/images/I/61-PblYntsL._AC_SL1500_.jpg",
                                        "Consola portátil y de sobremesa de Nintendo.");

                        // --- 5 productos de la categoría 'computadores' ---
                        crearProducto(repository, "Notebook Dell Inspiron 15", "computadores", 450000,
                                        "https://i.dell.com/sites/csimages/Video_Imagery/all/inspiron-15-3000-laptop.jpg",
                                        "Notebook Dell con procesador Intel i5 y 8GB RAM.");
                        crearProducto(repository, "PC Gamer Ryzen 5", "computadores", 650000,
                                        "https://www.spdigital.cl/img/products/2021/11/pcgamer-ryzen5.jpg",
                                        "PC de escritorio con Ryzen 5 y RTX 3060.");
                        crearProducto(repository, "All in One HP 24", "computadores", 520000,
                                        "https://www.hp.com/cl-es/shop/Html/Merch/Images/c06524107_1750x1285.jpg",
                                        "Computador todo en uno HP de 24 pulgadas.");
                        crearProducto(repository, "MacBook Air M1", "computadores", 900000,
                                        "https://store.storeimages.cdn-apple.com/4668/as-images.apple.com/is/macbook-air-m1-202011-gallery1?wid=4000&hei=3072&fmt=jpeg&qlt=90&.v=1604278672000",
                                        "MacBook Air con chip M1, 256GB SSD.");
                        crearProducto(repository, "Mini PC Intel NUC", "computadores", 300000,
                                        "https://www.intel.la/content/dam/www/central-libraries/us/en/images/2021-10/mini-pc-intel-nuc-11-enthusiast-kit-1x1.jpg",
                                        "Mini PC compacto ideal para oficina y hogar.");

                        // --- 5 productos de la categoría 'consolas' ---
                        crearProducto(repository, "Xbox Series X", "consolas", 499990,
                                        "https://www.xbox.com/es-CL/consoles/xbox-series-x/console",
                                        "Consola de última generación de Microsoft.");
                        crearProducto(repository, "PlayStation 4 Slim", "consolas", 299990,
                                        "https://www.sony.com/image/ps4-slim.jpg",
                                        "Consola Sony PS4 Slim 1TB.");
                        crearProducto(repository, "Nintendo Switch Lite", "consolas", 199990,
                                        "https://m.media-amazon.com/images/I/71r0fG6pGGL._AC_SL1500_.jpg",
                                        "Versión portátil de la Nintendo Switch.");
                        crearProducto(repository, "Xbox Series S", "consolas", 299990,
                                        "https://www.xbox.com/es-CL/consoles/xbox-series-s/console",
                                        "Consola digital compacta de Microsoft.");
                        crearProducto(repository, "Steam Deck", "consolas", 450000,
                                        "https://cdn.cloudflare.steamstatic.com/steamdeck/images/og_image.jpg",
                                        "Consola portátil de Valve para juegos de PC.");

                        // --- 5 productos de la categoría 'mouse' ---
                        crearProducto(repository, "Mouse Razer DeathAdder", "mouse", 24990,
                                        "https://assets2.razerzone.com/images/pnx.assets/6e7e2e2e7e2e2e2e2e2e2e2e2e2e2e2e/razer-deathadder-v2-01.png",
                                        "Mouse ergonómico para gaming profesional.");
                        crearProducto(repository, "Mouse Logitech MX Master 3", "mouse", 69990,
                                        "https://resource.logitech.com/w_692,c_lpad,ar_4:3,q_auto:best,f_auto,dpr_auto/content/dam/logitech/en/products/mice/mx-master-3/gallery/mx-master-3-top-view.png?v=1",
                                        "Mouse inalámbrico avanzado para productividad.");
                        crearProducto(repository, "Mouse Redragon Cobra", "mouse", 19990,
                                        "https://redragon.es/wp-content/uploads/2020/09/M711-COBRA-1.png",
                                        "Mouse gamer con sensor óptico de alta precisión.");
                        crearProducto(repository, "Mouse HP X1000", "mouse", 5990,
                                        "https://ssl-product-images.www8-hp.com/digmedialib/prodimg/lowres/c03715545.png",
                                        "Mouse óptico USB de HP, ideal para oficina.");
                        crearProducto(repository, "Mouse Genius DX-110", "mouse", 4990,
                                        "https://www.geniusnet.com/images/product/2017/09/20170920155313_635.png",
                                        "Mouse económico y confiable para uso diario.");

                        System.out.println("--- BASE DE DATOS REINICIADA: 23 Productos Cargados Exitosamente ---");
                };
        }

        private void crearProducto(ProductoRepository repo, String nombre, String cat, Integer precio, String img,
                        String desc) {
                Producto p = new Producto();
                p.setNombre(nombre);
                p.setCategoria(cat);
                p.setPrecio(precio);
                p.setImagen(img); // Asegúrate de que en tu Entidad se llame 'imagen'
                p.setDescripcion(desc);
                repo.save(p);
        }
}