package org.example.backend2.repository.sql.mapper;

import org.example.backend2.domain.Site;
import org.example.backend2.repository.sql.entity.SiteEntity;
import org.example.backend2.repository.sql.mapper.CityMapper;

public class SiteMapper {

    public static Site toDomain(SiteEntity e) {
        if (e == null) return null;

        Site s = new Site();
        s.setId(String.valueOf(e.getId()));
        s.setName(e.getName());
        s.setAddress(e.getAddress());
        s.setPostalCode(e.getPostalCode());
        s.setCity(
                CityMapper.toDomain(e.getCity())
        );
        return s;
    }

    public static SiteEntity toEntity(Site site) {
        if (site == null) return null;

        SiteEntity e = new SiteEntity();

        if (site.getId() != null && !site.getId().isBlank()) {
            e.setId(Long.valueOf(site.getId()));
        }

        e.setName(site.getName());
        e.setAddress(site.getAddress());
        e.setPostalCode(site.getPostalCode());

        return e;
    }

}
