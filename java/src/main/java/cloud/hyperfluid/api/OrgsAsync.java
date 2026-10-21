// this file is @generated
package cloud.hyperfluid.api;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code orgs} operations, without blocking: each method returns a {@link CompletableFuture}.
 * Obtained from {@code client.async()}.
 */
public final class OrgsAsync {
    private final Orgs sync;
    private final WithRawResponse withRawResponse;

    private final OrgsDataDocksAsync dataDocks;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public OrgsAsync(Orgs sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.dataDocks = new OrgsDataDocksAsync(sync.dataDocks());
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
     * The {@code data_docks} operations.
     *
     * @return the operations
     */
    public OrgsDataDocksAsync dataDocks() {
        return dataDocks;
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code data_docks} operations.
         *
         * @return the operations
         */
        public OrgsDataDocksAsync.WithRawResponse dataDocks() {
            return OrgsAsync.this.dataDocks.withRawResponse();
        }
    }
}
