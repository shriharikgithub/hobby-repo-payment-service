User -> Order service
order is created

User -> Payment service
create payment link.
payment service -> order service
gets the amount of the order etc.
creates a payment link for that order

User -> payment link
make the payment
redirect to the callback url
makes a call to payment service to check the status of payment

Payment gateway calls payment service
webhook url

PaymentService
- Create paymentLink
- getPaymentStatus
- handleWebhookEvent