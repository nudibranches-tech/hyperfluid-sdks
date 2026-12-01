// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.MetricsRange;
import cloud.hyperfluid.models.ModelUsageTimePoint;
import cloud.hyperfluid.models.PrincipalUsageTimePoint;
import cloud.hyperfluid.models.UsageSource;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code token_usage.timeseries} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class TokenUsageTimeseries {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public TokenUsageTimeseries(HyperfluidHttpClient client) {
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
     * Token consumption over the window, one point per (bucket, model) — the trend chart draws a
     * series per model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<ModelUsageTimePoint> listByModel(final UUID organizationId) {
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
     * @return the response body
     */
    public List<ModelUsageTimePoint> listByModel(
            final UUID organizationId, final TokenUsageTimeseriesListByModelOptions options) {
        return listByModel(organizationId, options, RequestOptions.none());
    }

    /**
     * Token consumption over the window, one point per (bucket, model) — the trend chart draws a
     * series per model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ModelUsageTimePoint> listByModel(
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
     * @return the response body
     */
    public List<ModelUsageTimePoint> listByModel(
            final UUID organizationId,
            final TokenUsageTimeseriesListByModelOptions options,
            final RequestOptions requestOptions) {
        return exchangeListByModel(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ModelUsageTimePoint>> exchangeListByModel(
            final UUID organizationId,
            final TokenUsageTimeseriesListByModelOptions options,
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
                        .addPathSegments("sapience/token-usage/timeseries/by-model");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        OffsetDateTime value2 = options.from().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("from", Utils.serializeQueryParam(value2));
        }
        OffsetDateTime value3 = options.to().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("to", Utils.serializeQueryParam(value3));
        }
        UsageSource value4 = options.source().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("source", Utils.serializeQueryParam(value4));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "401", "403")
                .options(requestOptions)
                .returning(new TypeReference<List<ModelUsageTimePoint>>() {});
    }

    /**
     * Token consumption over the window, one point per (bucket, principal) — the trend chart draws
     * a series per api key / service account / user.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<PrincipalUsageTimePoint> listByPrincipal(final UUID organizationId) {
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
     * @return the response body
     */
    public List<PrincipalUsageTimePoint> listByPrincipal(
            final UUID organizationId, final TokenUsageTimeseriesListByPrincipalOptions options) {
        return listByPrincipal(organizationId, options, RequestOptions.none());
    }

    /**
     * Token consumption over the window, one point per (bucket, principal) — the trend chart draws
     * a series per api key / service account / user.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<PrincipalUsageTimePoint> listByPrincipal(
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
     * @return the response body
     */
    public List<PrincipalUsageTimePoint> listByPrincipal(
            final UUID organizationId,
            final TokenUsageTimeseriesListByPrincipalOptions options,
            final RequestOptions requestOptions) {
        return exchangeListByPrincipal(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<PrincipalUsageTimePoint>> exchangeListByPrincipal(
            final UUID organizationId,
            final TokenUsageTimeseriesListByPrincipalOptions options,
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
                        .addPathSegments("sapience/token-usage/timeseries/by-principal");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        OffsetDateTime value2 = options.from().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("from", Utils.serializeQueryParam(value2));
        }
        OffsetDateTime value3 = options.to().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("to", Utils.serializeQueryParam(value3));
        }
        UsageSource value4 = options.source().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("source", Utils.serializeQueryParam(value4));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "401", "403")
                .options(requestOptions)
                .returning(new TypeReference<List<PrincipalUsageTimePoint>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Token consumption over the window, one point per (bucket, model) — the trend chart draws
         * a series per model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ModelUsageTimePoint>> listByModel(final UUID organizationId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<List<ModelUsageTimePoint>> listByModel(
                final UUID organizationId, final TokenUsageTimeseriesListByModelOptions options) {
            return listByModel(organizationId, options, RequestOptions.none());
        }

        /**
         * Token consumption over the window, one point per (bucket, model) — the trend chart draws
         * a series per model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ModelUsageTimePoint>> listByModel(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<ModelUsageTimePoint>> listByModel(
                final UUID organizationId,
                final TokenUsageTimeseriesListByModelOptions options,
                final RequestOptions requestOptions) {
            return TokenUsageTimeseries.this
                    .exchangeListByModel(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Token consumption over the window, one point per (bucket, principal) — the trend chart
         * draws a series per api key / service account / user.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<PrincipalUsageTimePoint>> listByPrincipal(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<PrincipalUsageTimePoint>> listByPrincipal(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<PrincipalUsageTimePoint>> listByPrincipal(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<PrincipalUsageTimePoint>> listByPrincipal(
                final UUID organizationId,
                final TokenUsageTimeseriesListByPrincipalOptions options,
                final RequestOptions requestOptions) {
            return TokenUsageTimeseries.this
                    .exchangeListByPrincipal(organizationId, options, requestOptions)
                    .sendRaw();
        }
    }
}
