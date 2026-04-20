package ru.netology.web;

import com.github.javafaker.Faker;
import lombok.Value;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Random;

public class DataGenerator {
    private DataGenerator() {
    }

    public static String generateDate(int shift) {
        // объявляем переменную date c использованием класс LocalDate, получаем текущую дату и прибавляем нужное кол-во дней
        return LocalDate.now().plusDays(shift).format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }


    public static String generateCity() {
        // объявляем переменную city с помощью Faker и класса Random
        String[] cities = new String[]{
                "Абакан", "Анадырь", "Архангельск", "Астрахань", "Барнаул", "Белгород",
                "Биробиджан", "Благовещенск", "Брянск", "Великий Новгород", "Владивосток", "Владикавказ", "Владимир",
                "Волгоград", "Вологда", "Воронеж", "Геническ", "Горно-Алтайск", "Грозный", "Донецк", "Екатеринбург",
                "Иваново", "Ижевск", "Иркутск", "Йошкар-Ола", "Казань", "Калининград", "Калуга", "Кемерово", "Киров",
                "Кострома", "Краснодар", "Красноярск", "Курган", "Курск", "Кызыл", "Липецк", "Луганск", "Магадан",
                "Магас", "Майкоп", "Махачкала", "Мелитополь", "Москва", "Мурманск", "Нальчик", "Нарьян-Мар",
                "Нижний Новгород", "Новосибирск", "Омск", "Орел", "Оренбург", "Пенза", "Пермь", "Петрозаводск",
                "Петропавловск-Камчатский", "Псков", "Ростов-на-Дону", "Рязань", "Салехард", "Самара",
                "Санкт-Петербург", "Саранск", "Саратов", "Севастополь", "Симферополь", "Смоленск", "Ставрополь",
                "Сыктывкар", "Тамбов", "Тверь", "Томск", "Тула", "Тюмень", "Улан-Удэ", "Ульяновск", "Уфа", "Хабаровск",
                "Ханты-Мансийск", "Чебоксары", "Челябинск", "Черкесск", "Чита", "Элиста", "Южно-Сахалинск", "Якутск",
                "Ярославль"
        };
        // выбор случайного города из массива валидных городов
        return cities[new Random().nextInt(cities.length)];
    }

    public static String generateName(Faker faker) {
        // объявляем переменную name с помощью Faker, генерация ФИ
        return (faker.name().lastName() + " " + faker.name().firstName())
                .replace("ё", "е")
                .replace("Ё", "Е");
    }

    public static String generatePhone(Faker faker) {
        // объявляем переменную phone с помощью Faker, генерация номера телефона
        return faker.phoneNumber().cellPhone();
    }

    @Value
    public static class UserInfo {
        String city;
        String name;
        String phone;
    }

    public static class Registration {
        private Registration() {
        }

        public static UserInfo generateUser(String locale) {
            // создаем пользователя user с использованием методов generateCity(faker), generateName(faker), generatePhone(faker),
            // создаем объект UserInfo, передавая сгенерированные данные в конструктор (благодаря @Value)
            Faker faker = new Faker(new Locale(locale));
            return new UserInfo(
                    DataGenerator.generateCity(),
                    DataGenerator.generateName(faker),
                    DataGenerator.generatePhone(faker)
            );
        }
    }

}
