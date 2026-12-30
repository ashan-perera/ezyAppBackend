package lk.jobs.service.impl;

import lk.jobs.DB.JDBC_LIFE;
import lk.jobs.dto.response.PlanResponse;
import lk.jobs.dto.response.PolicyDetailsResponse;
import lk.jobs.dto.response.PolicyPaymentResponse;
import lk.jobs.service.PlanDetailsService;
import lk.jobs.service.PolicyDetailsService;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

@Service
public class PlanDetailsServiceImpl implements PlanDetailsService {


    @Override
    public List<PlanResponse> getDetails() {
        try {
            List<PlanResponse> planResponse = new ArrayList<>();
            Connection co = jdbc_per.con();
            Statement st = co.createStatement();
            ResultSet re = st.executeQuery("select PLN_DESC,PLN_CODE from  il_m_plan");
            while(re.next()){
                PlanResponse planResponsenew =new PlanResponse();

                planResponsenew.setPlnCode(re.getInt("PLN_CODE"));
                planResponsenew.setPlnDesc(re.getString("PLN_DESC"));

                planResponse.add(planResponsenew);
            }
            re.close();
            st.close();
            co.close();
            return planResponse;
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
}
