package module20.service;

import module20.model.SocialNetwork;

public interface SocialNetworkService {

    void createSocialNetwork(SocialNetwork socialNetwork);
    boolean deleteSocialNetwork(Long id);
    SocialNetwork getSocialNetwork(Long id);
}
