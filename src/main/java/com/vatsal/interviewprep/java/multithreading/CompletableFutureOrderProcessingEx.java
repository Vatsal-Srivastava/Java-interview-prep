package com.vatsal.interviewprep.java.multithreading;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CompletableFutureOrderProcessingEx {
//
//	public static void main(String[] args) throws Exception {
//        ExecutorService executor = Executors.newFixedThreadPool(3);
//
//        CompletableFuture<Void> orderProcessing = CompletableFuture
//            .supplyAsync(() -> {
//                System.out.println("Fetching product price...");
//                sleep(500);
//                return 100.0; // price
//            }, executor)
//            .thenApply(price -> {
//                System.out.println("Applying discount...");
//                sleep(300);
//                return price * 0.9; // 10% discount
//            })
//            .thenApply(priceAfterDiscount -> {
//                System.out.println("Calculating shipping...");
//                sleep(200);
//                return priceAfterDiscount + 10; // flat shipping
//            })
//            .thenApply(finalPrice -> {
//                System.out.println("Applying taxes...");
//                sleep(200);
//                return finalPrice * 1.1; // 10% tax
//            })
//            .thenApply(finalPriceWithTax -> {
//                System.out.println("Saving order to DB...");
//                sleep(300);
//                return "Order saved with total price: " + finalPriceWithTax;
//            })
//            .thenAccept(message -> {
//                System.out.println("Sending confirmation email...");
//                sleep(200);
//                System.out.println(message + " -> Email sent!");
//            })
//            .exceptionally(ex -> {
//                System.out.println("Something went wrong: " + ex.getMessage());
//                return null;
//            });
//
//        orderProcessing.get(); // wait for completion
//        executor.shutdown();
//    }
//
//    private static void sleep(long ms) {
//        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
//    }

	
	
	
	
	
	
	
	public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(5);

        CompletableFuture<Double> priceFuture = CompletableFuture.supplyAsync(() -> {
            System.out.println("Fetching product price...");
            sleep(500);
            return 100.0;
        }, executor);

        CompletableFuture<Double> discountFuture = CompletableFuture.supplyAsync(() -> {
            System.out.println("Fetching discount...");
            sleep(300);
            return 0.1; // 10% discount
        }, executor);

        // Combine price and discount
        CompletableFuture<Double> discountedPriceFuture = priceFuture
            .thenCombine(discountFuture, (price, discount) -> {
                System.out.println("Applying discount...");
                return price * (1 - discount);
            });

        // Continue the chain
        CompletableFuture<Void> orderProcessing = discountedPriceFuture
            .thenApplyAsync(price -> {
                System.out.println("Calculating shipping...");
                sleep(200);
                return price + 10; // flat shipping
            }, executor)
            .thenApplyAsync(priceWithShipping -> {
                System.out.println("Applying taxes...");
                sleep(200);
                return priceWithShipping * 1.1; // 10% tax
            }, executor)
            .thenComposeAsync(finalPrice -> CompletableFuture.supplyAsync(() -> {
                System.out.println("Saving order to DB...");
                sleep(300);
                return "Order saved with total price: " + finalPrice;
            }, executor))
            .thenAcceptAsync(message -> {
                System.out.println("Sending confirmation email...");
                sleep(200);
                System.out.println(message + " -> Email sent!");
            }, executor)
            .exceptionally(ex -> {
                System.out.println("Something went wrong: " + ex.getMessage());
                return null;
            });

        orderProcessing.get(); // wait for completion
        executor.shutdown();
    }

    private static void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}
