// this file is @generated
package cloud.hyperfluid.api;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code managed_postgre_sq_ls.harbors} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ManagedPostgreSqLsHarborsAsync {
    private final ManagedPostgreSqLsHarbors sync;
    private final WithRawResponse withRawResponse;

    private final ManagedPostgreSqLsHarborsManagedPostgresqlsAsync managedPostgresqls;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ManagedPostgreSqLsHarborsAsync(ManagedPostgreSqLsHarbors sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.managedPostgresqls =
                new ManagedPostgreSqLsHarborsManagedPostgresqlsAsync(sync.managedPostgresqls());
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
    public ManagedPostgreSqLsHarborsManagedPostgresqlsAsync managedPostgresqls() {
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
        public ManagedPostgreSqLsHarborsManagedPostgresqlsAsync.WithRawResponse
                managedPostgresqls() {
            return ManagedPostgreSqLsHarborsAsync.this.managedPostgresqls.withRawResponse();
        }
    }
}
