// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AiUsageBreakdownResponse;
import cloud.hyperfluid.models.AiUsageSummaryResponse;
import cloud.hyperfluid.models.AiUsageTimeseriesResponse;
import cloud.hyperfluid.models.ModelSitesResponse;
import cloud.hyperfluid.models.ModelUsage;
import cloud.hyperfluid.models.OrgAiUsageGroupBy;
import cloud.hyperfluid.models.PrincipalUsage;
import cloud.hyperfluid.models.UsageBySiteResponse;
import cloud.hyperfluid.models.UsageSummary;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code token_usage} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class TokenUsageAsync {
    private final TokenUsage sync;
    private final WithRawResponse withRawResponse;

    private final TokenUsageTimeseriesAsync timeseries;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public TokenUsageAsync(TokenUsage sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.timeseries = new TokenUsageTimeseriesAsync(sync.timeseries());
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
    public TokenUsageTimeseriesAsync timeseries() {
        return timeseries;
    }

    /**
     * The sites serving a shared model, with their certifications and whether they are the
     * organization's own.
     *
     * <p>The implicit local site is listed when the model runs in the cluster and a local site name
     * is configured. Each site says whether its engines keep the organization's prompt cache apart
     * from other organizations' (<code>cache_isolated</code>, read from the gateway; <code>null
     * </code> when it cannot tell).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param model the {@code model} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<ModelSitesResponse> listOrganizationInferenceSites(
            final UUID organizationId, final String model) {
        return listOrganizationInferenceSites(organizationId, model, RequestOptions.none());
    }

    /**
     * The sites serving a shared model, with their certifications and whether they are the
     * organization's own.
     *
     * <p>The implicit local site is listed when the model runs in the cluster and a local site name
     * is configured. Each site says whether its engines keep the organization's prompt cache apart
     * from other organizations' (<code>cache_isolated</code>, read from the gateway; <code>null
     * </code> when it cannot tell).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param model the {@code model} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ModelSitesResponse> listOrganizationInferenceSites(
            final UUID organizationId, final String model, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationInferenceSites(organizationId, model, requestOptions)
                .sendAsync();
    }

    /**
     * Tokens and requests of the organization per serving site and route reason.
     *
     * <p>Read from the hourly rollup, so it lags by up to an hour and covers up to the last 400
     * days. Usage the gateway did not attribute to a site comes back as a row with neither <code>
     * site</code> nor <code>route_reason</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<UsageBySiteResponse> retrieveOrganizationInferenceUsageBySite(
            final UUID organizationId, final OffsetDateTime from, final OffsetDateTime to) {
        return retrieveOrganizationInferenceUsageBySite(
                organizationId, from, to, RequestOptions.none());
    }

    /**
     * Tokens and requests of the organization per serving site and route reason.
     *
     * <p>Read from the hourly rollup, so it lags by up to an hour and covers up to the last 400
     * days. Usage the gateway did not attribute to a site comes back as a row with neither <code>
     * site</code> nor <code>route_reason</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UsageBySiteResponse> retrieveOrganizationInferenceUsageBySite(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationInferenceUsageBySite(
                        organizationId, from, to, requestOptions)
                .sendAsync();
    }

    /**
     * The organization's AI usage over a window, one row per model or principal.
     *
     * <p>Sorted by total tokens, at most 500 rows.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param groupBy the {@code group_by} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<AiUsageBreakdownResponse> retrieveOrganizationSapienceAiUsageBreakdown(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final OrgAiUsageGroupBy groupBy) {
        return retrieveOrganizationSapienceAiUsageBreakdown(
                organizationId,
                from,
                to,
                groupBy,
                TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions.none(),
                RequestOptions.none());
    }

    /**
     * The organization's AI usage over a window, one row per model or principal.
     *
     * <p>Sorted by total tokens, at most 500 rows.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param groupBy the {@code group_by} required parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<AiUsageBreakdownResponse> retrieveOrganizationSapienceAiUsageBreakdown(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final OrgAiUsageGroupBy groupBy,
            final TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions options) {
        return retrieveOrganizationSapienceAiUsageBreakdown(
                organizationId, from, to, groupBy, options, RequestOptions.none());
    }

    /**
     * The organization's AI usage over a window, one row per model or principal.
     *
     * <p>Sorted by total tokens, at most 500 rows.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param groupBy the {@code group_by} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiUsageBreakdownResponse> retrieveOrganizationSapienceAiUsageBreakdown(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final OrgAiUsageGroupBy groupBy,
            final RequestOptions requestOptions) {
        return retrieveOrganizationSapienceAiUsageBreakdown(
                organizationId,
                from,
                to,
                groupBy,
                TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions.none(),
                requestOptions);
    }

    /**
     * The organization's AI usage over a window, one row per model or principal.
     *
     * <p>Sorted by total tokens, at most 500 rows.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param groupBy the {@code group_by} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiUsageBreakdownResponse> retrieveOrganizationSapienceAiUsageBreakdown(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final OrgAiUsageGroupBy groupBy,
            final TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationSapienceAiUsageBreakdown(
                        organizationId, from, to, groupBy, options, requestOptions)
                .sendAsync();
    }

    /**
     * Totals of the organization's AI usage over a window.
     *
     * <p>Answered from the live metrics store when it holds the whole window, from the hourly
     * rollup otherwise (<code>source</code>). On the rollup the error count and the latency figures
     * are <code>null</code>. With <code>compare=true</code>, <code>previous</code> holds the same
     * totals for the window of equal length that ends at <code>from</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<AiUsageSummaryResponse> retrieveOrganizationSapienceAiUsageSummary(
            final UUID organizationId, final OffsetDateTime from, final OffsetDateTime to) {
        return retrieveOrganizationSapienceAiUsageSummary(
                organizationId,
                from,
                to,
                TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions.none(),
                RequestOptions.none());
    }

    /**
     * Totals of the organization's AI usage over a window.
     *
     * <p>Answered from the live metrics store when it holds the whole window, from the hourly
     * rollup otherwise (<code>source</code>). On the rollup the error count and the latency figures
     * are <code>null</code>. With <code>compare=true</code>, <code>previous</code> holds the same
     * totals for the window of equal length that ends at <code>from</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<AiUsageSummaryResponse> retrieveOrganizationSapienceAiUsageSummary(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions options) {
        return retrieveOrganizationSapienceAiUsageSummary(
                organizationId, from, to, options, RequestOptions.none());
    }

    /**
     * Totals of the organization's AI usage over a window.
     *
     * <p>Answered from the live metrics store when it holds the whole window, from the hourly
     * rollup otherwise (<code>source</code>). On the rollup the error count and the latency figures
     * are <code>null</code>. With <code>compare=true</code>, <code>previous</code> holds the same
     * totals for the window of equal length that ends at <code>from</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiUsageSummaryResponse> retrieveOrganizationSapienceAiUsageSummary(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final RequestOptions requestOptions) {
        return retrieveOrganizationSapienceAiUsageSummary(
                organizationId,
                from,
                to,
                TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions.none(),
                requestOptions);
    }

    /**
     * Totals of the organization's AI usage over a window.
     *
     * <p>Answered from the live metrics store when it holds the whole window, from the hourly
     * rollup otherwise (<code>source</code>). On the rollup the error count and the latency figures
     * are <code>null</code>. With <code>compare=true</code>, <code>previous</code> holds the same
     * totals for the window of equal length that ends at <code>from</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiUsageSummaryResponse> retrieveOrganizationSapienceAiUsageSummary(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationSapienceAiUsageSummary(
                        organizationId, from, to, options, requestOptions)
                .sendAsync();
    }

    /**
     * The organization's AI usage over time, one series per model or principal.
     *
     * <p>The <code>limit</code> largest series by total tokens are returned, the rest summed into
     * one <code>__other__</code> series. Every series has a point for every step, ascending,
     * zero-filled. A point's <code>ts</code> is the start of its step.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param groupBy the {@code group_by} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<AiUsageTimeseriesResponse> listOrganizationSapienceAiUsageTimeseries(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final OrgAiUsageGroupBy groupBy) {
        return listOrganizationSapienceAiUsageTimeseries(
                organizationId,
                from,
                to,
                groupBy,
                TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions.none(),
                RequestOptions.none());
    }

    /**
     * The organization's AI usage over time, one series per model or principal.
     *
     * <p>The <code>limit</code> largest series by total tokens are returned, the rest summed into
     * one <code>__other__</code> series. Every series has a point for every step, ascending,
     * zero-filled. A point's <code>ts</code> is the start of its step.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param groupBy the {@code group_by} required parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<AiUsageTimeseriesResponse> listOrganizationSapienceAiUsageTimeseries(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final OrgAiUsageGroupBy groupBy,
            final TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions options) {
        return listOrganizationSapienceAiUsageTimeseries(
                organizationId, from, to, groupBy, options, RequestOptions.none());
    }

    /**
     * The organization's AI usage over time, one series per model or principal.
     *
     * <p>The <code>limit</code> largest series by total tokens are returned, the rest summed into
     * one <code>__other__</code> series. Every series has a point for every step, ascending,
     * zero-filled. A point's <code>ts</code> is the start of its step.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param groupBy the {@code group_by} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiUsageTimeseriesResponse> listOrganizationSapienceAiUsageTimeseries(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final OrgAiUsageGroupBy groupBy,
            final RequestOptions requestOptions) {
        return listOrganizationSapienceAiUsageTimeseries(
                organizationId,
                from,
                to,
                groupBy,
                TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions.none(),
                requestOptions);
    }

    /**
     * The organization's AI usage over time, one series per model or principal.
     *
     * <p>The <code>limit</code> largest series by total tokens are returned, the rest summed into
     * one <code>__other__</code> series. Every series has a point for every step, ascending,
     * zero-filled. A point's <code>ts</code> is the start of its step.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param groupBy the {@code group_by} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiUsageTimeseriesResponse> listOrganizationSapienceAiUsageTimeseries(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final OrgAiUsageGroupBy groupBy,
            final TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationSapienceAiUsageTimeseries(
                        organizationId, from, to, groupBy, options, requestOptions)
                .sendAsync();
    }

    /**
     * Token totals broken down by model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ModelUsage>> listByModel(final UUID organizationId) {
        return listByModel(
                organizationId, TokenUsageListByModelOptions.none(), RequestOptions.none());
    }

    /**
     * Token totals broken down by model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<ModelUsage>> listByModel(
            final UUID organizationId, final TokenUsageListByModelOptions options) {
        return listByModel(organizationId, options, RequestOptions.none());
    }

    /**
     * Token totals broken down by model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ModelUsage>> listByModel(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listByModel(organizationId, TokenUsageListByModelOptions.none(), requestOptions);
    }

    /**
     * Token totals broken down by model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ModelUsage>> listByModel(
            final UUID organizationId,
            final TokenUsageListByModelOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListByModel(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * Token totals broken down by principal (api key / service account / user).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<PrincipalUsage>> listByPrincipal(final UUID organizationId) {
        return listByPrincipal(
                organizationId, TokenUsageListByPrincipalOptions.none(), RequestOptions.none());
    }

    /**
     * Token totals broken down by principal (api key / service account / user).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<PrincipalUsage>> listByPrincipal(
            final UUID organizationId, final TokenUsageListByPrincipalOptions options) {
        return listByPrincipal(organizationId, options, RequestOptions.none());
    }

    /**
     * Token totals broken down by principal (api key / service account / user).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<PrincipalUsage>> listByPrincipal(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<PrincipalUsage>> listByPrincipal(
            final UUID organizationId,
            final TokenUsageListByPrincipalOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListByPrincipal(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * Org-wide token totals for the window.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<UsageSummary> retrieveSummary(final UUID organizationId) {
        return retrieveSummary(
                organizationId, TokenUsageRetrieveSummaryOptions.none(), RequestOptions.none());
    }

    /**
     * Org-wide token totals for the window.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<UsageSummary> retrieveSummary(
            final UUID organizationId, final TokenUsageRetrieveSummaryOptions options) {
        return retrieveSummary(organizationId, options, RequestOptions.none());
    }

    /**
     * Org-wide token totals for the window.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UsageSummary> retrieveSummary(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieveSummary(
                organizationId, TokenUsageRetrieveSummaryOptions.none(), requestOptions);
    }

    /**
     * Org-wide token totals for the window.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UsageSummary> retrieveSummary(
            final UUID organizationId,
            final TokenUsageRetrieveSummaryOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveSummary(organizationId, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code timeseries} operations.
         *
         * @return the operations
         */
        public TokenUsageTimeseriesAsync.WithRawResponse timeseries() {
            return TokenUsageAsync.this.timeseries.withRawResponse();
        }

        /**
         * The sites serving a shared model, with their certifications and whether they are the
         * organization's own.
         *
         * <p>The implicit local site is listed when the model runs in the cluster and a local site
         * name is configured. Each site says whether its engines keep the organization's prompt
         * cache apart from other organizations' (<code>cache_isolated</code>, read from the
         * gateway; <code>null</code> when it cannot tell).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param model the {@code model} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ModelSitesResponse>> listOrganizationInferenceSites(
                final UUID organizationId, final String model) {
            return listOrganizationInferenceSites(organizationId, model, RequestOptions.none());
        }

        /**
         * The sites serving a shared model, with their certifications and whether they are the
         * organization's own.
         *
         * <p>The implicit local site is listed when the model runs in the cluster and a local site
         * name is configured. Each site says whether its engines keep the organization's prompt
         * cache apart from other organizations' (<code>cache_isolated</code>, read from the
         * gateway; <code>null</code> when it cannot tell).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param model the {@code model} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ModelSitesResponse>> listOrganizationInferenceSites(
                final UUID organizationId,
                final String model,
                final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationInferenceSites(
                            organizationId, model, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Tokens and requests of the organization per serving site and route reason.
         *
         * <p>Read from the hourly rollup, so it lags by up to an hour and covers up to the last 400
         * days. Usage the gateway did not attribute to a site comes back as a row with neither
         * <code>site</code> nor <code>route_reason</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageBySiteResponse>>
                retrieveOrganizationInferenceUsageBySite(
                        final UUID organizationId,
                        final OffsetDateTime from,
                        final OffsetDateTime to) {
            return retrieveOrganizationInferenceUsageBySite(
                    organizationId, from, to, RequestOptions.none());
        }

        /**
         * Tokens and requests of the organization per serving site and route reason.
         *
         * <p>Read from the hourly rollup, so it lags by up to an hour and covers up to the last 400
         * days. Usage the gateway did not attribute to a site comes back as a row with neither
         * <code>site</code> nor <code>route_reason</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageBySiteResponse>>
                retrieveOrganizationInferenceUsageBySite(
                        final UUID organizationId,
                        final OffsetDateTime from,
                        final OffsetDateTime to,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationInferenceUsageBySite(
                            organizationId, from, to, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The organization's AI usage over a window, one row per model or principal.
         *
         * <p>Sorted by total tokens, at most 500 rows.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param groupBy the {@code group_by} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiUsageBreakdownResponse>>
                retrieveOrganizationSapienceAiUsageBreakdown(
                        final UUID organizationId,
                        final OffsetDateTime from,
                        final OffsetDateTime to,
                        final OrgAiUsageGroupBy groupBy) {
            return retrieveOrganizationSapienceAiUsageBreakdown(
                    organizationId,
                    from,
                    to,
                    groupBy,
                    TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The organization's AI usage over a window, one row per model or principal.
         *
         * <p>Sorted by total tokens, at most 500 rows.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param groupBy the {@code group_by} required parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiUsageBreakdownResponse>>
                retrieveOrganizationSapienceAiUsageBreakdown(
                        final UUID organizationId,
                        final OffsetDateTime from,
                        final OffsetDateTime to,
                        final OrgAiUsageGroupBy groupBy,
                        final TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions
                                options) {
            return retrieveOrganizationSapienceAiUsageBreakdown(
                    organizationId, from, to, groupBy, options, RequestOptions.none());
        }

        /**
         * The organization's AI usage over a window, one row per model or principal.
         *
         * <p>Sorted by total tokens, at most 500 rows.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param groupBy the {@code group_by} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiUsageBreakdownResponse>>
                retrieveOrganizationSapienceAiUsageBreakdown(
                        final UUID organizationId,
                        final OffsetDateTime from,
                        final OffsetDateTime to,
                        final OrgAiUsageGroupBy groupBy,
                        final RequestOptions requestOptions) {
            return retrieveOrganizationSapienceAiUsageBreakdown(
                    organizationId,
                    from,
                    to,
                    groupBy,
                    TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions.none(),
                    requestOptions);
        }

        /**
         * The organization's AI usage over a window, one row per model or principal.
         *
         * <p>Sorted by total tokens, at most 500 rows.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param groupBy the {@code group_by} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiUsageBreakdownResponse>>
                retrieveOrganizationSapienceAiUsageBreakdown(
                        final UUID organizationId,
                        final OffsetDateTime from,
                        final OffsetDateTime to,
                        final OrgAiUsageGroupBy groupBy,
                        final TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationSapienceAiUsageBreakdown(
                            organizationId, from, to, groupBy, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Totals of the organization's AI usage over a window.
         *
         * <p>Answered from the live metrics store when it holds the whole window, from the hourly
         * rollup otherwise (<code>source</code>). On the rollup the error count and the latency
         * figures are <code>null</code>. With <code>compare=true</code>, <code>previous</code>
         * holds the same totals for the window of equal length that ends at <code>from</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiUsageSummaryResponse>>
                retrieveOrganizationSapienceAiUsageSummary(
                        final UUID organizationId,
                        final OffsetDateTime from,
                        final OffsetDateTime to) {
            return retrieveOrganizationSapienceAiUsageSummary(
                    organizationId,
                    from,
                    to,
                    TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Totals of the organization's AI usage over a window.
         *
         * <p>Answered from the live metrics store when it holds the whole window, from the hourly
         * rollup otherwise (<code>source</code>). On the rollup the error count and the latency
         * figures are <code>null</code>. With <code>compare=true</code>, <code>previous</code>
         * holds the same totals for the window of equal length that ends at <code>from</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiUsageSummaryResponse>>
                retrieveOrganizationSapienceAiUsageSummary(
                        final UUID organizationId,
                        final OffsetDateTime from,
                        final OffsetDateTime to,
                        final TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions options) {
            return retrieveOrganizationSapienceAiUsageSummary(
                    organizationId, from, to, options, RequestOptions.none());
        }

        /**
         * Totals of the organization's AI usage over a window.
         *
         * <p>Answered from the live metrics store when it holds the whole window, from the hourly
         * rollup otherwise (<code>source</code>). On the rollup the error count and the latency
         * figures are <code>null</code>. With <code>compare=true</code>, <code>previous</code>
         * holds the same totals for the window of equal length that ends at <code>from</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiUsageSummaryResponse>>
                retrieveOrganizationSapienceAiUsageSummary(
                        final UUID organizationId,
                        final OffsetDateTime from,
                        final OffsetDateTime to,
                        final RequestOptions requestOptions) {
            return retrieveOrganizationSapienceAiUsageSummary(
                    organizationId,
                    from,
                    to,
                    TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions.none(),
                    requestOptions);
        }

        /**
         * Totals of the organization's AI usage over a window.
         *
         * <p>Answered from the live metrics store when it holds the whole window, from the hourly
         * rollup otherwise (<code>source</code>). On the rollup the error count and the latency
         * figures are <code>null</code>. With <code>compare=true</code>, <code>previous</code>
         * holds the same totals for the window of equal length that ends at <code>from</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiUsageSummaryResponse>>
                retrieveOrganizationSapienceAiUsageSummary(
                        final UUID organizationId,
                        final OffsetDateTime from,
                        final OffsetDateTime to,
                        final TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationSapienceAiUsageSummary(
                            organizationId, from, to, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The organization's AI usage over time, one series per model or principal.
         *
         * <p>The <code>limit</code> largest series by total tokens are returned, the rest summed
         * into one <code>__other__</code> series. Every series has a point for every step,
         * ascending, zero-filled. A point's <code>ts</code> is the start of its step.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param groupBy the {@code group_by} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiUsageTimeseriesResponse>>
                listOrganizationSapienceAiUsageTimeseries(
                        final UUID organizationId,
                        final OffsetDateTime from,
                        final OffsetDateTime to,
                        final OrgAiUsageGroupBy groupBy) {
            return listOrganizationSapienceAiUsageTimeseries(
                    organizationId,
                    from,
                    to,
                    groupBy,
                    TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The organization's AI usage over time, one series per model or principal.
         *
         * <p>The <code>limit</code> largest series by total tokens are returned, the rest summed
         * into one <code>__other__</code> series. Every series has a point for every step,
         * ascending, zero-filled. A point's <code>ts</code> is the start of its step.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param groupBy the {@code group_by} required parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiUsageTimeseriesResponse>>
                listOrganizationSapienceAiUsageTimeseries(
                        final UUID organizationId,
                        final OffsetDateTime from,
                        final OffsetDateTime to,
                        final OrgAiUsageGroupBy groupBy,
                        final TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions options) {
            return listOrganizationSapienceAiUsageTimeseries(
                    organizationId, from, to, groupBy, options, RequestOptions.none());
        }

        /**
         * The organization's AI usage over time, one series per model or principal.
         *
         * <p>The <code>limit</code> largest series by total tokens are returned, the rest summed
         * into one <code>__other__</code> series. Every series has a point for every step,
         * ascending, zero-filled. A point's <code>ts</code> is the start of its step.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param groupBy the {@code group_by} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiUsageTimeseriesResponse>>
                listOrganizationSapienceAiUsageTimeseries(
                        final UUID organizationId,
                        final OffsetDateTime from,
                        final OffsetDateTime to,
                        final OrgAiUsageGroupBy groupBy,
                        final RequestOptions requestOptions) {
            return listOrganizationSapienceAiUsageTimeseries(
                    organizationId,
                    from,
                    to,
                    groupBy,
                    TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions.none(),
                    requestOptions);
        }

        /**
         * The organization's AI usage over time, one series per model or principal.
         *
         * <p>The <code>limit</code> largest series by total tokens are returned, the rest summed
         * into one <code>__other__</code> series. Every series has a point for every step,
         * ascending, zero-filled. A point's <code>ts</code> is the start of its step.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param groupBy the {@code group_by} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiUsageTimeseriesResponse>>
                listOrganizationSapienceAiUsageTimeseries(
                        final UUID organizationId,
                        final OffsetDateTime from,
                        final OffsetDateTime to,
                        final OrgAiUsageGroupBy groupBy,
                        final TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationSapienceAiUsageTimeseries(
                            organizationId, from, to, groupBy, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Token totals broken down by model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ModelUsage>>> listByModel(
                final UUID organizationId) {
            return listByModel(
                    organizationId, TokenUsageListByModelOptions.none(), RequestOptions.none());
        }

        /**
         * Token totals broken down by model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ModelUsage>>> listByModel(
                final UUID organizationId, final TokenUsageListByModelOptions options) {
            return listByModel(organizationId, options, RequestOptions.none());
        }

        /**
         * Token totals broken down by model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ModelUsage>>> listByModel(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listByModel(organizationId, TokenUsageListByModelOptions.none(), requestOptions);
        }

        /**
         * Token totals broken down by model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ModelUsage>>> listByModel(
                final UUID organizationId,
                final TokenUsageListByModelOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListByModel(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * Token totals broken down by principal (api key / service account / user).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PrincipalUsage>>> listByPrincipal(
                final UUID organizationId) {
            return listByPrincipal(
                    organizationId, TokenUsageListByPrincipalOptions.none(), RequestOptions.none());
        }

        /**
         * Token totals broken down by principal (api key / service account / user).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PrincipalUsage>>> listByPrincipal(
                final UUID organizationId, final TokenUsageListByPrincipalOptions options) {
            return listByPrincipal(organizationId, options, RequestOptions.none());
        }

        /**
         * Token totals broken down by principal (api key / service account / user).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PrincipalUsage>>> listByPrincipal(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PrincipalUsage>>> listByPrincipal(
                final UUID organizationId,
                final TokenUsageListByPrincipalOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListByPrincipal(organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Org-wide token totals for the window.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageSummary>> retrieveSummary(
                final UUID organizationId) {
            return retrieveSummary(
                    organizationId, TokenUsageRetrieveSummaryOptions.none(), RequestOptions.none());
        }

        /**
         * Org-wide token totals for the window.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageSummary>> retrieveSummary(
                final UUID organizationId, final TokenUsageRetrieveSummaryOptions options) {
            return retrieveSummary(organizationId, options, RequestOptions.none());
        }

        /**
         * Org-wide token totals for the window.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageSummary>> retrieveSummary(
                final UUID organizationId, final RequestOptions requestOptions) {
            return retrieveSummary(
                    organizationId, TokenUsageRetrieveSummaryOptions.none(), requestOptions);
        }

        /**
         * Org-wide token totals for the window.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageSummary>> retrieveSummary(
                final UUID organizationId,
                final TokenUsageRetrieveSummaryOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveSummary(organizationId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
