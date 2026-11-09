// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.MetricsRange;
import cloud.hyperfluid.models.ModelUsage;
import cloud.hyperfluid.models.PrincipalUsage;
import cloud.hyperfluid.models.UsageSource;
import cloud.hyperfluid.models.UsageSummary;
import cloud.hyperfluid.streaming.BinaryResponse;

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

    private final TokenUsageTimeseries timeseries;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public TokenUsage(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.timeseries = new TokenUsageTimeseries(client);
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
     * The {@code timeseries} operations.
     *
     * @return the operations
     */
    public TokenUsageTimeseries timeseries() {
        return timeseries;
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
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse retrieveReport(final UUID organizationId) {
        return retrieveReport(
                organizationId, TokenUsageRetrieveReportOptions.none(), RequestOptions.none());
    }

    /**
     * Accounting report as a downloadable PDF (totals + by-model + by-principal tables) for the
     * range.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse retrieveReport(
            final UUID organizationId, final TokenUsageRetrieveReportOptions options) {
        return retrieveReport(organizationId, options, RequestOptions.none());
    }

    /**
     * Accounting report as a downloadable PDF (totals + by-model + by-principal tables) for the
     * range.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse retrieveReport(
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
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse retrieveReport(
            final UUID organizationId,
            final TokenUsageRetrieveReportOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveReport(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BinaryResponse> exchangeRetrieveReport(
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
                .returningBinary();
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

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code timeseries} operations.
         *
         * @return the operations
         */
        public TokenUsageTimeseries.WithRawResponse timeseries() {
            return TokenUsage.this.timeseries.withRawResponse();
        }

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
        public ApiResponse<BinaryResponse> retrieveReport(final UUID organizationId) {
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
        public ApiResponse<BinaryResponse> retrieveReport(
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
        public ApiResponse<BinaryResponse> retrieveReport(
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
        public ApiResponse<BinaryResponse> retrieveReport(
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
    }
}
