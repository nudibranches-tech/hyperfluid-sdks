// this file is @generated
package cloud.hyperfluid.api;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code container_apps_git_source.harbors} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ContainerAppsGitSourceHarborsAsync {
    private final ContainerAppsGitSourceHarbors sync;
    private final WithRawResponse withRawResponse;

    private final ContainerAppsGitSourceHarborsContainerAppsAsync containerApps;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ContainerAppsGitSourceHarborsAsync(ContainerAppsGitSourceHarbors sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.containerApps =
                new ContainerAppsGitSourceHarborsContainerAppsAsync(sync.containerApps());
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
    public ContainerAppsGitSourceHarborsContainerAppsAsync containerApps() {
        return containerApps;
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code container_apps} operations.
         *
         * @return the operations
         */
        public ContainerAppsGitSourceHarborsContainerAppsAsync.WithRawResponse containerApps() {
            return ContainerAppsGitSourceHarborsAsync.this.containerApps.withRawResponse();
        }
    }
}
