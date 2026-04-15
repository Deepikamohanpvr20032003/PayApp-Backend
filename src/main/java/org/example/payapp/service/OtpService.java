package org.example.payapp.service;

import org.springframework.stereotype.Service;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

@Service
public class OtpService {

    private final String AUTH_KEY = "YOUR_AUTH_KEY";  // paste your MSG91 auth key

    // 🔥 keep same variable name (no structure change)
    private final String TEMPLATE_ID = "YOUR_FLOW_ID";

    public void sendOtp(String mobile, String otp) {

        try {
            URL url = new URL("https://control.msg91.com/api/v5/otp");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setRequestProperty("authkey", AUTH_KEY);
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            //  FIXED JSON (correct format)
            String json = "{"
                    + "\"flow_id\":\"" + TEMPLATE_ID + "\","
                    + "\"recipients\":[{"
                    + "\"mobiles\":\"91" + mobile + "\","
                    + "\"OTP\":\"" + otp + "\""
                    + "}]"
                    + "}";

            OutputStream os = conn.getOutputStream();
            os.write(json.getBytes());
            os.flush();
            os.close();

            //  DEBUG (VERY IMPORTANT)
            int responseCode = conn.getResponseCode();
            System.out.println("MSG91 Response Code: " + responseCode);

            System.out.println("OTP sent to mobile: " + mobile);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}