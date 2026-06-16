# TODO

- [ ] Edit `src/main/resources/templates/Order/order.html`:
  - [ ] Replace quantity dropdown with +/− stepper
  - [ ] Update JS to clamp qty by selected size inventory
  - [ ] Keep live summary totals updated (product/shipping/tax/total)
  - [ ] Update `placeOrder()` to send correct qty from stepper

- [ ] Transaction logic embedded in it:
  - [ ] Verify no changes required server-side; UI still hits `/api/orders/checkout` and backend `orderService` creates transaction
  - [ ] Ensure UI still passes `paymentMethod` so backend transaction logic uses it

- [ ] Run/verify the order page manually

