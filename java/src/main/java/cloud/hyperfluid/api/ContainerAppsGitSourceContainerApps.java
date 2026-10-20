// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.internal.HyperfluidHttpClient;

/**
 * The {@code container_apps_git_source.container_apps} operations, blocking. {@link
 * #withRawResponse()} has the same methods returning the status and headers along with the body.
 */
public final class ContainerAppsGitSourceContainerApps {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final ContainerAppsGitSourceContainerAppsImageSource imageSource;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ContainerAppsGitSourceContainerApps(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.imageSource = new ContainerAppsGitSourceContainerAppsImageSource(client);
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
     * The {@code image_source} operations.
     *
     * @return the operations
     */
    public ContainerAppsGitSourceContainerAppsImageSource imageSource() {
        return imageSource;
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code image_source} operations.
         *
         * @return the operations
         */
        public ContainerAppsGitSourceContainerAppsImageSource.WithRawResponse imageSource() {
            return ContainerAppsGitSourceContainerApps.this.imageSource.withRawResponse();
        }
    }
}
