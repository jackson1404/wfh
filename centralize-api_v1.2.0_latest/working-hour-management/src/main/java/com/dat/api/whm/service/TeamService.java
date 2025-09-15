package com.dat.api.whm.service;

import com.dat.api.whm.model.WhmTeamEntity;
import com.dat.api.whm.repository.WhmTeamRepository;
import common.Constants;
import common.ServiceLog;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
/**
 * TeamService Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */
@Service
@RequiredArgsConstructor
@ConditionalOnBean(name = "whmDataSource")
public class TeamService {

    private final WhmTeamRepository teamRepository;

    @Transactional
    @ServiceLog(serviceName = Constants.WHM_TEAM_SERVICE)
    public void createTeams(Set<String> teamList) {

        AtomicInteger orderCounter = initializeOrderCounter();

        Set<WhmTeamEntity> teamEntities = teamList.stream()
                .map(teamName -> {
                    WhmTeamEntity existing = teamRepository.findTeamNameByTeamFullName(teamName);
                    if (existing != null ) {
                        updateExisting(existing);
                        return existing;
                    } else {
                        return WhmTeamEntity.builder()
                                .teamName(generateTeamName(teamName))
                                .teamFullName(teamName)
                                .orderNum(orderCounter.incrementAndGet())
                                .delDiv(false)
                                .build();
                    }
                })
                .collect(Collectors.toSet());
        saveAll(teamEntities);
    }

    private void saveAll(Set<WhmTeamEntity> teamEntities) {
        teamRepository.saveAll(teamEntities);
        teamRepository.flush();
    }

    private AtomicInteger initializeOrderCounter(){
        Integer initialTopOrderNo = teamRepository.findTopByOrderNoDesc();
        return new AtomicInteger(initialTopOrderNo != null ? initialTopOrderNo : 0);
    }

    private void updateExisting(WhmTeamEntity existing){
        existing.setTeamName(existing.getTeamName());
        existing.setDelDiv(existing.getDelDiv());
        existing.setOrderNum(existing.getOrderNum());
        existing.setTeamFullName(existing.getTeamFullName());
    }

    private String generateTeamName(String teamFullName) {
        String[] words = teamFullName.trim().split("\\s+");
        if (words.length <= 2) {
            return teamFullName;
        }
        StringBuilder acronym = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                acronym.append(Character.toUpperCase(word.charAt(0)));
            }
        }
        return acronym.toString();
    }

}