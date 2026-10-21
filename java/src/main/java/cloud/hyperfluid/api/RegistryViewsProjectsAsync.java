// this file is @generated
package cloud.hyperfluid.api;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code registry_views.projects} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RegistryViewsProjectsAsync {
    private final RegistryViewsProjects sync;
    private final WithRawResponse withRawResponse;

    private final RegistryViewsProjectsImagesAsync images;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RegistryViewsProjectsAsync(RegistryViewsProjects sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.images = new RegistryViewsProjectsImagesAsync(sync.images());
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
     * The {@code images} operations.
     *
     * @return the operations
     */
    public RegistryViewsProjectsImagesAsync images() {
        return images;
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code images} operations.
         *
         * @return the operations
         */
        public RegistryViewsProjectsImagesAsync.WithRawResponse images() {
            return RegistryViewsProjectsAsync.this.images.withRawResponse();
        }
    }
}
