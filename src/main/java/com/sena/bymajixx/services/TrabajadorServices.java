git branch
package com.sena.bymajixx.services;

import java.util.List;

import com.sena.bymajixx.dto.TrabajadorDto;
import com.sena.bymajixx.dto.TrabajadorDtoRespose;

public interface TrabajadorServices {
// registro 
TrabajadorDtoRespose guardar (TrabajadorDto trabajadorDto);

//listar
List<TrabajadorDtoRespose> Listartodos();

//consulta por id 
TrabajadorDtoRespose buscarPorId(Long id);

//actualizar trabajador 
TrabajadorDtoRespose actualizar(Long id, TrabajadorDto trabajadorDto);


//eliminar
TrabajadorDtoRespose eliminar (Long id);


}
