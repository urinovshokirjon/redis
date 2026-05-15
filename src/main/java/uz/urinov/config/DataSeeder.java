package uz.urinov.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import uz.urinov.repository.ProductRepository;

import uz.urinov.entity.Product;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {
    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {
        if (productRepository.count() == 0) {
            log.info("Seeding product data...");
            productRepository.saveAll(List.of(
                    Product.builder().name("iPhone 15 Pro").description("Apple smartphone with A17 Pro chip").price(new BigDecimal("1199.99")).stock(50).category("Electronics").build(),
                    Product.builder().name("Samsung Galaxy S24").description("Samsung flagship with AI features").price(new BigDecimal("999.99")).stock(75).category("Electronics").build(),
                    Product.builder().name("MacBook Pro 16").description("Apple laptop with M3 Max chip").price(new BigDecimal("2499.99")).stock(30).category("Electronics").build(),
                    Product.builder().name("Sony WH-1000XM5").description("Noise cancelling wireless headphones").price(new BigDecimal("349.99")).stock(120).category("Electronics").build(),
                    Product.builder().name("iPad Air").description("Apple tablet with M2 chip").price(new BigDecimal("599.99")).stock(60).category("Electronics").build(),
                    Product.builder().name("Nike Air Max 90").description("Classic running shoes").price(new BigDecimal("129.99")).stock(200).category("Shoes").build(),
                    Product.builder().name("Adidas Ultraboost").description("Premium running shoes with Boost technology").price(new BigDecimal("179.99")).stock(150).category("Shoes").build(),
                    Product.builder().name("Levi's 501 Jeans").description("Original fit denim jeans").price(new BigDecimal("69.99")).stock(300).category("Clothing").build(),
                    Product.builder().name("North Face Jacket").description("Waterproof winter jacket").price(new BigDecimal("249.99")).stock(80).category("Clothing").build(),
                    Product.builder().name("Ray-Ban Aviator").description("Classic aviator sunglasses").price(new BigDecimal("154.99")).stock(100).category("Accessories").build(),
                    Product.builder().name("Canon EOS R6").description("Full-frame mirrorless camera").price(new BigDecimal("2299.99")).stock(25).category("Electronics").build(),
                    Product.builder().name("Sony PlayStation 5").description("Next-gen gaming console").price(new BigDecimal("499.99")).stock(40).category("Gaming").build(),
                    Product.builder().name("Nintendo Switch OLED").description("Portable gaming console with OLED screen").price(new BigDecimal("349.99")).stock(65).category("Gaming").build(),
                    Product.builder().name("Dyson V15 Detect").description("Cordless vacuum cleaner with laser").price(new BigDecimal("749.99")).stock(45).category("Home").build(),
                    Product.builder().name("Instant Pot Duo").description("7-in-1 electric pressure cooker").price(new BigDecimal("89.99")).stock(180).category("Home").build(),
                    Product.builder().name("Samsung 65\" OLED TV").description("4K Smart TV with AI upscaling").price(new BigDecimal("1799.99")).stock(20).category("Electronics").build(),
                    Product.builder().name("Apple Watch Ultra 2").description("Rugged smartwatch for athletes").price(new BigDecimal("799.99")).stock(55).category("Electronics").build(),
                    Product.builder().name("Bose SoundLink Max").description("Portable Bluetooth speaker").price(new BigDecimal("399.99")).stock(90).category("Electronics").build(),
                    Product.builder().name("Herman Miller Aeron").description("Ergonomic office chair").price(new BigDecimal("1395.00")).stock(15).category("Furniture").build(),
                    Product.builder().name("IKEA KALLAX Shelf").description("Modular storage shelf unit").price(new BigDecimal("69.99")).stock(200).category("Furniture").build(),
                    Product.builder().name("Yeti Rambler 30oz").description("Insulated stainless steel tumbler").price(new BigDecimal("35.00")).stock(500).category("Accessories").build(),
                    Product.builder().name("Kindle Paperwhite").description("E-reader with 6.8\" display").price(new BigDecimal("139.99")).stock(110).category("Electronics").build(),
                    Product.builder().name("Patagonia Fleece").description("Better Sweater fleece jacket").price(new BigDecimal("139.00")).stock(95).category("Clothing").build(),
                    Product.builder().name("Under Armour T-Shirt").description("HeatGear performance t-shirt").price(new BigDecimal("29.99")).stock(400).category("Clothing").build(),
                    Product.builder().name("Logitech MX Master 3S").description("Wireless ergonomic mouse").price(new BigDecimal("99.99")).stock(130).category("Electronics").build(),
                    Product.builder().name("Keychron K2 Keyboard").description("Wireless mechanical keyboard").price(new BigDecimal("89.99")).stock(85).category("Electronics").build(),
                    Product.builder().name("Samsonite Carry-On").description("Hardside spinner luggage 22\"").price(new BigDecimal("179.99")).stock(70).category("Travel").build(),
                    Product.builder().name("Osprey Atmos 65").description("Hiking backpack 65L").price(new BigDecimal("270.00")).stock(40).category("Travel").build(),
                    Product.builder().name("Crocs Classic Clog").description("Comfortable casual clogs").price(new BigDecimal("49.99")).stock(350).category("Shoes").build(),
                    Product.builder().name("Fitbit Charge 6").description("Advanced fitness tracker").price(new BigDecimal("159.95")).stock(140).category("Electronics").build()
            ));
            log.info("Seeded {} products successfully.", productRepository.count());
        }
    }
}
