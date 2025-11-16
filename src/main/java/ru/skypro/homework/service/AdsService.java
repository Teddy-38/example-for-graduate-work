package example.src.main.java.ru.skypro.homework.service;

import example.src.main.java.ru.skypro.homework.mapper.AdMapper;
import example.src.main.java.ru.skypro.homework.model.AdEntity;
import example.src.main.java.ru.skypro.homework.model.UserEntity;
import example.src.main.java.ru.skypro.homework.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional
public class AdsService {

    private final AdsRepository adsRepository;
    private final UserRepository userRepository;
    private final AdMapper adMapper;

    public AdsService(AdsRepository adsRepository, UserRepository userRepository, AdMapper adMapper) {
        this.adsRepository = adsRepository;
        this.userRepository = userRepository;
        this.adMapper = adMapper;
    }

    public AdDTO addAd(CreateOrUpdateAdDTO createAdDTO, Authentication authentication) {
        UserEntity author = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        AdEntity adEntity = adMapper.toEntity(createAdDTO);
        adEntity.setAuthor(author);

        AdEntity savedAd = adsRepository.save(adEntity);

        return adMapper.toDto(savedAd);
    }
    @PreAuthorize("@adsRepository.findById(#adId).get().author.email == authentication.principal.username or hasRole('ADMIN')")
    public AdDTO updateAd(Integer adId, CreateOrUpdateAdDTO updateAdDTO) {
        AdEntity adEntity = adsRepository.findById(adId)
                .orElseThrow(() -> new AdNotFoundException("Ad not found"));

        adEntity.setTitle(updateAdDTO.getTitle());
        adEntity.setPrice(updateAdDTO.getPrice());
        adEntity.setDescription(updateAdDTO.getDescription());

        AdEntity updatedAd = adsRepository.save(adEntity);

        return adMapper.toDto(updatedAd);}
}