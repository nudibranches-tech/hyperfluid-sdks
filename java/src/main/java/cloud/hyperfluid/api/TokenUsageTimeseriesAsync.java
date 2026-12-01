// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ModelUsageTimePoint;
import cloud.hyperfluid.models.PrincipalUsageTimePoint;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code token_usage.timeseries} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class TokenUsageTimeseriesAsync {
    private final TokenUsageTimeseries sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public TokenUsageTimeseriesAsync(TokenUsageTimeseries sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();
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
     * Token consumption over the window, one point per (bucket, model) — the trend chart draws a
     * series per model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ModelUsageTimePoint>> listByModel(final UUID organizationId) {
        return listByModel(
                organizationId,
                TokenUsageTimeseriesListByModelOptions.none(),
                RequestOptions.none());
    }

    /**
     * Token consumption over the window, one point per (bucket, model) — the trend chart draws a
     * series per model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<ModelUsageTimePoint>> listByModel(
            final UUID organizationId, final TokenUsageTimeseriesListByModelOptions options) {
        return listByModel(organizationId, options, RequestOptions.none());
    }

    /**
     * Token consumption over the window, one point per (bucket, model) — the trend chart draws a
     * series per model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ModelUsageTimePoint>> listByModel(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listByModel(
                organizationId, TokenUsageTimeseriesListByModelOptions.none(), requestOptions);
    }

    /**
     * Token consumption over the window, one point per (bucket, model) — the trend chart draws a
     * series per model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ModelUsageTimePoint>> listByModel(
            final UUID organizationId,
            final TokenUsageTimeseriesListByModelOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListByModel(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * Token consumption over the window, one point per (bucket, principal) — the trend chart draws
     * a series per api key / service account / user.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<PrincipalUsageTimePoint>> listByPrincipal(
            final UUID organizationId) {
        return listByPrincipal(
                organizationId,
                TokenUsageTimeseriesListByPrincipalOptions.none(),
                RequestOptions.none());
    }

    /**
     * Token consumption over the window, one point per (bucket, principal) — the trend chart draws
     * a series per api key / service account / user.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<PrincipalUsageTimePoint>> listByPrincipal(
            final UUID organizationId, final TokenUsageTimeseriesListByPrincipalOptions options) {
        return listByPrincipal(organizationId, options, RequestOptions.none());
    }

    /**
     * Token consumption over the window, one point per (bucket, principal) — the trend chart draws
     * a series per api key / service account / user.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<PrincipalUsageTimePoint>> listByPrincipal(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listByPrincipal(
                organizationId, TokenUsageTimeseriesListByPrincipalOptions.none(), requestOptions);
    }

    /**
     * Token consumption over the window, one point per (bucket, principal) — the trend chart draws
     * a series per api key / service account / user.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<PrincipalUsageTimePoint>> listByPrincipal(
            final UUID organizationId,
            final TokenUsageTimeseriesListByPrincipalOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListByPrincipal(organizationId, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Token consumption over the window, one point per (bucket, model) — the trend chart draws
         * a series per model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ModelUsageTimePoint>>> listByModel(
                final UUID organizationId) {
            return listByModel(
                    organizationId,
                    TokenUsageTimeseriesListByModelOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Token consumption over the window, one point per (bucket, model) — the trend chart draws
         * a series per model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ModelUsageTimePoint>>> listByModel(
                final UUID organizationId, final TokenUsageTimeseriesListByModelOptions options) {
            return listByModel(organizationId, options, RequestOptions.none());
        }

        /**
         * Token consumption over the window, one point per (bucket, model) — the trend chart draws
         * a series per model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ModelUsageTimePoint>>> listByModel(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listByModel(
                    organizationId, TokenUsageTimeseriesListByModelOptions.none(), requestOptions);
        }

        /**
         * Token consumption over the window, one point per (bucket, model) — the trend chart draws
         * a series per model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ModelUsageTimePoint>>> listByModel(
                final UUID organizationId,
                final TokenUsageTimeseriesListByModelOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListByModel(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * Token consumption over the window, one point per (bucket, principal) — the trend chart
         * draws a series per api key / service account / user.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PrincipalUsageTimePoint>>> listByPrincipal(
                final UUID organizationId) {
            return listByPrincipal(
                    organizationId,
                    TokenUsageTimeseriesListByPrincipalOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Token consumption over the window, one point per (bucket, principal) — the trend chart
         * draws a series per api key / service account / user.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PrincipalUsageTimePoint>>> listByPrincipal(
                final UUID organizationId,
                final TokenUsageTimeseriesListByPrincipalOptions options) {
            return listByPrincipal(organizationId, options, RequestOptions.none());
        }

        /**
         * Token consumption over the window, one point per (bucket, principal) — the trend chart
         * draws a series per api key / service account / user.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PrincipalUsageTimePoint>>> listByPrincipal(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listByPrincipal(
                    organizationId,
                    TokenUsageTimeseriesListByPrincipalOptions.none(),
                    requestOptions);
        }

        /**
         * Token consumption over the window, one point per (bucket, principal) — the trend chart
         * draws a series per api key / service account / user.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PrincipalUsageTimePoint>>> listByPrincipal(
                final UUID organizationId,
                final TokenUsageTimeseriesListByPrincipalOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListByPrincipal(organizationId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
