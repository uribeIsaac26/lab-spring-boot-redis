package com.example.lab_spring_boot_redis.service;

import com.example.lab_spring_boot_redis.dto.UserDtoRequest;
import com.example.lab_spring_boot_redis.entity.User;
import com.example.lab_spring_boot_redis.mapper.UserMapper;
import com.example.lab_spring_boot_redis.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final RedisTemplate<String, Object> redisTemplate;
    private final UserAsyncService userAsyncService;

    public List<User> findAll(){
        return userRepository.findAll();
    }

    //1. Estrategia: Cache-Aside (Lectura) - Caché a un lado o Carga perezosa
    //Si no está en caché, ve a la DB y guárdalo
    @Cacheable(value = "usuarios", key = "#id")
    public User findById(Integer id){
        System.out.println("Simulando retraso");
        simularRetraso();
        return userRepository.findById(id).orElseThrow();
    }


    //2. Estrategia: Write-Through (Escritura Crítica) - Escritura simultánea o A través de
    //Aquí, cada vez que creas o actualizas un usuario, lo guardas al mismo tiempo en la DB y en Redis.
    @CachePut(value = "usuarios", key = "#result.id")
    public User create(UserDtoRequest user){
        System.out.println("Guardando en la db y actualizando en cache");
        return userRepository.save(userMapper.toEntity(user));
    }

    //3. Write-Behind / Write-Back (El que intentabas con @Async) - Escritura diferida o Posterior
    //La app escribe solo en Redis y le dice al usuario "¡Listo!". Por debajo (asíncronamente),
    // un proceso guarda ese dato en la DB segundos después.
    public void createFast(UserDtoRequest request){
        redisTemplate.opsForValue().set("usuario:temp" + request.getId(), request);

        userAsyncService.persisDBAsync(request);
        System.out.println("Respuesta enviada al cliente (la DB se actualizará luego)");

    }

    //Estados o eventos
    //Cache Hit (Acierto):
    // Es el escenario ideal. Tu código pregunta a Redis y Redis responde. Velocidad: < 5ms.

    //Cache Miss (Fallo):
    // Es el "costo" de usar caché. Tu código pierde tiempo preguntando a Redis, no encuentra nada,
    // y luego tiene que ir a la base de datos. Velocidad: Tiempo de DB + Tiempo de Redis perdido.

    //Stale Data (El estado de la información)
    //Esto describe la calidad de tus datos.
    //Ocurre cuando el dato en la base de datos cambia (ej. el usuario actualizó su apellido),
    // pero en Redis sigue guardado el nombre viejo.

    //3. Eviction (El evento de limpieza)
    //Esto es una acción automática de Redis por falta de recursos.
    //Redis tiene un límite de memoria (ej. 200MB). Cuando llega al límite, no puede simplemente dejar de funcionar.
    //Desalojo/Expulsión: Redis mira todas las llaves y, según una regla (como la de "el que menos se ha usado"),
    // borra una para dejar espacio al nuevo dato que quieres guardar.

    private void simularRetraso(){
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }


}
