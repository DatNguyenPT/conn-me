package com.datnguyen.erp.Service;

import com.datnguyen.erp.DTO.CreateLink;
import com.datnguyen.erp.Entity.Link;
import com.datnguyen.erp.Repository.LinkRepositoryInterface;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class LinkService {

    private final LinkRepositoryInterface linkRepository;

    public List<Link> getAllLink() {
        return linkRepository.findAll();
    }

    public Optional<Link> getLinkByEmail(String email) {
        return linkRepository.findByEmail(email);
    }

    public boolean addLink(CreateLink createLink) {
        if (linkRepository.existsByEmail(createLink.getEmail())) {
            return false;
        }
        Link newLink = new Link();
        newLink.setEmail(createLink.getEmail());
        newLink.setFacebook(createLink.getFacebookLink());
        newLink.setInstagram(createLink.getInstagramLink());
        linkRepository.save(newLink);
        return true;
    }

    public boolean removeLinkByEmail(String email) {
        if (!linkRepository.existsByEmail(email)) {
            return false;
        }
        try {
            linkRepository.removeLinkByEmail(email);
            return true;
        }catch (Exception e){
            return false;
        }
    }

}

