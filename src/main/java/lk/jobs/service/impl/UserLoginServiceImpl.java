package lk.jobs.service.impl;


import lk.jobs.dto.response.UserLoginResponse;
import lk.jobs.entity.UserLogin;
import lk.jobs.repository.UserLoginRepository;
import lk.jobs.service.UserLoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserLoginServiceImpl implements UserLoginService {

    @Autowired
    private UserLoginRepository userLoginRepository;




    @Override
    public UserLoginResponse getById(String un, String pw) {


       /* Connection co = null;
        Statement st1 = null;
        try {

               co = jdbclife.con();
                st1 = co.createStatement();
              String sql="select SFC_CODE, USERNAME, FULL_NAME, PASSWORD, SFC_BRN_CODE, SFC_LEVEL, SLC_BRN_DESC, DIVISION, USER_ACTIVE, PASSWORD_CHG_ATTP from user_login where USERNAME='" + un.toUpperCase() + "' and PASSWORD='"+MD5.cryptWithMD5(pw.toUpperCase())+"' ";
               ResultSet r = st1.executeQuery(sql);
               UserLoginResponse unlog=new UserLoginResponse();
               System.out.println(sql);

               if(r.next())
{
    unlog.setSfcCode(r.getString("SFC_CODE"));
    unlog.setUsername(r.getString("USERNAME"));
    unlog.setFullName(r.getString("FULL_NAME"));
    unlog.setPassword(r.getString("PASSWORD"));
    unlog.setSfcBrnCode(r.getString("SFC_BRN_CODE"));
    unlog.setSfcLevel(r.getInt("SFC_LEVEL"));
    unlog.setSlcBrnDesc(r.getString("SLC_BRN_DESC"));
    unlog.setDivision(r.getString("DIVISION"));
    unlog.setUserActive(r.getString("USER_ACTIVE"));
    unlog.setPasswordChgAttp(r.getInt("PASSWORD_CHG_ATTP"));

    return unlog;

}

               else
               {
                   return null;
               }






           } catch (Exception e) {
               e.printStackTrace();
           }
finally{try
           {
             if(st1 != null)
             {
                 st1.close();
             }



            if(co != null)
            {
                co.close();
            }
           }
            catch(Exception e1)
            {
              e1.printStackTrace();
            }
           }
*/
        return null;
    }

    @Override
    public List<UserLoginResponse> getAll() {

        return  userLoginRepository.findAll()
                .stream().map(UserLoginServiceImpl::convert).collect(Collectors.toList());

    }




private static UserLoginResponse convert(UserLogin userLogin){

        UserLoginResponse typeResponse=new UserLoginResponse();
typeResponse.setSfcCode(userLogin.getSfcCode());
typeResponse.setUsername(userLogin.getUsername());
typeResponse.setFullName(userLogin.getFullName());
typeResponse.setPassword(userLogin.getPassword());
typeResponse.setSfcBrnCode(userLogin.getSfcBrnCode());
typeResponse.setSfcLevel(userLogin.getSfcLevel());
typeResponse.setSlcBrnDesc(userLogin.getSlcBrnDesc());
typeResponse.setDivision(userLogin.getDivision());
typeResponse.setUserActive(userLogin.getUserActive());
typeResponse.setPasswordChgAttp(userLogin.getPasswordChgAttp());

        typeResponse.setSfcCode(userLogin.getSfcCode());


return typeResponse;
    }
}