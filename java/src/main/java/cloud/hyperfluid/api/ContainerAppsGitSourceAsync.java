// this file is @generated
package cloud.hyperfluid.api;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code container_apps_git_source} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ContainerAppsGitSourceAsync {
    private final ContainerAppsGitSource sync;
    private final WithRawResponse withRawResponse;

    private final ContainerAppsGitSourceContainerAppsAsync containerApps;

    private final ContainerAppsGitSourceHarborsAsync harbors;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ContainerAppsGitSourceAsync(ContainerAppsGitSource sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.containerApps = new ContainerAppsGitSourceContainerAppsAsync(sync.containerApps());

        this.harbors = new ContainerAppsGitSourceHarborsAsync(sync.harbors());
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
     * The {@code container_apps} operations.
     *
     * @return the operations
     */
    public ContainerAppsGitSourceContainerAppsAsync containerApps() {
        return containerApps;
    }

    /**
     * The {@code harbors} operations.
     *
     * @return the operations
     */
    public ContainerAppsGitSourceHarborsAsync harbors() {
        return harbors;
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code container_apps} operations.
         *
         * @return the operations
         */
        public ContainerAppsGitSourceContainerAppsAsync.WithRawResponse containerApps() {
            return ContainerAppsGitSourceAsync.this.containerApps.withRawResponse();
        }

        /**
         * The {@code harbors} operations.
         *
         * @return the operations
         */
        public ContainerAppsGitSourceHarborsAsync.WithRawResponse harbors() {
            return ContainerAppsGitSourceAsync.this.harbors.withRawResponse();
        }
    }
}
