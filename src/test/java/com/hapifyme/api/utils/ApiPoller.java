package com.hapifyme.api.utils;

import io.restassured.response.Response;

import java.time.Duration;
import java.util.function.Supplier;

import static org.awaitility.Awaitility.await;

/**
 * Clasă utilitară pentru polling asincron al endpoint-urilor.
 */
public class ApiPoller {

    private ApiPoller() {
        // private constructor -> utilitară static
    }

    /**
     * Așteaptă până când request-ul returnează status 200.
     *
     * @param requestSupplier un Supplier care returnează Response
     * @param timeout durata maximă de așteptare
     * @param interval interval între request-uri
     * @return Response-ul final când status = 200
     */
    public static Response pollUntilSuccess(Supplier<Response> requestSupplier,
                                            Duration timeout,
                                            Duration interval) {

        final Response[] responseHolder = new Response[1];

        await()
                .atMost(timeout)
                .pollInterval(interval)
                .untilAsserted(() -> {
                    Response response = requestSupplier.get();
                    if (response.getStatusCode() != 200) {
                        throw new AssertionError("Endpoint not ready yet, status: " + response.getStatusCode());
                    }
                    responseHolder[0] = response;
                });

        return responseHolder[0];
    }
}
