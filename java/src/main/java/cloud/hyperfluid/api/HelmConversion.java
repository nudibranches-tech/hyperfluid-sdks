// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.internal.HyperfluidHttpClient;

/**
 * The {@code helm_conversion} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class HelmConversion {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final HelmConversionRepositories repositories;

    private final HelmConversionRuns runs;

    private final HelmConversionSettings settings;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public HelmConversion(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.repositories = new HelmConversionRepositories(client);

        this.runs = new HelmConversionRuns(client);

        this.settings = new HelmConversionSettings(client);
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
     * The {@code repositories} operations.
     *
     * @return the operations
     */
    public HelmConversionRepositories repositories() {
        return repositories;
    }

    /**
     * The {@code runs} operations.
     *
     * @return the operations
     */
    public HelmConversionRuns runs() {
        return runs;
    }

    /**
     * The {@code settings} operations.
     *
     * @return the operations
     */
    public HelmConversionSettings settings() {
        return settings;
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code repositories} operations.
         *
         * @return the operations
         */
        public HelmConversionRepositories.WithRawResponse repositories() {
            return HelmConversion.this.repositories.withRawResponse();
        }

        /**
         * The {@code runs} operations.
         *
         * @return the operations
         */
        public HelmConversionRuns.WithRawResponse runs() {
            return HelmConversion.this.runs.withRawResponse();
        }

        /**
         * The {@code settings} operations.
         *
         * @return the operations
         */
        public HelmConversionSettings.WithRawResponse settings() {
            return HelmConversion.this.settings.withRawResponse();
        }
    }
}
