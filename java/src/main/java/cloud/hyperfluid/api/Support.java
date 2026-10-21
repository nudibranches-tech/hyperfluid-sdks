// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.internal.HyperfluidHttpClient;

/**
 * The {@code support} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Support {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final SupportTickets tickets;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Support(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.tickets = new SupportTickets(client);
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * The {@code tickets} operations.
     *
     * @return the operations
     */
    public SupportTickets tickets() {
        return tickets;
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code tickets} operations.
         *
         * @return the operations
         */
        public SupportTickets.WithRawResponse tickets() {
            return Support.this.tickets.withRawResponse();
        }
    }
}
