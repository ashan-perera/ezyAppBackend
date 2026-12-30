package lk.jobs.service.impl;

import lk.jobs.DB.JDBC_LIFE;
import lk.jobs.dto.response.*;
import lk.jobs.service.PolicyDetailsService;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

@Service
public class PolicyDetailsServiceImpl implements PolicyDetailsService {


    @Override
    public PolicyDetailsResponse getDetails(String policyNo) {
        try {
            PolicyDetailsResponse policyDetailsResponse = new PolicyDetailsResponse();
            Connection co = JDBC_LIFE.con();
            Statement st = co.createStatement();
            ResultSet re = st.executeQuery("SELECT K.LOC_NAME,P.POL_NUMBER,C.CLN_INITIALS || ' ' || C.CLN_LAST_NAME AS CLIENT_NAME,A.ADC_location_no || ' ' || A.ADC_location_name || ' ' || A.ADC_street || ' ' || A.ADC_CITY AS CLIENT_ADDRESS,A.ADC_MOBILE,(select TTL_DESC from il_r_title t where C.CLN_TTL_CODE=ttl_code) as Title,I.CLI_ID_VALUE,M.PLN_DESC,S.POS_DESC POL_STATUS\n" +
                    "                    FROM           LIFE.IL_M_POLICY P left join \n" +
                    "                                        LIFE.IL_M_CLIENT C on  P.POL_CLN_ID = C.CLN_ID left join \n" +
                    "                                        LIFE.IL_R_SALES_LOCATION K on  P.POL_LOC_SEQ = K.LOC_SEQ left join \n" +
                    "                                        LIFE.IL_R_CLIENT_CONTACT A on P.POL_CLN_ID = A.ADC_CLN_ID left join \n" +
                    "                                        LIFE.IL_R_CLIENT_ID I  on P.POL_CLN_ID=I.CLI_CLN_PERSON_ID left join \n" +
                    "                                        LIFE.il_m_plan M on P.POL_PLN_SEQ=M.PLN_CODE left join \n" +
                    "                                        LIFE.IL_R_POLICY_STATUS S on P.POL_POS_CODE=S.POS_CODE\n" +
                    "                                        WHERE  P.POL_NUMBER ='" + policyNo + "'");
            if (re.next()) {

                policyDetailsResponse.setPolicyNo(re.getString("POL_NUMBER"));
                policyDetailsResponse.setCusName(re.getString("CLIENT_NAME"));
                policyDetailsResponse.setCusAddress(re.getString("CLIENT_ADDRESS"));
                policyDetailsResponse.setNic(re.getString("CLI_ID_VALUE"));
                policyDetailsResponse.setLocation(re.getString("LOC_NAME"));
                String phoneNumber = "-";
                String onlyNumbersmobile = "";
                try {
                    phoneNumber = re.getString("ADC_MOBILE") == null ? "--" : re.getString("ADC_MOBILE");
                    onlyNumbersmobile = phoneNumber.replaceAll("[^0-9]", "");
                } catch (NullPointerException e) {
                    e.printStackTrace();
                }
                policyDetailsResponse.setMobileNo(onlyNumbersmobile);
                policyDetailsResponse.setCoverType(re.getString("PLN_DESC"));
                policyDetailsResponse.setPolStatus(re.getString("POL_STATUS"));
                policyDetailsResponse.setTitle(re.getString("Title"));
                List<PolicyPaymentResponse> policyPaymentResponseList = new ArrayList<>();
                Statement st1 = co.createStatement();
                ResultSet re1 = st1.executeQuery("select RCV_PREMIUM_NO,(select RET_DESC from life.il_R_receivable_type t where r.RCV_RET_CODE=t.RET_CODE) Type,\n" +
                        " RCV_AMOUNT,RCV_DUE_DATE,RCV_PAID_DATE,RCV_RECEIPT_NO,(select RST_DESC from life.il_r_prem_receive_stat s where RST_CODE=RCV_STATUS) Status from life.il_t_prm_receivable r,\n" +
                        "life.il_m_policy p\n" +
                        " where POL_SEQ= RCV_POL_SEQ\n" +
                        "\n" +
                        "and POL_NUMBER='" + policyNo + "'\n" +
                        "order by RCV_PREMIUM_NO");
                List<String> mails = new ArrayList();
                while (re1.next()) {
                    PolicyPaymentResponse policyPaymentResponse = new PolicyPaymentResponse();
                    policyPaymentResponse.setType(re1.getString("TYPE"));
                    policyPaymentResponse.setPayment(re1.getDouble("RCV_AMOUNT"));
                    policyPaymentResponse.setDueDate(re1.getString("RCV_DUE_DATE"));
                    policyPaymentResponse.setPaidDate(re1.getString("RCV_PAID_DATE"));
                    policyPaymentResponse.setReceiptNo(re1.getString("RCV_RECEIPT_NO"));
                    policyPaymentResponse.setStatus(re1.getString("STATUS"));
                    policyPaymentResponseList.add(policyPaymentResponse);
                    if (re1.getString("STATUS").equals("Pending")) {
                        mails.add(re1.getString("RCV_DUE_DATE"));
                    }

                }
                if (mails.isEmpty()) {
                    policyDetailsResponse.setMaxduedate("-");

                } else {
                    policyDetailsResponse.setMaxduedate(mails.get(0));
                }
                // System.out.println("vvvv"+mails);
                // policyDetailsResponse.setMaxduedate("-");

                policyDetailsResponse.setPolicyPaymentResponses(policyPaymentResponseList);
                re1.close();
                st1.close();
            }
            re.close();
            st.close();
            co.close();
            return policyDetailsResponse;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

    }

    @Override
    public List<SalesOfficerResponse> getDigitalDetails() {
        try {
            List<SalesOfficerResponse> SalesOfficerResponses = new ArrayList<>();
            Connection co = JDBC_LIFE.con();
            Statement st = co.createStatement();
            ResultSet re = st.executeQuery(
                    "SELECT b.SOF_SAP_ID AS Per_Code, " +
                            "       b.sof_id AS Person_ID, " +
                            "       bl_il_m_sales_person.fn_get_sap_name(a.sap_id) AS Name, " +
                            "       b.sof_sot_code, " +
                            "       d1.SOT_DESC, " +
                            "       c.LOC_CODE, " +
                            "       c.loc_name AS Branch, " +
                            "       SAC_LOCATION_NO || ' ' || SAC_LOCATION_NAME || ' ' || SAC_STREET || ' ' || SAC_CITY AS \"Address\", " +
                            "       SAC_MOBILE, " +
                            "       e.ovr_ovrrider_id AS Overrider_ID, " +
                            "       f.sof_sap_id AS Overrider_Per_Code, " +
                            "       bl_il_m_sales_person.fn_get_sap_name(f.sof_sap_ID) AS Over_Name " +
                            "FROM   il_m_sales_person a, " +
                            "       il_m_sales_officer b, " +
                            "       il_r_sales_location c, " +
                            "       il_r_sales_contact d, " +
                            "       il_r_so_type d1, " +
                            "       il_m_overrider e, " +
                            "       il_m_sales_officer f " +
                            "WHERE  a.sap_id = b.sof_sap_id " +
                            "  AND  b.sof_sot_code = d1.sot_code " +
                            "  AND  b.sof_sos_code = 'A' " +
                            "  AND  b.sof_id = e.ovr_sof_id(+) " +
                            "  AND  a.sap_id = d.sac_sap_id " +
                            "  AND (e.ovr_valid_stop(+) IS NULL OR e.ovr_valid_stop(+) >= SYSDATE) " +
                            "  AND (b.SOF_VALID_STOP IS NULL OR b.SOF_VALID_STOP >= SYSDATE) " +
                            "  AND  e.ovr_ovrrider_id = f.sof_id(+) " +
                            "  AND  d.SAC_CTT_CODE = 'C' " +
                            "  AND  d.SAC_MOBILE IS NOT NULL " +
                            "  AND  b.sof_loc_seq = c.loc_seq " +
                            "  AND SAC_MOBILE LIKE '07%' " +
                            //"  AND a.sap_id='55526' " +  // optional filter
                            "  AND LENGTH(REGEXP_REPLACE(SAC_MOBILE, '\\W', '')) = 10 " +
                            "  AND b.sof_sot_code >= 71 " +
                            "ORDER BY b.sof_id ASC"
            );
            while (re.next()) {
                SalesOfficerResponse salesOfficerResponse = new SalesOfficerResponse();

                salesOfficerResponse.setPerCode(re.getString("Per_Code"));
                salesOfficerResponse.setPersonId(re.getString("Person_ID"));
                salesOfficerResponse.setName(re.getString("Name"));
                salesOfficerResponse.setSofSotCode(re.getString("sof_sot_code"));
                salesOfficerResponse.setSotDesc(re.getString("SOT_DESC"));
                salesOfficerResponse.setLocCode(re.getString("LOC_CODE"));
                salesOfficerResponse.setBranch(re.getString("Branch"));
                salesOfficerResponse.setAddress(re.getString("Address"));
                salesOfficerResponse.setSacMobile(re.getString("SAC_MOBILE"));
                salesOfficerResponse.setOveriderId(re.getString("Overrider_ID"));
                salesOfficerResponse.setOveriderPerCode(re.getString("Overrider_Per_Code"));
                salesOfficerResponse.setOverName(re.getString("Over_Name"));

                SalesOfficerResponses.add(salesOfficerResponse);
            }
            re.close();
            st.close();
            co.close();
            return SalesOfficerResponses;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

    }


    @Override
    public List<nonSaleOfficerResponse> getDigitalNonSaleDetails() {
        try {
            List<nonSaleOfficerResponse> nonSaleOfficerResponses = new ArrayList<>();
            Connection co = JDBC_LIFE.con();
            Statement st = co.createStatement();
            ResultSet re = st.executeQuery(
                    "select SFC_CODE as Percode,(SFC_INITIALS || ' '||SFC_FIRST_NAME || ' ' || SFC_SURNAME) as full_name,\n" +
                            "SFC_EMAIL1 as Email,SFC_PERMNT_ADD as address,SFC_BRN_CODE,SFC_CORSPND_PHONE as contactNo,\n" +
                            "SFC_USERNAME,ST.STY_TYPE_DESC from sm_m_sales_force sm,sm_r_sales_type st where sm.SFC_TYPE=st.STY_TYPE_CODE and SFC_ACTIVE='Y'");

            while (re.next()) {
                nonSaleOfficerResponse nonSaleOfficerRespons = new nonSaleOfficerResponse();
                nonSaleOfficerRespons.setPerCode(re.getString("Percode"));
                nonSaleOfficerRespons.setName(re.getString("full_name"));
                nonSaleOfficerRespons.setEmail(re.getString("Email"));
                nonSaleOfficerRespons.setAddress(re.getString("address"));
                nonSaleOfficerRespons.setBranchCode(re.getString("SFC_BRN_CODE"));
                nonSaleOfficerRespons.setContactNumber(re.getString("contactNo"));
                nonSaleOfficerRespons.setBuCode(re.getString("SFC_BRN_CODE"));

                nonSaleOfficerRespons.setDesignation(re.getString("STY_TYPE_DESC"));

                nonSaleOfficerResponses.add(nonSaleOfficerRespons);


            }

            return nonSaleOfficerResponses;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}