// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.internal.HyperfluidHttpClient;

/**
 * The {@code managed_postgre_sq_ls.harbors} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class ManagedPostgreSqLsHarbors {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final ManagedPostgreSqLsHarborsManagedPostgresqls managedPostgresqls;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ManagedPostgreSqLsHarbors(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.managedPostgresqls = new ManagedPostgreSqLsHarborsManagedPostgresqls(client);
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
     * The {@code managed_postgresqls} operations.
     *
     * @return the operations
     */
    public ManagedPostgreSqLsHarborsManagedPostgresqls managedPostgresqls() {
        return managedPostgresqls;
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code managed_postgresqls} operations.
         *
         * @return the operations
         */
        public ManagedPostgreSqLsHarborsManagedPostgresqls.WithRawResponse managedPostgresqls() {
            return ManagedPostgreSqLsHarbors.this.managedPostgresqls.withRawResponse();
        }
    }
}
