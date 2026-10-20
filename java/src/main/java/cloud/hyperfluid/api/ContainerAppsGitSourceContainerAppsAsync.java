// this file is @generated
package cloud.hyperfluid.api;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code container_apps_git_source.container_apps} operations, without blocking: each method
 * returns a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ContainerAppsGitSourceContainerAppsAsync {
    private final ContainerAppsGitSourceContainerApps sync;
    private final WithRawResponse withRawResponse;

    private final ContainerAppsGitSourceContainerAppsImageSourceAsync imageSource;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ContainerAppsGitSourceContainerAppsAsync(ContainerAppsGitSourceContainerApps sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.imageSource =
                new ContainerAppsGitSourceContainerAppsImageSourceAsync(sync.imageSource());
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
    public ContainerAppsGitSourceContainerAppsImageSourceAsync imageSource() {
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
        public ContainerAppsGitSourceContainerAppsImageSourceAsync.WithRawResponse imageSource() {
            return ContainerAppsGitSourceContainerAppsAsync.this.imageSource.withRawResponse();
        }
    }
}
