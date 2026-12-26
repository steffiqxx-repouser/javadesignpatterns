# Restaurant routing - Mediator pattern

The example models `RestaurantOwner` as the Mediator. Each of the four
restaurants is a separate colleague and knows its cuisine and menu. When a
restaurant cannot serve a requested dish, the owner finds the owned restaurant
that serves it and directs the customer there.

Ragi Mudde is South Indian food. This creates an important conflict with the
example customer's stated rule of eating only North Indian food: routing the
requested dish to the South Indian restaurant satisfies the dish lookup, but
routing it because the customer is North Indian would violate the stated food
restriction. The example therefore warns about the mismatch instead of
silently assuming it is acceptable.

Run with:

```sh
javac -d /tmp/designpatterns-misc-out $(find src -name '*.java')
java -cp /tmp/designpatterns-misc-out com.example.pattern.Main
```
