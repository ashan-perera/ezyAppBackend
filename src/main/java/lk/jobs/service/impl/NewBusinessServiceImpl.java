package lk.jobs.service.impl;


import lk.jobs.dto.request.NewBusinessRequest;
import lk.jobs.dto.request.NewBusinessUpdateRequest;

import lk.jobs.dto.response.NewBusinessResponse;
import lk.jobs.dto.response.PolicyPaymentDetailsResponse;

import lk.jobs.entity.MsgSend;
import lk.jobs.entity.NewBusiness;
import lk.jobs.entity.PolicyPaymentDetails;
import lk.jobs.enums.Deleted;
import lk.jobs.enums.Status;
import lk.jobs.repository.MsgSendRepository;
import lk.jobs.repository.NewBusinessRepository;
import lk.jobs.service.NewBusinessService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.print.DocFlavor;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NewBusinessServiceImpl implements NewBusinessService {

    @Autowired
    private NewBusinessRepository newBusinessRepository;
    @Autowired
    MsgSendRepository msgSendRepository;


    @Override
@Transactional
    public NewBusinessResponse save(NewBusinessRequest request) {
        DateFormat df11 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd");


// Retrieve the latest business code
        NewBusiness newBusinesst = newBusinessRepository.findTopByOrderByNewBusinessCodeDesc();

        String newplono;
        if(newBusinesst != null) {
            // If a record exists, get the code
            newplono = newBusinesst.getNewBusinessCode();
            String noo = newplono.substring(2, 9); // Extract numeric part
            int nextno = Integer.parseInt(noo) + 1; // Increment the numeric part
            String jTextField2getText = new DecimalFormat("0000000").format(nextno); // Format the new number
            newplono = "NW" + jTextField2getText; // Combine with prefix
        } else {
            // If no records exist, start with an initial value
            newplono = "NW0000001";
        }
        Date dt=new Date();

        NewBusiness newBusiness=new NewBusiness();
newBusiness.setNewBusinessCode(newplono);
newBusiness.setPlanName(request.getPlanName());
newBusiness.setAddress(request.getAddress().toUpperCase());
newBusiness.setDateOfBirth(request.getDateOfBirth());
newBusiness.setName(request.getName().toUpperCase());
newBusiness.setNic(request.getNic());
newBusiness.setMobileNo(request.getMobileNo());
newBusiness.setPaymentType(request.getPaymentType());
        newBusiness.setCategory(request.getCategory());
        newBusiness.setTitle(request.getTitle());
        newBusiness.setTerm(request.getTerm());
                newBusiness.setCheckDate(request.getCheckDate());
        newBusiness.setCreatedBy(request.getCreatedBy());
        newBusiness.setCreatedDateTime(new Date());
        newBusiness.setModifiedBy(request.getModifiedBy());
        newBusiness.setModifiedDateTime(new Date());
        newBusiness.setIsDeleted(Deleted.NO);
        newBusiness.setStatus(request.getStatus() == null ? Status.ACTIVE : request.getStatus());

if(request.getPaymentType().equals("Cash"))
{
    newBusiness.setBank("-");
   // newBusiness.setBranch("-");
    newBusiness.setCheckNo("-");
}
else
{
    newBusiness.setBank(request.getBank());
  //  newBusiness.setBranch(request.getBranch());
    newBusiness.setCheckNo(request.getCheckNo());
}

newBusiness.setPaidAmount(request.getPaidAmount());

NewBusiness save=newBusinessRepository.save(newBusiness);

        String ph_no0 = request.getMobileNo().toString().trim();

        String text=" ";
        DateFormat dff = new SimpleDateFormat("yyyy-MM-dd");
        Date dtt=new Date();
        // String ph_no = "0704041748";
        DecimalFormat myf=new DecimalFormat("###,###.00");
        String username = request.getCreatedBy();
        String policyNo = request.getNewBusinessCode();

        String title=request.getTitle();

        String text1="Dear "+title+"."+request.getName()+" ,";

        String text2 = "A payment of Rs. "+myf.format(request.getPaidAmount())+" received by "+df11.format(dt)+" on your new life policy code "+request.getNewBusinessCode()+"."+"Cooplife payment system will be updated in 2 working days and will be notified to your registered mobile number-"+ph_no0+".";
        String text3="Thank you";
        String text4="Cooplife";
        String text4v="Thank you for placing your trust with Cooplife Insurance .";
        String text4vm="Amount of Rs. "+myf.format(request.getPaidAmount())+" received on your  life proposal  for "+request.getPlanName()+ " yrs "+request.getTerm()+" .";
        String text4vm4="Amount of Rs. "+myf.format(request.getPaidAmount())+" received on your  life proposal  for "+request.getPlanName()+ " yrs "+request.getTerm()+" as the proposed initial premium and policy fee.";

        String text4vmT="Updated system receipt  details  will be sent to your  mobile number-("+ph_no0+")"+" in 2 working days. ";


        if(request.getPlanName().equals("Future Protector")||request.getPlanName().equals("Pension Plus")||request.getPlanName().equals("Future Protector- Sisusetha plus")||request.getPlanName().equals("Future Protector  - Smart"))
        {
            if (request.getPaymentType().equals("Cash")) {

                text = text1 + "\n\n" + text4v + "\n\n" + text4vm4 + "\n" + text4vmT + "\n\n" + text3 + "\n" + text4;
                ;
            } else {
                String text4vmchecq = "Amount of Rs. " + myf.format(request.getPaidAmount()) + " received by a cheque  number " + request.getCheckNo() + "  life proposal  for " + request.getPlanName() + " yrs "+request.getTerm()+" as the proposed initial premium and policy fee.";

                text = text1 + "\n\n" + text4v + "\n\n" + text4vmchecq + "\n" + text4vmT + " *Subject to cheque realization ."+"\n\n" + text3 + "\n" + text4;
                ;

            }


        }
        else {
            if (request.getPaymentType().equals("Cash")) {

                text = text1 + "\n\n" + text4v + "\n\n" + text4vm + "\n" + text4vmT + "\n\n" + text3 + "\n" + text4;
                ;
            } else {
                String text4vmchecq = "Amount of Rs. " + myf.format(request.getPaidAmount()) + " received by a cheque  number " + request.getCheckNo() + "  life proposal  for " + request.getPlanName() + " .";

                text = text1 + "\n\n" + text4v + "\n\n" + text4vmchecq + "\n" + text4vmT + " *Subject to cheque realization ."+"\n\n" + text3 + "\n" + text4;
                ;

            }
        }

       // String text=text1+"\n\n"+text2+"\n\n"+text3+"\n"+text4;
        System.out.println(text);
        /////////////////////////////////////////////
        try {

            try {

             //   if(ph_no0.equals(ph_no1))
               // {
                    URL oracle = new URL("http://172.20.10.10:8070/MO?sms=" + URLEncoder.encode(text, "utf-8") + " &phone=" + request.getMobileNo() + " &username=" + username + "&sms_type=" + "" + "&ref_no=" + policyNo + "");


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
                        otp.setDates(dff.format(dtt));
                        otp.setMobile(request.getMobileNo());
                        MsgSend st=msgSendRepository.save(otp);

                    } else {
                        // error
                        System.out.println("Not Delivered");
                    }

               // }



            } catch (MalformedURLException ex) {
                ex.printStackTrace();
                // Notification.show("Error",ex.getMessage(),Notification.TYPE_ERROR_MESSAGE);
            }

        }catch (IOException ex) {
            //Logger.getLogger(leavemanege.class.getName()).log(Level.SEVERE, null, ex);
        }



        return convert(save);



    }

    @Override
    @Transactional
    public NewBusinessResponse update(NewBusinessUpdateRequest request) {

NewBusiness newBusiness = newBusinessRepository.findById(request.getNewBusinessId()).orElse(null);
        if(newBusiness==null){
            return null;
        }

newBusiness.setNewBusinessId(request.getNewBusinessId());
newBusiness.setNewBusinessId(request.getNewBusinessId());
newBusiness.setNewBusinessCode(request.getNewBusinessCode());
newBusiness.setPlanName(request.getPlanName());
newBusiness.setAddress(request.getAddress().toUpperCase());
newBusiness.setDateOfBirth(request.getDateOfBirth());
newBusiness.setName(request.getName().toUpperCase());
newBusiness.setNic(request.getNic());
newBusiness.setMobileNo(request.getMobileNo());
        newBusiness.setCategory(request.getCategory());
newBusiness.setPaymentType(request.getPaymentType());
newBusiness.setBank(request.getBank());
newBusiness.setTitle(request.getTitle());
        newBusiness.setTerm(request.getTerm());
        newBusiness.setCheckDate(request.getCheckDate());
        newBusiness.setCheckNo(request.getCheckNo());
newBusiness.setPaidAmount(request.getPaidAmount());
        newBusiness.setIsDeleted(Deleted.NO);
NewBusiness updated=newBusinessRepository.save(newBusiness);
        newBusiness.setStatus(request.getStatus() == null ? Status.ACTIVE : request.getStatus());

        return (convert(updated));
    }

    @Override
    public NewBusinessResponse getById(Integer id) {

       return newBusinessRepository.findById(id).map(NewBusinessServiceImpl::convert).orElse(null);
    }

    @Override
    public List<NewBusinessResponse> getAll() {

        return  (List)this.newBusinessRepository.findAll()
                .stream().map(NewBusinessServiceImpl::convert).collect(Collectors.toList());

    }

    @Override
    public NewBusiness findTopByOrderBynewBusinessCodeDesc() {

        return newBusinessRepository.findTopByOrderByNewBusinessCodeDesc();


    }


    @Override
    @Transactional
    public Integer delete(Integer id) {

NewBusiness got=newBusinessRepository.findById(id).orElse(null);
        if(got==null){
            return 0;
        }

        newBusinessRepository.save(got);

        return  1;
    }

private static NewBusinessResponse convert(NewBusiness newBusiness){
    DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");

        NewBusinessResponse typeResponse=new NewBusinessResponse();
typeResponse.setNewBusinessId(newBusiness.getNewBusinessId());
typeResponse.setNewBusinessCode(newBusiness.getNewBusinessCode());
typeResponse.setPlanName(newBusiness.getPlanName());
typeResponse.setAddress(newBusiness.getAddress());
typeResponse.setDateOfBirth(newBusiness.getDateOfBirth());
typeResponse.setName(newBusiness.getName());
typeResponse.setNic(newBusiness.getNic());
    typeResponse.setTerm(newBusiness.getTerm());
    typeResponse.setCheckDate(newBusiness.getCheckDate());
typeResponse.setMobileNo(newBusiness.getMobileNo());
typeResponse.setPaymentType(newBusiness.getPaymentType());
typeResponse.setBank(newBusiness.getBank());
typeResponse.setTitle(newBusiness.getTitle());
typeResponse.setCheckNo(newBusiness.getCheckNo());
    typeResponse.setCategory(newBusiness.getCategory());
typeResponse.setPaidAmount(newBusiness.getPaidAmount());
        typeResponse.setNewBusinessId(newBusiness.getNewBusinessId());
        typeResponse.setCreatedBy(newBusiness.getCreatedBy());
        typeResponse.setModifiedBy(newBusiness.getModifiedBy());
    typeResponse.setCreatedDateTime(df1.format(newBusiness.getCreatedDateTime()));
    typeResponse.setModifiedDateTime(df1.format(newBusiness.getModifiedDateTime()));

return typeResponse;
    }
}