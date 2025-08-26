package ar.utn.ba.ddsi.proservices.converters;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.time.DayOfWeek;

@Converter(autoApply = true)
public class DiaDeLaSemanaAttributeConverter implements AttributeConverter<DayOfWeek, String> {

    @Override
    public String convertToDatabaseColumn(DayOfWeek dayOfWeek) {
        String dia;
        switch (dayOfWeek) {
            case MONDAY -> dia = "LUNES";
            case TUESDAY -> dia = "MARTES";
            case WEDNESDAY -> dia = "MIERCOLES";
            case THURSDAY -> dia = "JUEVES";
            case FRIDAY -> dia = "VIERNES";
            case SATURDAY -> dia = "SABADO";
            case SUNDAY -> dia = "DOMINGO";
            default -> throw new IllegalArgumentException("Día de la semana no válido: " + dayOfWeek);
        }

        return dia;
    }

    @Override
    public DayOfWeek convertToEntityAttribute(String s) {
        if (s == null || s.isEmpty()) {
            return null;
        }

        DayOfWeek dia;
        switch (s) {
            case "LUNES" ->dia = DayOfWeek.MONDAY;
            case "MARTES" ->dia = DayOfWeek.TUESDAY;
            case "MIERCOLES" ->dia = DayOfWeek.WEDNESDAY;
            case "JUEVES" ->dia = DayOfWeek.THURSDAY;
            case "VIERNES" ->dia = DayOfWeek.FRIDAY;
            case "SABADO" ->dia = DayOfWeek.SATURDAY;
            case "DOMINGO" ->dia = DayOfWeek.SUNDAY;
            default -> throw new IllegalArgumentException("Día de la semana no válido en la base de datos: " + s);

        }
        return dia;
    }
}
