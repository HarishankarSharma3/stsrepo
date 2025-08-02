package CodewithHarry.controller;


import com.razorpay.Order;
import com.razorpay.RazorpayClient;

import CodewithHarry.entity.Donor;
import CodewithHarry.repo.DonorRepository;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
 
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "*")
public class PaymentController {

    @Value("${razorpay.key.id}")
    private String razorpayKeyId;

    @Value("${razorpay.key.secret}")
    private String razorpayKeySecret;

    @Autowired
    private DonorRepository donorRepository;

    @PostMapping("/create")
    public String createOrder(@RequestBody Map<String, Object> data) {
        try {
            RazorpayClient client = new RazorpayClient(razorpayKeyId, razorpayKeySecret);

            JSONObject options = new JSONObject();
            int amount = Integer.parseInt(data.get("amount").toString());
            options.put("amount", amount); // amount in paise
            options.put("currency", "INR");
            options.put("receipt", "txn_" + System.currentTimeMillis());

            Order order = client.orders.create(options);
            return order.toString();

        } catch (Exception e) {
            e.printStackTrace();
            return "{\"error\": \"Unable to create order\"}";
        }
    }

    @PostMapping("/verify")
    public String verifyPayment(@RequestBody Map<String, Object> data) {
        try {
            Donor donor = new Donor();
            donor.setName(data.get("name").toString());
            donor.setEmail(data.get("email").toString());
            donor.setAmount(Double.parseDouble(data.get("amount").toString()));
            donor.setPaymentId(data.get("paymentId").toString());
            donorRepository.save(donor);
            return "{\"status\":\"success\"}";
        } catch (Exception e) {
            e.printStackTrace();
            return "{\"status\":\"error\"}";
        }
    }
}
