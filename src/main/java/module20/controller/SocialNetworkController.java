package module20.controller;

import module20.model.SocialNetwork;
import module20.service.SocialNetworkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/socialnetwork")
public class SocialNetworkController {


    @Autowired
    private SocialNetworkService socialNetworkService;

    @PostMapping()
    public ResponseEntity<SocialNetwork> saveSocialNetwork(@RequestBody SocialNetwork socialNetwork) {
        socialNetworkService.createSocialNetwork(socialNetwork);
        return new ResponseEntity<>(socialNetwork, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SocialNetwork> getAccount(@PathVariable Long id) {
        SocialNetwork socialNetwork = socialNetworkService.getSocialNetwork(id);

        if (socialNetwork != null) {
            return new ResponseEntity<>(socialNetwork, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSocialNetwork(@PathVariable Long id) {
        boolean isDeleted = socialNetworkService.deleteSocialNetwork(id);

        if (isDeleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


}
