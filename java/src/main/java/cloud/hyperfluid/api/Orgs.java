// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.internal.HyperfluidHttpClient;

/**
 * The {@code orgs} operations, blocking. {@link #withRawResponse()} has the same methods returning
 * the status and headers along with the body.
 */
public final class Orgs {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final OrgsDataDocks dataDocks;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Orgs(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.dataDocks = new OrgsDataDocks(client);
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
    public OrgsDataDocks dataDocks() {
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
        public OrgsDataDocks.WithRawResponse dataDocks() {
            return Orgs.this.dataDocks.withRawResponse();
        }
    }
}
