// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.internal.HyperfluidHttpClient;

/**
 * The {@code managed_postgre_sq_ls} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class ManagedPostgreSqLs {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final ManagedPostgreSqLsHarbors harbors;

    private final ManagedPostgreSqLsManagedPostgresqls managedPostgresqls;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ManagedPostgreSqLs(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.harbors = new ManagedPostgreSqLsHarbors(client);

        this.managedPostgresqls = new ManagedPostgreSqLsManagedPostgresqls(client);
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
     * The {@code harbors} operations.
     *
     * @return the operations
     */
    public ManagedPostgreSqLsHarbors harbors() {
        return harbors;
    }

    /**
     * The {@code managed_postgresqls} operations.
     *
     * @return the operations
     */
    public ManagedPostgreSqLsManagedPostgresqls managedPostgresqls() {
        return managedPostgresqls;
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code harbors} operations.
         *
         * @return the operations
         */
        public ManagedPostgreSqLsHarbors.WithRawResponse harbors() {
            return ManagedPostgreSqLs.this.harbors.withRawResponse();
        }

        /**
         * The {@code managed_postgresqls} operations.
         *
         * @return the operations
         */
        public ManagedPostgreSqLsManagedPostgresqls.WithRawResponse managedPostgresqls() {
            return ManagedPostgreSqLs.this.managedPostgresqls.withRawResponse();
        }
    }
}
