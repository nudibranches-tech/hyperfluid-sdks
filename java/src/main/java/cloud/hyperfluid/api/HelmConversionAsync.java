// this file is @generated
package cloud.hyperfluid.api;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code helm_conversion} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class HelmConversionAsync {
    private final HelmConversion sync;
    private final WithRawResponse withRawResponse;

    private final HelmConversionRepositoriesAsync repositories;

    private final HelmConversionRunsAsync runs;

    private final HelmConversionSettingsAsync settings;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public HelmConversionAsync(HelmConversion sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.repositories = new HelmConversionRepositoriesAsync(sync.repositories());

        this.runs = new HelmConversionRunsAsync(sync.runs());

        this.settings = new HelmConversionSettingsAsync(sync.settings());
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
    public HelmConversionRepositoriesAsync repositories() {
        return repositories;
    }

    /**
     * The {@code runs} operations.
     *
     * @return the operations
     */
    public HelmConversionRunsAsync runs() {
        return runs;
    }

    /**
     * The {@code settings} operations.
     *
     * @return the operations
     */
    public HelmConversionSettingsAsync settings() {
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
        public HelmConversionRepositoriesAsync.WithRawResponse repositories() {
            return HelmConversionAsync.this.repositories.withRawResponse();
        }

        /**
         * The {@code runs} operations.
         *
         * @return the operations
         */
        public HelmConversionRunsAsync.WithRawResponse runs() {
            return HelmConversionAsync.this.runs.withRawResponse();
        }

        /**
         * The {@code settings} operations.
         *
         * @return the operations
         */
        public HelmConversionSettingsAsync.WithRawResponse settings() {
            return HelmConversionAsync.this.settings.withRawResponse();
        }
    }
}
