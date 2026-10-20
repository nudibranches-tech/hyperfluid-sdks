// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.internal.HyperfluidHttpClient;

/**
 * The {@code registry_views.projects} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class RegistryViewsProjects {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final RegistryViewsProjectsImages images;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public RegistryViewsProjects(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.images = new RegistryViewsProjectsImages(client);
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
    public RegistryViewsProjectsImages images() {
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
        public RegistryViewsProjectsImages.WithRawResponse images() {
            return RegistryViewsProjects.this.images.withRawResponse();
        }
    }
}
