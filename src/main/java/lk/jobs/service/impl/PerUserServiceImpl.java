//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package lk.jobs.service.impl;

import java.io.File;
import java.util.List;
import java.util.stream.Collectors;
import lk.jobs.dto.request.PerUserRequest;
import lk.jobs.dto.request.PerUserUpdateRequest;
import lk.jobs.dto.response.PerUserResponse;
import lk.jobs.entity.PerUser;
import lk.jobs.repository.PerUserRepository;
import lk.jobs.service.PerUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PerUserServiceImpl implements PerUserService {
    @Autowired
    private PerUserRepository perUserRepository;

    public PerUserServiceImpl() {
    }

    @Transactional
    public PerUserResponse save(PerUserRequest request) {
        PerUser perUser = new PerUser();
        perUser.setBucode(request.getBucode());
        perUser.setPercode(request.getPercode());
        perUser.setName(request.getName().replace("'", ""));
        perUser.setSoflevelcode(request.getSoflevelcode());
        perUser.setSotdesc(request.getSotdesc());
        perUser.setBranch(request.getBranch());
        perUser.setContactno(request.getContactno());
        perUser.setOverrider(request.getOverrider());
        perUser.setAddress(request.getAddress().replace("'", ""));
        perUser.setBrId(request.getBrId());
        perUser.setRegonid(request.getRegonid());
        perUser.setZoneid(request.getZoneid());
        perUser.setPw(MD5.cryptWithMD5(request.getPw()));
       // perUser.setStatus(request.getStatus());
        PerUser save = (PerUser)this.perUserRepository.save(perUser);
        return convert(save);
    }

    @Transactional
    public PerUserResponse update(PerUserUpdateRequest request) {
        PerUser perUser = perUserRepository.findById(request.getId()).orElse(null);
        if (perUser == null) {
            return null;
        } else {
            perUser.setId(request.getId());
            perUser.setId(request.getId());
            perUser.setBucode(request.getBucode());
            perUser.setPercode(request.getPercode());
            perUser.setName(request.getName().replace("'", ""));
            perUser.setSoflevelcode(request.getSoflevelcode());
            perUser.setSotdesc(request.getSotdesc());
            perUser.setBranch(request.getBranch());
            perUser.setContactno(request.getContactno());
            perUser.setOverrider(request.getOverrider());
            perUser.setAddress(request.getAddress().replace("'", ""));
            perUser.setBrId(request.getBrId());
            perUser.setRegonid(request.getRegonid());
            perUser.setZoneid(request.getZoneid());
            perUser.setPw(MD5.cryptWithMD5(request.getPw()));
           // perUser.setStatus(request.getStatus());
            PerUser updated = (PerUser)this.perUserRepository.save(perUser);
            return convert(updated);
        }
    }

    public PerUserResponse getById(Integer id) {
        return perUserRepository.findById(id).map(PerUserServiceImpl::convert).orElse(null);
    }

    public List<PerUserResponse> getAll() {
        return (List)this.perUserRepository.findAll().stream().map(PerUserServiceImpl::convert).collect(Collectors.toList());


    }

    public PerUserResponse findByPercodeAndPw(String username, String password) {
        PerUserResponse typeResponse = new PerUserResponse();
        PerUser cc = this.perUserRepository.findByPercodeAndPw(username.toUpperCase(), MD5.cryptWithMD5(password));
        System.out.println("FDFDF"+cc.getStatus());
        if (cc == null||cc.getStatus().toString().equals("INACTIVE")) {
            return null;
        } else {
            typeResponse.setId(cc.getId());
            typeResponse.setBucode(cc.getBucode());
            typeResponse.setPercode(cc.getPercode());
            typeResponse.setName(cc.getName());
            typeResponse.setSoflevelcode(cc.getSoflevelcode());
            typeResponse.setSotdesc(cc.getSotdesc());
            typeResponse.setBranch(cc.getBranch());
            typeResponse.setContactno(cc.getContactno());
            typeResponse.setOverrider(cc.getOverrider());
            typeResponse.setAddress(cc.getAddress());
            typeResponse.setBranch(cc.getBranch());
            typeResponse.setBrId(cc.getBrId());
            typeResponse.setRegonid(cc.getRegonid());
            typeResponse.setZoneid(cc.getZoneid());
         //   typeResponse.setStatus(cc.getStatus());
            return typeResponse;
        }
    }

    private static PerUserResponse convert(PerUser perUser) {
        PerUserResponse typeResponse = new PerUserResponse();
        typeResponse.setId(perUser.getId());
        typeResponse.setBucode(perUser.getBucode());
        typeResponse.setPercode(perUser.getPercode());
        typeResponse.setName(perUser.getName());
        typeResponse.setSoflevelcode(perUser.getSoflevelcode());
        typeResponse.setSotdesc(perUser.getSotdesc());
        typeResponse.setBranch(perUser.getBranch());
        typeResponse.setContactno(perUser.getContactno());
        typeResponse.setOverrider(perUser.getOverrider());
        typeResponse.setAddress(perUser.getAddress());
        typeResponse.setBrId(perUser.getBrId());
        typeResponse.setRegonid(perUser.getRegonid());
        typeResponse.setZoneid(perUser.getZoneid());
        typeResponse.setPw(perUser.getPw());
       // typeResponse.setStatus(perUser.getStatus());
        typeResponse.setId(perUser.getId());
        return typeResponse;
    }


    public File versionUpdateAssApp() {
        String apkFileName = "perspective.apk";
        String filePath = System.getProperty("user.home") + "/LIFE_PERSPECTIVE_APP/" + apkFileName;
        File apkFile = new File(filePath);

        if (apkFile.exists()) {
            return apkFile;
        } else {
            System.out.println("APK file not found at path: " + filePath);
            return null;
        }
    }


}
