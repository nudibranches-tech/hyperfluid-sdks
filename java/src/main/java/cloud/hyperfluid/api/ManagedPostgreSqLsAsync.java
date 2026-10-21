// this file is @generated
package cloud.hyperfluid.api;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code managed_postgre_sq_ls} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ManagedPostgreSqLsAsync {
    private final ManagedPostgreSqLs sync;
    private final WithRawResponse withRawResponse;

    private final ManagedPostgreSqLsHarborsAsync harbors;

    private final ManagedPostgreSqLsManagedPostgresqlsAsync managedPostgresqls;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ManagedPostgreSqLsAsync(ManagedPostgreSqLs sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.harbors = new ManagedPostgreSqLsHarborsAsync(sync.harbors());

        this.managedPostgresqls =
                new ManagedPostgreSqLsManagedPostgresqlsAsync(sync.managedPostgresqls());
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
    public ManagedPostgreSqLsHarborsAsync harbors() {
        return harbors;
    }

    /**
     * The {@code managed_postgresqls} operations.
     *
     * @return the operations
     */
    public ManagedPostgreSqLsManagedPostgresqlsAsync managedPostgresqls() {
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
        public ManagedPostgreSqLsHarborsAsync.WithRawResponse harbors() {
            return ManagedPostgreSqLsAsync.this.harbors.withRawResponse();
        }

        /**
         * The {@code managed_postgresqls} operations.
         *
         * @return the operations
         */
        public ManagedPostgreSqLsManagedPostgresqlsAsync.WithRawResponse managedPostgresqls() {
            return ManagedPostgreSqLsAsync.this.managedPostgresqls.withRawResponse();
        }
    }
}
