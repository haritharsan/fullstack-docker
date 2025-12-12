package com.example.demo.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    private Map<String, Integer> otpStore = new HashMap<>();

    /* ================= OTP ================= */

    public int sendOtp(String email) {
        Random random = new Random();
        int otp = random.nextInt(900000) + 100000;

        otpStore.put(email, otp);

        SimpleMailMessage m = new SimpleMailMessage();
        m.setTo(email);
        m.setSubject("Your e-Sevai OTP Verification");
        m.setText(
            "Dear User,\n\n" +
            "Your One-Time Password (OTP) for e-Sevai verification is:\n\n" +
            "OTP : " + otp + "\n\n" +
            "This OTP is valid for a short duration. Do not share it with anyone.\n\n" +
            "Regards,\nTamil Nadu e-Sevai Team"
        );

        mailSender.send(m);
        return otp;
    }

    public boolean verifyOtp(String email, int otp) {
        if (otpStore.containsKey(email) && otpStore.get(email) == otp) {
            otpStore.remove(email);
            return true;
        }
        return false;
    }

    /* ================= APPLICATION SUBMITTED ================= */

    public void sendApplicationMail(
            String toEmail,
            String fullName,
            String certificateType,
            Long appId,
            String date) {

        String subject =
                "Application Submitted Successfully - Tamil Nadu e-Sevai";

        String body =
                "Dear " + fullName + ",\n\n" +
                "Your application has been successfully submitted through the Tamil Nadu e-Sevai portal.\n" +
                "It is currently under review by the concerned department.\n\n" +

                "Application Details:\n" +
                "-------------------------------------------------\n" +
                "Applicant Name   : " + fullName + "\n" +
                "Service Type     : " + certificateType + "\n" +
                "Application ID   : " + appId + "\n" +
                "Submitted On     : " + date + "\n" +
                "Current Status   : Pending Verification\n" +
                "-------------------------------------------------\n\n" +

                "📌 Next Steps:\n" +
                "- Your application will be verified shortly.\n" +
                "- You will receive an email once a decision is made.\n\n" +

                "Please keep your Application ID safe for future reference.\n\n" +

                "Regards,\n" +
                "Tamil Nadu e-Sevai Team\n" +
                "Government of Tamil Nadu";

        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(toEmail);
        mail.setSubject(subject);
        mail.setText(body);

        mailSender.send(mail);
    }

    /* ================= APPROVED MAIL ================= */

    public void sendApprovedMail(
            String toEmail,
            String fullName,
            String certificateType) {

        String subject =
                "Application Approved ✅ - Tamil Nadu e-Sevai";

        String body =
                "Dear " + fullName + ",\n\n" +
                "We are pleased to inform you that your application has been APPROVED.\n\n" +

                "Approved Details:\n" +
                "-------------------------------------------------\n" +
                "Applicant Name : " + fullName + "\n" +
                "Service Type   : " + certificateType + "\n" +
                "Status         : Approved\n" +
                "Issued By      : Government of Tamil Nadu\n" +
                "-------------------------------------------------\n\n" +

                "📄 You can now download the approval certificate from your e-Sevai dashboard.\n\n" +

                "Important:\n" +
                "- Verify details in the certificate.\n" +
                "- Keep both soft and printed copies for records.\n\n" +

                "Congratulations 🎉\n\n" +

                "Regards,\n" +
                "Tamil Nadu e-Sevai Team\n" +
                "Government of Tamil Nadu";

        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(toEmail);
        mail.setSubject(subject);
        mail.setText(body);

        mailSender.send(mail);
    }

    /* ================= REJECTED MAIL (GENERIC MESSAGE) ================= */

    public void sendRejectedMail(
            String toEmail,
            String fullName,
            String certificateType,
            String reasonIgnored) {

        String subject =
                "Application Status Update ❌ - Tamil Nadu e-Sevai";

        String body =
                "Dear " + fullName + ",\n\n" +
                "We regret to inform you that your application submitted through the Tamil Nadu e-Sevai portal has been REJECTED after verification.\n\n" +

                "Application Summary:\n" +
                "-------------------------------------------------\n" +
                "Applicant Name : " + fullName + "\n" +
                "Service Type   : " + certificateType + "\n" +
                "Status         : Rejected\n" +
                "Issued By      : Government of Tamil Nadu\n" +
                "-------------------------------------------------\n\n" +

                "This decision was made as the application did not meet the required eligibility or verification criteria.\n\n" +

                "📌 What you can do next:\n" +
                "- Review your details carefully.\n" +
                "- Ensure all documents are valid and accurate.\n" +
                "- Submit a fresh application through the e-Sevai portal.\n\n" +

                "For further assistance, please visit your nearest e-Sevai centre.\n\n" +

                "Regards,\n" +
                "Tamil Nadu e-Sevai Team\n" +
                "Government of Tamil Nadu";

        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(toEmail);
        mail.setSubject(subject);
        mail.setText(body);

        mailSender.send(mail);
    }
}
