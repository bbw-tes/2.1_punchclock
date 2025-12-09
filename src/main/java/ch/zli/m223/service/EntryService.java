package ch.zli.m223.service;

import ch.zli.m223.dto.EntryDTO;
import ch.zli.m223.mapper.EntryMapper;
import ch.zli.m223.model.Entry;
import ch.zli.m223.model.Employee;
import ch.zli.m223.repository.EntryRepository;
import ch.zli.m223.repository.EmployeeRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class EntryService {

    @Inject
    EntryRepository entryRepository;

    @Inject
    EmployeeRepository employeeRepository;

    public List<EntryDTO> findAll() {
        return entryRepository.listAll()
                              .stream()
                              .map(EntryMapper::toDTO)
                              .collect(Collectors.toList());
    }

    public EntryDTO findById(Long id) {
        Entry entry = entryRepository.findById(id);
        return entry != null ? EntryMapper.toDTO(entry) : null;
    }

    @Transactional
    public EntryDTO createEntry(EntryDTO dto) {
        Employee employee = employeeRepository.findById(dto.getEmployeeId());
        if (employee == null) {
            throw new IllegalArgumentException("Employee not found");
        }
        Entry entry = EntryMapper.toEntity(dto, employee);
        entryRepository.persist(entry);
        return EntryMapper.toDTO(entry);
    }

    @Transactional
    public EntryDTO updateEntry(Long id, EntryDTO dto) {
        Entry entry = entryRepository.findById(id);
        if (entry == null) {
            throw new IllegalArgumentException("Entry not found");
        }
        entry.setCheckIn(dto.getCheckIn());
        entry.setCheckOut(dto.getCheckOut());

        if (dto.getEmployeeId() != null) {
            Employee employee = employeeRepository.findById(dto.getEmployeeId());
            if (employee == null) {
                throw new IllegalArgumentException("Employee not found");
            }
            entry.setEmployee(employee);
        }

        return EntryMapper.toDTO(entry);
    }

    @Transactional
    public boolean deleteEntry(Long id) {
        return entryRepository.deleteById(id);
    }
}
