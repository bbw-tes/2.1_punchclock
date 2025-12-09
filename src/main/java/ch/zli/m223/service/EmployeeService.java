package ch.zli.m223.service;

import ch.zli.m223.dto.EmployeeDTO;
import ch.zli.m223.mapper.EmployeeMapper;
import ch.zli.m223.model.Employee;
import ch.zli.m223.repository.EmployeeRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class EmployeeService {

    @Inject
    EmployeeRepository employeeRepository;

    public List<EmployeeDTO> findAll() {
        return employeeRepository.listAll()
                                 .stream()
                                 .map(EmployeeMapper::toDTO)
                                 .collect(Collectors.toList());
    }

    public EmployeeDTO findById(Long id) {
        Employee employee = employeeRepository.findById(id);
        return employee != null ? EmployeeMapper.toDTO(employee) : null;
    }

    @Transactional
    public EmployeeDTO createEmployee(EmployeeDTO dto) {
        Employee employee = EmployeeMapper.toEntity(dto);
        employeeRepository.persist(employee);
        return EmployeeMapper.toDTO(employee);
    }
}

