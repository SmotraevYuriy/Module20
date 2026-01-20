package module20.service;

import module20.model.SocialNetwork;
import module20.repository.PersonRepository;
import module20.repository.SocialNetworkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SocialNetworkServiceImpl implements SocialNetworkService {

    @Autowired
    private SocialNetworkRepository socialNetworkRepository;

    @Override
    public void createSocialNetwork(SocialNetwork socialNetwork) {
        socialNetworkRepository.save(socialNetwork);
    }

    @Override
    public boolean deleteSocialNetwork(Long id) {
        return socialNetworkRepository.delete(id);
    }

    @Override
    public SocialNetwork getSocialNetwork(Long id) {
        return socialNetworkRepository.get(id);
    }
}
