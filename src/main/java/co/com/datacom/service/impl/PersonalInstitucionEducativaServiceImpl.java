package co.com.datacom.service.impl;

import co.com.datacom.entity.PersonalInstitucionEducativa;
import co.com.datacom.repository.PersonalInstitucionEducacionRepository;
import co.com.datacom.service.PersonalInstitucionEducativaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonalInstitucionEducativaServiceImpl implements PersonalInstitucionEducativaService {

   @Autowired
   private PersonalInstitucionEducacionRepository personalInstitucionEducacionRepository;

    @Override
    public Long guardar(PersonalInstitucionEducativa personalInstitucionEducativa) throws Exception {
        return personalInstitucionEducacionRepository.save(personalInstitucionEducativa).getId();
    }

    @Override
    public List<PersonalInstitucionEducativa> listar() throws Exception {
        return personalInstitucionEducacionRepository.findAll();
    }

    @Override
    public Optional<PersonalInstitucionEducativa> listarPorId(Long id) throws Exception {
        return personalInstitucionEducacionRepository.findById(id);
    }

	@Override
	public List<PersonalInstitucionEducativa> listarPorIdInstitucion(Long institucionID) {
		return personalInstitucionEducacionRepository.findByInstitucion_Id(institucionID);
	}

	@Override
	public void eliminarPorId(Long id) {
		personalInstitucionEducacionRepository.deleteById(id);		
	}
}
