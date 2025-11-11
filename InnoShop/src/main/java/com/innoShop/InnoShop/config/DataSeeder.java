package com.innoShop.InnoShop.config;

import com.innoShop.InnoShop.entity.Product;
import com.innoShop.InnoShop.entity.PromoCode;
import com.innoShop.InnoShop.repository.ProductRepository;
import com.innoShop.InnoShop.repository.PromoCodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {
    private static final Logger logger = LoggerFactory.getLogger(DataSeeder.class);
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private PromoCodeRepository promoRepo;

    @Override
    public void run(String... args) {

        if (productRepository.count() > 0) {
            System.out.println("✅ Products already exist. Skipping seeding.");
            return;
        }

        List<Product> products = Arrays.asList(
                new Product("Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops", 109.95,
                        "Your perfect pack for everyday use and walks in the forest. Stash your laptop (up to 15 inches) in the padded sleeve.",
                        "men's clothing",
                        "https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_t.png",
                        3.9, 120),

                new Product("Mens Casual Premium Slim Fit T-Shirts", 22.3,
                        "Slim-fitting style, contrast raglan long sleeve, breathable and comfortable.",
                        "men's clothing",
                        "https://fakestoreapi.com/img/71-3HjGNDUL._AC_SY879._SX._UX._SY._UY_t.png",
                        4.1, 259),

                new Product("Mens Cotton Jacket", 55.99,
                        "Great outdoor jacket for spring, autumn, winter. Good gift choice.",
                        "men's clothing",
                        "https://fakestoreapi.com/img/71li-ujtlUL._AC_UX679_t.png",
                        4.7, 500),

                new Product("Mens Casual Slim Fit", 15.99,
                        "Color may vary slightly. Please check size chart carefully.",
                        "men's clothing",
                        "https://fakestoreapi.com/img/71YXzeOuslL._AC_UY879_t.png",
                        2.1, 430),

                new Product("John Hardy Women's Legends Naga Gold & Silver Dragon Bracelet", 695.00,
                        "Inspired by the mythical water dragon that protects the ocean's pearl.",
                        "jewelery",
                        "https://fakestoreapi.com/img/71pWzhdJNwL._AC_UL640_QL65_ML3_t.png",
                        4.6, 400),

                new Product("Solid Gold Petite Micropave", 168.00,
                        "Satisfaction guaranteed — return or exchange within 30 days.",
                        "jewelery",
                        "https://fakestoreapi.com/img/61sbMiUnoGL._AC_UL640_QL65_ML3_t.png",
                        3.9, 70),

                new Product("White Gold Plated Princess", 9.99,
                        "Wedding engagement solitaire diamond promise ring for her.",
                        "jewelery",
                        "https://fakestoreapi.com/img/71YAIFU48IL._AC_UL640_QL65_ML3_t.png",
                        3.0, 400),

                new Product("Pierced Owl Rose Gold Plated Stainless Steel", 10.99,
                        "Rose gold plated double flared tunnel plug earrings.",
                        "jewelery",
                        "https://fakestoreapi.com/img/51UDEzMJVpL._AC_UL640_QL65_ML3_t.png",
                        1.9, 100),

                new Product("WD 2TB Elements Portable External Hard Drive", 64.00,
                        "USB 3.0 and USB 2.0 compatibility. Fast data transfers.",
                        "electronics",
                        "https://fakestoreapi.com/img/61IBBVJvSDL._AC_SY879_t.png",
                        3.3, 203),

                new Product("SanDisk SSD PLUS 1TB Internal SSD", 109.00,
                        "Easy upgrade for faster boot and performance.",
                        "electronics",
                        "https://fakestoreapi.com/img/61U7T1koQqL._AC_SX679_t.png",
                        2.9, 470),

                new Product("Silicon Power 256GB SSD 3D NAND A55", 109.00,
                        "Fast transfer speed and guaranteed stable performance.",
                        "electronics",
                        "https://fakestoreapi.com/img/71kWymZ+c+L._AC_SX679_t.png",
                        4.8, 319),

                new Product("WD 4TB Gaming Drive for PlayStation 4", 114.00,
                        "Expand your PS4 storage easily.",
                        "electronics",
                        "https://fakestoreapi.com/img/61mtL65D4cL._AC_SX679_t.png",
                        4.8, 400),

                new Product("Acer SB220Q 21.5 inch Full HD IPS Monitor", 599.00,
                        "Ultra-thin IPS display with FreeSync.",
                        "electronics",
                        "https://fakestoreapi.com/img/81QpkIctqPL._AC_SX679_t.png",
                        2.9, 250),

                new Product("Samsung 49-Inch Curved Gaming Monitor", 999.99,
                        "Super ultrawide dual 27-inch equivalent QLED.",
                        "electronics",
                        "https://fakestoreapi.com/img/81Zt42ioCgL._AC_SX679_t.png",
                        2.2, 140),

                new Product("Women's 3-in-1 Snowboard Winter Coat", 56.99,
                        "Detachable warm fleece liner.",
                        "women's clothing",
                        "https://fakestoreapi.com/img/51Y5NI-I5jL._AC_UX679_t.png",
                        2.6, 235),

                new Product("Women's Faux Leather Moto Biker Jacket", 29.95,
                        "Comfortable stylish leather look.",
                        "women's clothing",
                        "https://fakestoreapi.com/img/81XH0e8fefL._AC_UY879_t.png",
                        2.9, 340),

                new Product("Women Rain Jacket Windbreaker", 39.99,
                        "Lightweight travel-friendly raincoat.",
                        "women's clothing",
                        "https://fakestoreapi.com/img/71HblAHs5xL._AC_UY879_-2t.png",
                        3.8, 679),

                new Product("Women Short Sleeve Boat Neck", 9.85,
                        "Lightweight fabric with great stretch.",
                        "women's clothing",
                        "https://fakestoreapi.com/img/71z3kpMAYsL._AC_UY879_t.png",
                        4.7, 130),

                new Product("Opna Women's Short Sleeve Moisture T-Shirt", 7.95,
                        "Highly breathable quick-dry sports top.",
                        "women's clothing",
                        "https://fakestoreapi.com/img/51eg55uWmdL._AC_UX679_t.png",
                        4.5, 146),

                new Product("DANVOUY Womens Casual Cotton Tee", 12.99,
                        "Soft cotton t-shirt for daily wear.",
                        "women's clothing",
                        "https://fakestoreapi.com/img/61pHAEJ4NML._AC_UX679_t.png",
                        3.6, 145)
        );


        productRepository.saveAll(products);

        System.out.println("✅ Product data seeded successfully!");

        if (promoRepo.count() == 0) {
            promoRepo.save(new PromoCode("SAVE10", 10, LocalDate.now().plusDays(30)));
            promoRepo.save(new PromoCode("NEW20", 20, LocalDate.now().plusDays(10)));
            promoRepo.save(new PromoCode("FESTIVE15", 15, LocalDate.now().plusDays(45)));
            logger.info("✅ Promo Codes Seeded Successfully");
        }
    }
}
