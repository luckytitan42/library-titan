package org.example;

import org.example.entity.Book;
import org.example.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Bean
    CommandLineRunner init(BookRepository repo) {
        return args -> {
            // Программирование и IT
            repo.save(new Book(null, "Java: Полное руководство", "Герберт Шилдт", "978-5-001", 15, 8500.0, "Классика Java"));
            repo.save(new Book(null, "Чистый код", "Роберт Мартин", "978-5-002", 8, 7200.0, "Для профессионалов"));
            repo.save(new Book(null, "Грокаем алгоритмы", "Адитья Бхаргава", "978-5-003", 20, 5800.0, "Иллюстрированное пособие"));
            repo.save(new Book(null, "Паттерны проектирования", "Эрик Фримен", "978-5-004", 5, 9400.0, "Design Patterns"));
            repo.save(new Book(null, "Spring в действии", "Крейг Уоллс", "978-5-005", 12, 11000.0, "Руководство по Spring 6"));

            // Мировая классика
            repo.save(new Book(null, "1984", "Джордж Оруэлл", "978-5-006", 25, 3500.0, "Антиутопия"));
            repo.save(new Book(null, "Мастер и Маргарита", "Михаил Булгаков", "978-5-007", 18, 4200.0, "Роман"));
            repo.save(new Book(null, "Великий Гэтсби", "Фрэнсис Фицджеральд", "978-5-008", 10, 3100.0, "Американская классика"));
            repo.save(new Book(null, "Цветы для Элджернона", "Дэниел Киз", "978-5-009", 14, 3800.0, "Научная фантастика"));

            // Саморазвитие и бизнес
            repo.save(new Book(null, "Богатый папа, бедный папа", "Роберт Кийосаки", "978-5-010", 30, 4500.0, "Финансовая грамотность"));
            repo.save(new Book(null, "Атомные привычки", "Джеймс Клир", "978-5-011", 22, 5200.0, "Личная эффективность"));
            repo.save(new Book(null, "Думай и богатей", "Наполеон Хилл", "978-5-012", 15, 3900.0, "Психология успеха"));

            System.out.println("--------------------------------------");
            System.out.println("БАЗА ДАННЫХ ASTRA ЗАПОЛНЕНА УСПЕШНО");
            System.out.println("--------------------------------------");
        };
    }
}