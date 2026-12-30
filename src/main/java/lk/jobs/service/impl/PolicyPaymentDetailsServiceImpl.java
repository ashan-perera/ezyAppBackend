package lk.jobs.service.impl;

import lk.jobs.dto.request.PolicyPaymentDetailsRequest;
import lk.jobs.dto.request.PolicyPaymentDetailsUpdateRequest;
import lk.jobs.dto.response.MaxReciptResponse;
import lk.jobs.dto.response.PolicyDetailsResponse;
import lk.jobs.dto.response.PolicyPaymentDetailsResponse;
import lk.jobs.entity.MsgSend;
import lk.jobs.entity.PolicyPaymentDetails;
import lk.jobs.enums.Deleted;
import lk.jobs.enums.Status;
import lk.jobs.repository.MsgSendRepository;
import lk.jobs.repository.PolicyPaymentDetailsRepository;
import lk.jobs.service.PolicyPaymentDetailsService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.text.DateFormat;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PolicyPaymentDetailsServiceImpl implements PolicyPaymentDetailsService {

    @Autowired
    private PolicyPaymentDetailsRepository policyPaymentDetailsRepository;
    @Autowired
    private PolicyDetailsServiceImpl policyDetailsServiceImpl;
    @Autowired
    MsgSendRepository msgSendRepository;

    @Override
    @Transactional
    public PolicyPaymentDetailsResponse save(PolicyPaymentDetailsRequest request) {
        DateFormat df11 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd");
       try
       {
        PolicyDetailsResponse policyDetailsResponse =  policyDetailsServiceImpl.getDetails(request.getPolicyNo());
       // PolicyPaymentDetails save = new PolicyPaymentDetails();
        PolicyPaymentDetails policyPaymentDetailss= policyPaymentDetailsRepository.findTopByOrderByReceiptNoDesc();

        String reciptno=policyPaymentDetailss.getReceiptNo();
        String noo=reciptno.substring(2,9);
        int nextno=Integer.parseInt(noo)+1;

        String jTextField2getText = new DecimalFormat("0000000").format(nextno);
        String maxid="RN"+jTextField2getText;
        System.out.println("tttt"+reciptno+"substringno"+noo+"nextno"+nextno+"maxid"+maxid);
       // MaxReciptResponse maxReciptResponse=new MaxReciptResponse();
       // maxReciptResponse.setNextReciptNo(maxid);
        Date dt=new Date();
          PolicyPaymentDetails policyPaymentDetails = new PolicyPaymentDetails();
           policyPaymentDetails.setType(request.getType());
           policyPaymentDetails.setPayment(request.getPayment());
           System.out.println("duedate"+policyDetailsResponse.getMaxduedate());
        try {
try{
           if(policyDetailsResponse.getMaxduedate().equals("null"))
           {
               policyPaymentDetails.setDueDate(null);
           }
           else {
               policyPaymentDetails.setDueDate(df1.parse(policyDetailsResponse.getMaxduedate()));
           }

} catch (ParseException e) {
    e.printStackTrace();
}
        } catch (NullPointerException n) {
            n.printStackTrace();
        }

           policyPaymentDetails.setPaidDate(dt);
           policyPaymentDetails.setReceiptNo(maxid);
           policyPaymentDetails.setStatusType(request.getStatusType());
           policyPaymentDetails.setMobile(request.getMobile());
         policyPaymentDetails.setNewMobile(request.getNewMobile());
           policyPaymentDetails.setPolicyNo(request.getPolicyNo().trim());
           policyPaymentDetails.setNic(request.getNic());
           policyPaymentDetails.setCusName(request.getCusName());
           policyPaymentDetails.setCusAddress(request.getCusAddress());
           policyPaymentDetails.setCheckNo(request.getCheckNo());
           policyPaymentDetails.setCheckDate(request.getCheckDate());
           policyPaymentDetails.setBank(request.getBank());
           policyPaymentDetails.setBranch(request.getBranch());
        policyPaymentDetails.setIsDeleted(Deleted.NO);
           policyPaymentDetails.setPaymentType(request.getPaymentType());
        policyPaymentDetails.setStatus(request.getStatus() == null ? Status.ACTIVE : request.getStatus());
        policyPaymentDetails.setCreatedBy(request.getCreatedBy());
        policyPaymentDetails.setCreatedDateTime(new Date());
        policyPaymentDetails.setModifiedBy(request.getModifiedBy());
        policyPaymentDetails.setModifiedDateTime(new Date());
        policyPaymentDetails.setReceiptsCategory(request.getReceiptsCategory());


       PolicyPaymentDetails    save = policyPaymentDetailsRepository.save(policyPaymentDetails);
        String ph_no0 = request.getMobile().toString().trim();
        String ph_no1 = request.getNewMobile().toString().trim();

        List<String> mails = new ArrayList();
        mails.add(ph_no0);
        mails.add(ph_no1);
       // String ph_no = "0704041748";
        DecimalFormat myf=new DecimalFormat("###,###.00");
        String username = request.getCreatedBy();
        String policyNo = request.getPolicyNo();
        String smsType = request.getType();
        String title=" ";
        if(policyDetailsResponse.getTitle().equals("null")||policyDetailsResponse.getTitle()==null)
        {
            title=" ";
        }
        else
        {
            title=policyDetailsResponse.getTitle();
        }
        String text1="Dear "+title+"."+request.getCusName()+" ,";

        String text2 = "A payment of Rs. "+myf.format(request.getPayment())+" received by "+df11.format(dt)+" on your life policy "+policyNo+"."+"Cooplife payment system will be updated in 2 working days and will be notified to your registered mobile number-"+ph_no0+".";
        String text5="We value your feedback! Click the link below to rate us.";
           String text6="https://promo.ci.lk/nps/index.html?branch=life&type=pcm&pn="+policyNo;
        String text3="Thank you";
        String text4="Cooplife";
        String text=text1+"\n\n"+text2+"\n"+text5+"\n"+text6+"\n\n"+text3+"\n"+text4;
        System.out.println(text);
        /////////////////////////////////////////////
        try {

            try {

             if(ph_no0.equals(ph_no1))
             {
                 URL oracle = new URL("http://172.20.10.10:8070/MO?sms=" + URLEncoder.encode(text, "utf-8") + " &phone=" + ph_no1 + " &username=" + username + "&sms_type=" + smsType + "&ref_no=" + policyNo + "");


                 URLConnection yc = oracle.openConnection();
                 BufferedReader in = new BufferedReader(new InputStreamReader(yc.getInputStream()));
                 String inputLine;
                 String getRes = "";
                 while ((inputLine = in.readLine()) != null) {
                     getRes = getRes + inputLine + "\n";
                 }
                 in.close();
                 System.out.println(getRes.trim());
                 //  jTextArea1_no.setText(getRes.trim());
                 //jScrollBar1.setValue(0);
                 if(getRes.trim().startsWith("Sent")) {


                     MsgSend otp = new MsgSend();
                     otp.setEpf(username);
                     otp.setDates(df1.format(dt));
                     otp.setMobile(ph_no1);
                     msgSendRepository.save(otp);

                 } else {
                     // error
                     System.out.println("Not Delivered");
                 }

             }

              else
             {

                for(int i=0;i<mails.size();i++) {
    String ph_no = mails.get(i);
    String ph_nosame = mails.get(1);

    if (ph_no.equals("")) {

    } else
    {


          /// URL oracle = new URL("http://172.20.10.16:8070/MO?sms="+URLEncoder.encode(msg, "utf-8")+" &phone="+list.get(i)+" &username=sdu");
          URL oracle = new URL("http://172.20.10.10:8070/MO?sms=" + URLEncoder.encode(text, "utf-8") + " &phone=" + ph_no + " &username=" + username + "&sms_type=" + smsType + "&ref_no=" + policyNo + "");


          URLConnection yc = oracle.openConnection();
          BufferedReader in = new BufferedReader(new InputStreamReader(yc.getInputStream()));
          String inputLine;
          String getRes = "";
          while ((inputLine = in.readLine()) != null) {
              getRes = getRes + inputLine + "\n";
          }
          in.close();
          System.out.println(getRes.trim());
          //  jTextArea1_no.setText(getRes.trim());
          //jScrollBar1.setValue(0);
          if (getRes.trim().startsWith("Sent")) {
              MsgSend otp = new MsgSend();
              otp.setEpf(username);
              otp.setDates(df1.format(dt));
              otp.setMobile(ph_no);
              msgSendRepository.save(otp);


          } else {
              // error
              System.out.println("Not Delivered");
          }
      }
}}

            } catch (MalformedURLException ex) {
                ex.printStackTrace();
                // Notification.show("Error",ex.getMessage(),Notification.TYPE_ERROR_MESSAGE);
            }

        }catch (IOException ex) {
                //Logger.getLogger(leavemanege.class.getName()).log(Level.SEVERE, null, ex);
            }



            return convert(save);
    } catch (DataIntegrityViolationException e) {
        // Handle unique constraint violation (duplicate receiptNo)
        throw new RuntimeException("Duplicate receiptNo detected. Please retry.", e);
    }

        //////////////////////////////////////////////
    }

    @Override
    @Transactional
    public PolicyPaymentDetailsResponse update(PolicyPaymentDetailsUpdateRequest request) {
        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
        DateFormat df11 = new SimpleDateFormat("yyyy-MM-dd");

        PolicyPaymentDetails policyPaymentDetails = policyPaymentDetailsRepository.findById(request.getId()).orElse(null);
        if(policyPaymentDetails==null){
            return null;
        }
        PolicyDetailsResponse policyDetailsResponse =  policyDetailsServiceImpl.getDetails(request.getPolicyNo());


policyPaymentDetails.setId(request.getId());
policyPaymentDetails.setType(request.getType());
policyPaymentDetails.setPayment(request.getPayment());
        try {
            policyPaymentDetails.setDueDate(df11.parse(policyDetailsResponse.getMaxduedate()));
        } catch (ParseException e) {
            e.printStackTrace();
        }
        Date dt=new Date();
policyPaymentDetails.setPaidDate(dt);
policyPaymentDetails.setReceiptNo(request.getReceiptNo());
policyPaymentDetails.setStatusType(request.getStatusType());
policyPaymentDetails.setMobile(request.getMobile());
        policyPaymentDetails.setNewMobile(request.getNewMobile());
policyPaymentDetails.setPolicyNo(request.getPolicyNo().trim());
policyPaymentDetails.setNic(request.getNic());
policyPaymentDetails.setCusName(request.getCusName());
policyPaymentDetails.setCusAddress(request.getCusAddress());
        policyPaymentDetails.setPaymentType(request.getPaymentType());
        policyPaymentDetails.setCheckNo(request.getCheckNo());
        policyPaymentDetails.setCheckDate(request.getCheckDate());
       policyPaymentDetails.setBank(request.getBank());
        policyPaymentDetails.setBranch(request.getBranch());

        policyPaymentDetails.setReceiptsCategory(request.getReceiptsCategory());

        policyPaymentDetails.setIsDeleted(Deleted.NO);
        policyPaymentDetails.setStatus(request.getStatus() == null ? Status.ACTIVE : request.getStatus());

        policyPaymentDetails.setModifiedBy(request.getModifiedBy());
        policyPaymentDetails.setModifiedDateTime(new Date());
        PolicyPaymentDetails updated=policyPaymentDetailsRepository.save(policyPaymentDetails);

        return (convert(updated));
    }

    @Override
    public PolicyPaymentDetailsResponse getById(Integer id) {

       return policyPaymentDetailsRepository.findById(id).map(PolicyPaymentDetailsServiceImpl::convert).orElse(null);
    }

    @Override
    public List<PolicyPaymentDetailsResponse> getAll() {
      //  return (List)this.perUserRepository.findAll().stream().map(PerUserServiceImpl::convert).collect(Collectors.toList());

        return  (List)this.policyPaymentDetailsRepository.findAll().stream().map(PolicyPaymentDetailsServiceImpl::convert).collect(Collectors.toList());

    }

    @Override
    public List<PolicyPaymentDetailsResponse> getDetails(String policyNo) {
       // return convert(this.policyPaymentDetailsRepository.findByPolicyNo(policyNo));
     //   return  (List)this.policyPaymentDetailsRepository.findByPolicyNo(policyNo).map(PolicyPaymentDetailsServiceImpl::convert).collect(Collectors.toList());

        return this.policyPaymentDetailsRepository.findByPolicyNo(policyNo).stream().map(PolicyPaymentDetailsServiceImpl::convert).collect(Collectors.toList());

    }

    @Override
    public List<PolicyPaymentDetailsResponse> getUserBy(String createdBy) {
        return this.policyPaymentDetailsRepository
                .findByCreatedByOrderByCreatedDateTimeDesc(createdBy)
                .stream()
                .map(PolicyPaymentDetailsServiceImpl::convert)
                .collect(Collectors.toList());
    }

    @Override
    public PolicyPaymentDetails findTopByOrderByIdDesc() {
        return policyPaymentDetailsRepository.findTopByOrderByReceiptNoDesc();
        //return this.policyPaymentDetailsRepository.findTopByOrderByIdDesc().map(PolicyPaymentDetailsServiceImpl::convert).orElse(null);
    }

    @Override
    public MaxReciptResponse getMaxNO() {
        PolicyPaymentDetails policyPaymentDetails= policyPaymentDetailsRepository.findTopByOrderByReceiptNoDesc();

        String reciptno=policyPaymentDetails.getReceiptNo();
        String noo=reciptno.substring(2,9);
        int nextno=Integer.parseInt(noo)+1;

        String jTextField2getText = new DecimalFormat("0000000").format(nextno);
        String maxid="RN"+jTextField2getText;
        System.out.println("tttt"+reciptno+"substringno"+noo+"nextno"+nextno+"maxid"+maxid);
        MaxReciptResponse maxReciptResponse=new MaxReciptResponse();
        maxReciptResponse.setNextReciptNo(maxid);
        return  maxReciptResponse;


    }

    @Override
    public List<PolicyPaymentDetailsResponse> findByCreatedByAndCreatedDateTimeBetween(String Createby,LocalDate fromDate, LocalDate toDate) {
      //  DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
      //  String fromDateString = fromDate.format(formatter);
      //  String toDateString = toDate.format((formatter));
        Date fromDateUtil = Date.from(fromDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date toDateUtil = Date.from(toDate.atTime(LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant());

        return this.policyPaymentDetailsRepository.findByCreatedByAndCreatedDateTimeBetweenOrderByCreatedDateTimeDesc(Createby,fromDateUtil,toDateUtil).stream().map(PolicyPaymentDetailsServiceImpl::convert).collect(Collectors.toList());



    }



    private static PolicyPaymentDetailsResponse convert(PolicyPaymentDetails policyPaymentDetails){
        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");

        PolicyPaymentDetailsResponse typeResponse=new PolicyPaymentDetailsResponse();
typeResponse.setId(policyPaymentDetails.getId());
typeResponse.setType(policyPaymentDetails.getType());
typeResponse.setPayment(policyPaymentDetails.getPayment());
typeResponse.setDueDate(policyPaymentDetails.getDueDate());
typeResponse.setPaidDate(policyPaymentDetails.getPaidDate());
typeResponse.setReceiptNo(policyPaymentDetails.getReceiptNo());
typeResponse.setStatusType(policyPaymentDetails.getStatusType());
typeResponse.setMobile(policyPaymentDetails.getMobile());
typeResponse.setNewMobile(policyPaymentDetails.getNewMobile());
typeResponse.setPaymentType(policyPaymentDetails.getPaymentType());
        typeResponse.setCheckNo(policyPaymentDetails.getCheckNo());
        typeResponse.setCheckDate(policyPaymentDetails.getCheckDate());
        typeResponse.setBank(policyPaymentDetails.getBank());
       typeResponse.setBranch(policyPaymentDetails.getBranch());

typeResponse.setPolicyNo(policyPaymentDetails.getPolicyNo());
typeResponse.setNic(policyPaymentDetails.getNic());
typeResponse.setCusName(policyPaymentDetails.getCusName());
typeResponse.setCusAddress(policyPaymentDetails.getCusAddress());
        typeResponse.setReceiptsCategory(policyPaymentDetails.getReceiptsCategory());
        typeResponse.setId(policyPaymentDetails.getId());
        typeResponse.setCreatedBy(policyPaymentDetails.getCreatedBy());
        typeResponse.setModifiedBy(policyPaymentDetails.getModifiedBy());
   // typeResponse.setCreatedDateTime(df1.format(policyPaymentDetails.getCreatedDateTime()));

        typeResponse.setCreatedDateTime((policyPaymentDetails.getCreatedDateTime()).toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());

        typeResponse.setModifiedDateTime(df1.format(policyPaymentDetails.getModifiedDateTime()));
return typeResponse;
    }











}