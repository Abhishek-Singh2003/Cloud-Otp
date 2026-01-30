package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Async
    public void sendOtpEmail(String toEmail, String name, String otp) {
        try {

            // ✅ Safety check
            if (name == null || name.isBlank()) {
                name = "User";
            }

            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(toEmail);
            helper.setSubject("Verify Your Email Address - OTP Code");
            helper.setFrom("Cloud Services <noreply@cloudservices.com>");

            String htmlContent =
                "<html>" +
                "<body style='margin:0; padding:0; background-color:#f4f6f8; font-family:Arial, sans-serif;'>" +

                "<div style='max-width:600px; margin:20px auto; background:#ffffff; padding:20px; border-radius:10px; box-shadow:0 0 10px rgba(0,0,0,0.05);'>" +

                // 🔹 Logo Image
                "<div style='text-align:center;'>" +
                "<img src='cid:logoImage' style='width:100%; max-width:350px; height:auto; margin-bottom:15px; border-radius:10px;'/>" +
                "</div>" +

                "<h2 style='color:#2c3e50; text-align:center; margin-top:0;'>Cloud Services</h2>" +
                "<hr style='border:none; border-top:1px solid #e0e0e0;'/>" +

                "<p style='font-size:15px;'>Dear <b>" + name + "</b>,</p>" +

                "<p style='font-size:15px;'>Thank you for registering with <b>Cloud Services</b>.</p>" +

                "<p style='font-size:15px;'>Please use the following One-Time Password (OTP) to verify your email address:</p>" +

                // 🔹 OTP Box
                "<div style='text-align:center; margin:25px 0;'>" +
                "<span style='display:inline-block; padding:12px 25px; font-size:26px; font-weight:bold; color:#ffffff; background:#1a73e8; border-radius:6px; letter-spacing:3px;'>" +
                otp +
                "</span>" +
                "</div>" +

                "<p style='font-size:14px;'>This OTP is valid for the next <b>5 minutes</b>.</p>" +

                "<p style='font-size:14px;'>If you did not request this verification, please ignore this email.</p>" +

                "<br/>" +
                "<p style='font-size:14px;'>Best Regards,<br/><b>Cloud Services Team</b></p>" +

                "</div>" +
                "</body></html>";

            helper.setText(htmlContent, true);

            // 🔹 Inline Image
            ClassPathResource image = new ClassPathResource("Abhi.png");
            helper.addInline("logoImage", image);

            mailSender.send(message);

            System.out.println("Email sent successfully to: " + toEmail);

        } catch (Exception e) {
            System.out.println("Email failed: " + e.getMessage());
        }
    }
}
