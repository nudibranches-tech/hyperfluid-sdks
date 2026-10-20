// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.internal.HyperfluidHttpClient;

/**
 * The {@code container_apps_git_source} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class ContainerAppsGitSource {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final ContainerAppsGitSourceContainerApps containerApps;

    private final ContainerAppsGitSourceHarbors harbors;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ContainerAppsGitSource(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.containerApps = new ContainerAppsGitSourceContainerApps(client);

        this.harbors = new ContainerAppsGitSourceHarbors(client);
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
    public ContainerAppsGitSourceContainerApps containerApps() {
        return containerApps;
    }

    /**
     * The {@code harbors} operations.
     *
     * @return the operations
     */
    public ContainerAppsGitSourceHarbors harbors() {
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
        public ContainerAppsGitSourceContainerApps.WithRawResponse containerApps() {
            return ContainerAppsGitSource.this.containerApps.withRawResponse();
        }

        /**
         * The {@code harbors} operations.
         *
         * @return the operations
         */
        public ContainerAppsGitSourceHarbors.WithRawResponse harbors() {
            return ContainerAppsGitSource.this.harbors.withRawResponse();
        }
    }
}
