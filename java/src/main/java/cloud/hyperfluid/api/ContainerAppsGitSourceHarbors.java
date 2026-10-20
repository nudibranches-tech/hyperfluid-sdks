// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.internal.HyperfluidHttpClient;

/**
 * The {@code container_apps_git_source.harbors} operations, blocking. {@link #withRawResponse()}
 * has the same methods returning the status and headers along with the body.
 */
public final class ContainerAppsGitSourceHarbors {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final ContainerAppsGitSourceHarborsContainerApps containerApps;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ContainerAppsGitSourceHarbors(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.containerApps = new ContainerAppsGitSourceHarborsContainerApps(client);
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
    public ContainerAppsGitSourceHarborsContainerApps containerApps() {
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
        public ContainerAppsGitSourceHarborsContainerApps.WithRawResponse containerApps() {
            return ContainerAppsGitSourceHarbors.this.containerApps.withRawResponse();
        }
    }
}
