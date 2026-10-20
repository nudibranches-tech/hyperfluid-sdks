// this file is @generated
package cloud.hyperfluid.api;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code support} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SupportAsync {
    private final Support sync;
    private final WithRawResponse withRawResponse;

    private final SupportTicketsAsync tickets;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SupportAsync(Support sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.tickets = new SupportTicketsAsync(sync.tickets());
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
    public SupportTicketsAsync tickets() {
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
        public SupportTicketsAsync.WithRawResponse tickets() {
            return SupportAsync.this.tickets.withRawResponse();
        }
    }
}
