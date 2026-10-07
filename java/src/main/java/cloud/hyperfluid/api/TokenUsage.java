// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.MetricsRange;
import cloud.hyperfluid.models.ModelUsage;
import cloud.hyperfluid.models.ModelUsageTimePoint;
import cloud.hyperfluid.models.PrincipalUsage;
import cloud.hyperfluid.models.PrincipalUsageTimePoint;
import cloud.hyperfluid.models.UsageSource;
import cloud.hyperfluid.models.UsageSummary;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code token_usage} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class TokenUsage {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public TokenUsage(HyperfluidHttpClient client) {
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
     * Token totals broken down by model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<ModelUsage> listByModel(final UUID organizationId) {
        return listByModel(
                organizationId, TokenUsageListByModelOptions.none(), RequestOptions.none());
    }

    /**
     * Token totals broken down by model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<ModelUsage> listByModel(
            final UUID organizationId, final TokenUsageListByModelOptions options) {
        return listByModel(organizationId, options, RequestOptions.none());
    }

    /**
     * Token totals broken down by model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ModelUsage> listByModel(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listByModel(organizationId, TokenUsageListByModelOptions.none(), requestOptions);
    }

    /**
     * Token totals broken down by model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ModelUsage> listByModel(
            final UUID organizationId,
            final TokenUsageListByModelOptions options,
            final RequestOptions requestOptions) {
        return exchangeListByModel(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ModelUsage>> exchangeListByModel(
            final UUID organizationId,
            final TokenUsageListByModelOptions options,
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
                        .addPathSegments("sapience/token-usage/by-model");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        UsageSource value2 = options.source().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("source", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403")
                .options(requestOptions)
                .returning(new TypeReference<List<ModelUsage>>() {});
    }

    /**
     * Token totals broken down by principal (api key / service account / user).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<PrincipalUsage> listByPrincipal(final UUID organizationId) {
        return listByPrincipal(
                organizationId, TokenUsageListByPrincipalOptions.none(), RequestOptions.none());
    }

    /**
     * Token totals broken down by principal (api key / service account / user).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<PrincipalUsage> listByPrincipal(
            final UUID organizationId, final TokenUsageListByPrincipalOptions options) {
        return listByPrincipal(organizationId, options, RequestOptions.none());
    }

    /**
     * Token totals broken down by principal (api key / service account / user).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<PrincipalUsage> listByPrincipal(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listByPrincipal(
                organizationId, TokenUsageListByPrincipalOptions.none(), requestOptions);
    }

    /**
     * Token totals broken down by principal (api key / service account / user).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<PrincipalUsage> listByPrincipal(
            final UUID organizationId,
            final TokenUsageListByPrincipalOptions options,
            final RequestOptions requestOptions) {
        return exchangeListByPrincipal(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<PrincipalUsage>> exchangeListByPrincipal(
            final UUID organizationId,
            final TokenUsageListByPrincipalOptions options,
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
                        .addPathSegments("sapience/token-usage/by-principal");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        UsageSource value2 = options.source().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("source", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403")
                .options(requestOptions)
                .returning(new TypeReference<List<PrincipalUsage>>() {});
    }

    /**
     * Accounting report as a downloadable PDF (totals + by-model + by-principal tables) for the
     * range.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public byte[] retrieveReport(final UUID organizationId) {
        return retrieveReport(
                organizationId, TokenUsageRetrieveReportOptions.none(), RequestOptions.none());
    }

    /**
     * Accounting report as a downloadable PDF (totals + by-model + by-principal tables) for the
     * range.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public byte[] retrieveReport(
            final UUID organizationId, final TokenUsageRetrieveReportOptions options) {
        return retrieveReport(organizationId, options, RequestOptions.none());
    }

    /**
     * Accounting report as a downloadable PDF (totals + by-model + by-principal tables) for the
     * range.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public byte[] retrieveReport(final UUID organizationId, final RequestOptions requestOptions) {
        return retrieveReport(
                organizationId, TokenUsageRetrieveReportOptions.none(), requestOptions);
    }

    /**
     * Accounting report as a downloadable PDF (totals + by-model + by-principal tables) for the
     * range.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public byte[] retrieveReport(
            final UUID organizationId,
            final TokenUsageRetrieveReportOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveReport(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<byte[]> exchangeRetrieveReport(
            final UUID organizationId,
            final TokenUsageRetrieveReportOptions options,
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
                        .addPathSegments("sapience/token-usage/report.pdf");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403")
                .options(requestOptions)
                .returningBytes();
    }

    /**
     * Org-wide token totals for the range.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public UsageSummary retrieveSummary(final UUID organizationId) {
        return retrieveSummary(
                organizationId, TokenUsageRetrieveSummaryOptions.none(), RequestOptions.none());
    }

    /**
     * Org-wide token totals for the range.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public UsageSummary retrieveSummary(
            final UUID organizationId, final TokenUsageRetrieveSummaryOptions options) {
        return retrieveSummary(organizationId, options, RequestOptions.none());
    }

    /**
     * Org-wide token totals for the range.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public UsageSummary retrieveSummary(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieveSummary(
                organizationId, TokenUsageRetrieveSummaryOptions.none(), requestOptions);
    }

    /**
     * Org-wide token totals for the range.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public UsageSummary retrieveSummary(
            final UUID organizationId,
            final TokenUsageRetrieveSummaryOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveSummary(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<UsageSummary> exchangeRetrieveSummary(
            final UUID organizationId,
            final TokenUsageRetrieveSummaryOptions options,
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
                        .addPathSegments("sapience/token-usage/summary");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        UsageSource value2 = options.source().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("source", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403")
                .options(requestOptions)
                .returning(UsageSummary.class);
    }

    /**
     * Token consumption over the range, one point per (bucket, model) — the trend chart draws a
     * series per model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<ModelUsageTimePoint> listTimeseriesByModel(final UUID organizationId) {
        return listTimeseriesByModel(
                organizationId,
                TokenUsageListTimeseriesByModelOptions.none(),
                RequestOptions.none());
    }

    /**
     * Token consumption over the range, one point per (bucket, model) — the trend chart draws a
     * series per model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<ModelUsageTimePoint> listTimeseriesByModel(
            final UUID organizationId, final TokenUsageListTimeseriesByModelOptions options) {
        return listTimeseriesByModel(organizationId, options, RequestOptions.none());
    }

    /**
     * Token consumption over the range, one point per (bucket, model) — the trend chart draws a
     * series per model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ModelUsageTimePoint> listTimeseriesByModel(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listTimeseriesByModel(
                organizationId, TokenUsageListTimeseriesByModelOptions.none(), requestOptions);
    }

    /**
     * Token consumption over the range, one point per (bucket, model) — the trend chart draws a
     * series per model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ModelUsageTimePoint> listTimeseriesByModel(
            final UUID organizationId,
            final TokenUsageListTimeseriesByModelOptions options,
            final RequestOptions requestOptions) {
        return exchangeListTimeseriesByModel(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ModelUsageTimePoint>> exchangeListTimeseriesByModel(
            final UUID organizationId,
            final TokenUsageListTimeseriesByModelOptions options,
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
        UsageSource value2 = options.source().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("source", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403")
                .options(requestOptions)
                .returning(new TypeReference<List<ModelUsageTimePoint>>() {});
    }

    /**
     * Token consumption over the range, one point per (bucket, principal) — the trend chart draws a
     * series per api key / service account / user.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<PrincipalUsageTimePoint> listTimeseriesByPrincipal(final UUID organizationId) {
        return listTimeseriesByPrincipal(
                organizationId,
                TokenUsageListTimeseriesByPrincipalOptions.none(),
                RequestOptions.none());
    }

    /**
     * Token consumption over the range, one point per (bucket, principal) — the trend chart draws a
     * series per api key / service account / user.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<PrincipalUsageTimePoint> listTimeseriesByPrincipal(
            final UUID organizationId, final TokenUsageListTimeseriesByPrincipalOptions options) {
        return listTimeseriesByPrincipal(organizationId, options, RequestOptions.none());
    }

    /**
     * Token consumption over the range, one point per (bucket, principal) — the trend chart draws a
     * series per api key / service account / user.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<PrincipalUsageTimePoint> listTimeseriesByPrincipal(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listTimeseriesByPrincipal(
                organizationId, TokenUsageListTimeseriesByPrincipalOptions.none(), requestOptions);
    }

    /**
     * Token consumption over the range, one point per (bucket, principal) — the trend chart draws a
     * series per api key / service account / user.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<PrincipalUsageTimePoint> listTimeseriesByPrincipal(
            final UUID organizationId,
            final TokenUsageListTimeseriesByPrincipalOptions options,
            final RequestOptions requestOptions) {
        return exchangeListTimeseriesByPrincipal(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<PrincipalUsageTimePoint>> exchangeListTimeseriesByPrincipal(
            final UUID organizationId,
            final TokenUsageListTimeseriesByPrincipalOptions options,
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
        UsageSource value2 = options.source().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("source", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403")
                .options(requestOptions)
                .returning(new TypeReference<List<PrincipalUsageTimePoint>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Token totals broken down by model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ModelUsage>> listByModel(final UUID organizationId) {
            return listByModel(
                    organizationId, TokenUsageListByModelOptions.none(), RequestOptions.none());
        }

        /**
         * Token totals broken down by model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<ModelUsage>> listByModel(
                final UUID organizationId, final TokenUsageListByModelOptions options) {
            return listByModel(organizationId, options, RequestOptions.none());
        }

        /**
         * Token totals broken down by model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ModelUsage>> listByModel(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listByModel(organizationId, TokenUsageListByModelOptions.none(), requestOptions);
        }

        /**
         * Token totals broken down by model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ModelUsage>> listByModel(
                final UUID organizationId,
                final TokenUsageListByModelOptions options,
                final RequestOptions requestOptions) {
            return TokenUsage.this
                    .exchangeListByModel(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Token totals broken down by principal (api key / service account / user).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<PrincipalUsage>> listByPrincipal(final UUID organizationId) {
            return listByPrincipal(
                    organizationId, TokenUsageListByPrincipalOptions.none(), RequestOptions.none());
        }

        /**
         * Token totals broken down by principal (api key / service account / user).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<PrincipalUsage>> listByPrincipal(
                final UUID organizationId, final TokenUsageListByPrincipalOptions options) {
            return listByPrincipal(organizationId, options, RequestOptions.none());
        }

        /**
         * Token totals broken down by principal (api key / service account / user).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<PrincipalUsage>> listByPrincipal(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listByPrincipal(
                    organizationId, TokenUsageListByPrincipalOptions.none(), requestOptions);
        }

        /**
         * Token totals broken down by principal (api key / service account / user).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<PrincipalUsage>> listByPrincipal(
                final UUID organizationId,
                final TokenUsageListByPrincipalOptions options,
                final RequestOptions requestOptions) {
            return TokenUsage.this
                    .exchangeListByPrincipal(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Accounting report as a downloadable PDF (totals + by-model + by-principal tables) for the
         * range.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<byte[]> retrieveReport(final UUID organizationId) {
            return retrieveReport(
                    organizationId, TokenUsageRetrieveReportOptions.none(), RequestOptions.none());
        }

        /**
         * Accounting report as a downloadable PDF (totals + by-model + by-principal tables) for the
         * range.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<byte[]> retrieveReport(
                final UUID organizationId, final TokenUsageRetrieveReportOptions options) {
            return retrieveReport(organizationId, options, RequestOptions.none());
        }

        /**
         * Accounting report as a downloadable PDF (totals + by-model + by-principal tables) for the
         * range.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<byte[]> retrieveReport(
                final UUID organizationId, final RequestOptions requestOptions) {
            return retrieveReport(
                    organizationId, TokenUsageRetrieveReportOptions.none(), requestOptions);
        }

        /**
         * Accounting report as a downloadable PDF (totals + by-model + by-principal tables) for the
         * range.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<byte[]> retrieveReport(
                final UUID organizationId,
                final TokenUsageRetrieveReportOptions options,
                final RequestOptions requestOptions) {
            return TokenUsage.this
                    .exchangeRetrieveReport(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Org-wide token totals for the range.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<UsageSummary> retrieveSummary(final UUID organizationId) {
            return retrieveSummary(
                    organizationId, TokenUsageRetrieveSummaryOptions.none(), RequestOptions.none());
        }

        /**
         * Org-wide token totals for the range.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<UsageSummary> retrieveSummary(
                final UUID organizationId, final TokenUsageRetrieveSummaryOptions options) {
            return retrieveSummary(organizationId, options, RequestOptions.none());
        }

        /**
         * Org-wide token totals for the range.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<UsageSummary> retrieveSummary(
                final UUID organizationId, final RequestOptions requestOptions) {
            return retrieveSummary(
                    organizationId, TokenUsageRetrieveSummaryOptions.none(), requestOptions);
        }

        /**
         * Org-wide token totals for the range.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<UsageSummary> retrieveSummary(
                final UUID organizationId,
                final TokenUsageRetrieveSummaryOptions options,
                final RequestOptions requestOptions) {
            return TokenUsage.this
                    .exchangeRetrieveSummary(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Token consumption over the range, one point per (bucket, model) — the trend chart draws a
         * series per model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ModelUsageTimePoint>> listTimeseriesByModel(
                final UUID organizationId) {
            return listTimeseriesByModel(
                    organizationId,
                    TokenUsageListTimeseriesByModelOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Token consumption over the range, one point per (bucket, model) — the trend chart draws a
         * series per model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<ModelUsageTimePoint>> listTimeseriesByModel(
                final UUID organizationId, final TokenUsageListTimeseriesByModelOptions options) {
            return listTimeseriesByModel(organizationId, options, RequestOptions.none());
        }

        /**
         * Token consumption over the range, one point per (bucket, model) — the trend chart draws a
         * series per model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ModelUsageTimePoint>> listTimeseriesByModel(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listTimeseriesByModel(
                    organizationId, TokenUsageListTimeseriesByModelOptions.none(), requestOptions);
        }

        /**
         * Token consumption over the range, one point per (bucket, model) — the trend chart draws a
         * series per model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ModelUsageTimePoint>> listTimeseriesByModel(
                final UUID organizationId,
                final TokenUsageListTimeseriesByModelOptions options,
                final RequestOptions requestOptions) {
            return TokenUsage.this
                    .exchangeListTimeseriesByModel(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Token consumption over the range, one point per (bucket, principal) — the trend chart
         * draws a series per api key / service account / user.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<PrincipalUsageTimePoint>> listTimeseriesByPrincipal(
                final UUID organizationId) {
            return listTimeseriesByPrincipal(
                    organizationId,
                    TokenUsageListTimeseriesByPrincipalOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Token consumption over the range, one point per (bucket, principal) — the trend chart
         * draws a series per api key / service account / user.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<PrincipalUsageTimePoint>> listTimeseriesByPrincipal(
                final UUID organizationId,
                final TokenUsageListTimeseriesByPrincipalOptions options) {
            return listTimeseriesByPrincipal(organizationId, options, RequestOptions.none());
        }

        /**
         * Token consumption over the range, one point per (bucket, principal) — the trend chart
         * draws a series per api key / service account / user.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<PrincipalUsageTimePoint>> listTimeseriesByPrincipal(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listTimeseriesByPrincipal(
                    organizationId,
                    TokenUsageListTimeseriesByPrincipalOptions.none(),
                    requestOptions);
        }

        /**
         * Token consumption over the range, one point per (bucket, principal) — the trend chart
         * draws a series per api key / service account / user.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<PrincipalUsageTimePoint>> listTimeseriesByPrincipal(
                final UUID organizationId,
                final TokenUsageListTimeseriesByPrincipalOptions options,
                final RequestOptions requestOptions) {
            return TokenUsage.this
                    .exchangeListTimeseriesByPrincipal(organizationId, options, requestOptions)
                    .sendRaw();
        }
    }
}
