# Food catering

A Java ordering program I first wrote as a second-year university exercise. In 2026 I ran it again, found bugs and rewrote it for Java 21 with tests. [Try the web version](https://mohamedelagamawy.github.io/demos/food-order/).

## Bugs fixed

| In the first version | Now |
| --- | --- |
| A customer's second order was also charged for the first one: 350 EGP instead of 198 | Each order adds up its own items |
| Items added to an order later were free | The total includes them |
| Emptying the cart also emptied orders already placed | An order keeps its own list |
| An order could be cancelled on the same day of a different month | The full date is compared |

Each fix has a test in `src/test/java/catering/CateringTest.java`.

## Run it

You need Java 21 and Maven.

```
mvn test
java -cp target/classes catering.Main
```

## The web version

`web/` holds the page you can try online, in React and TypeScript. It has the same menu and rules, and a receipt that prints while you order. With Node.js 24 or newer:

```
cd web
npm install
npm run dev
```

The rewrite and the web version were made with AI assistance. The photos are from StockSnap (CC0).
