// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.PipelineStats;
import cloud.hyperfluid.models.PipelinesStats;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code pipelines.stats} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class PipelinesStatsApi {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public PipelinesStatsApi(HyperfluidHttpClient client) {
        this.client = client;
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
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public PipelinesStats getPipelinesStats(final UUID organizationId) {
        return getPipelinesStats(
                organizationId,
                PipelinesStatsApiGetPipelinesStatsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public PipelinesStats getPipelinesStats(
            final UUID organizationId, final PipelinesStatsApiGetPipelinesStatsOptions options) {
        return getPipelinesStats(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PipelinesStats getPipelinesStats(
            final UUID organizationId, final RequestOptions requestOptions) {
        return getPipelinesStats(
                organizationId, PipelinesStatsApiGetPipelinesStatsOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PipelinesStats getPipelinesStats(
            final UUID organizationId,
            final PipelinesStatsApiGetPipelinesStatsOptions options,
            final RequestOptions requestOptions) {
        return exchangeGetPipelinesStats(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PipelinesStats> exchangeGetPipelinesStats(
            final UUID organizationId,
            final PipelinesStatsApiGetPipelinesStatsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("pipelines/stats");
        UUID value1 = options.harborId().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("harbor_id", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(PipelinesStats.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @return the response body
     */
    public PipelineStats getPipelineStats(final UUID organizationId, final UUID pipelineId) {
        return getPipelineStats(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PipelineStats getPipelineStats(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        return exchangeGetPipelineStats(organizationId, pipelineId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PipelineStats> exchangeGetPipelineStats(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(pipelineId, "pipeline_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("pipelines")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "pipeline_id",
                                        Utils.encodePathParam(
                                                "pipeline_id", pipelineId, "simple", false)))
                        .addPathSegments("stats")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(PipelineStats.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PipelinesStats> getPipelinesStats(final UUID organizationId) {
            return getPipelinesStats(
                    organizationId,
                    PipelinesStatsApiGetPipelinesStatsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<PipelinesStats> getPipelinesStats(
                final UUID organizationId,
                final PipelinesStatsApiGetPipelinesStatsOptions options) {
            return getPipelinesStats(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PipelinesStats> getPipelinesStats(
                final UUID organizationId, final RequestOptions requestOptions) {
            return getPipelinesStats(
                    organizationId,
                    PipelinesStatsApiGetPipelinesStatsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PipelinesStats> getPipelinesStats(
                final UUID organizationId,
                final PipelinesStatsApiGetPipelinesStatsOptions options,
                final RequestOptions requestOptions) {
            return PipelinesStatsApi.this
                    .exchangeGetPipelinesStats(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PipelineStats> getPipelineStats(
                final UUID organizationId, final UUID pipelineId) {
            return getPipelineStats(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PipelineStats> getPipelineStats(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return PipelinesStatsApi.this
                    .exchangeGetPipelineStats(organizationId, pipelineId, requestOptions)
                    .sendRaw();
        }
    }
}
