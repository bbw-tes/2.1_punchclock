package ch.zli.m223.mapper;

import ch.zli.m223.dto.EntryDTO;
import ch.zli.m223.model.Entry;
import ch.zli.m223.model.Employee;

public class EntryMapper {

    public static EntryDTO toDTO(Entry entry) {
        EntryDTO dto = new EntryDTO();
        dto.setId(entry.getId());
        dto.setCheckIn(entry.getCheckIn());
        dto.setCheckOut(entry.getCheckOut());
        dto.setEmployeeId(entry.getEmployee().getId());
        return dto;
    }

    public static Entry toEntity(EntryDTO dto, Employee employee) {
        Entry entry = new Entry();
        entry.setId(dto.getId());
        entry.setCheckIn(dto.getCheckIn());
        entry.setCheckOut(dto.getCheckOut());
        entry.setEmployee(employee);
        return entry;
    }
}
