// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AiUsageBreakdownResponse;
import cloud.hyperfluid.models.AiUsagePrincipalType;
import cloud.hyperfluid.models.AiUsageSummaryResponse;
import cloud.hyperfluid.models.AiUsageTimeseriesResponse;
import cloud.hyperfluid.models.MetricsRange;
import cloud.hyperfluid.models.ModelSitesResponse;
import cloud.hyperfluid.models.ModelUsage;
import cloud.hyperfluid.models.OrgAiUsageGroupBy;
import cloud.hyperfluid.models.PrincipalUsage;
import cloud.hyperfluid.models.UsageBySiteResponse;
import cloud.hyperfluid.models.UsageSource;
import cloud.hyperfluid.models.UsageSummary;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.time.OffsetDateTime;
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
     * @return the response body
     */
    public ModelSitesResponse listOrganizationInferenceSites(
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
     * @return the response body
     */
    public ModelSitesResponse listOrganizationInferenceSites(
            final UUID organizationId, final String model, final RequestOptions requestOptions) {
        return exchangeListOrganizationInferenceSites(organizationId, model, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ModelSitesResponse> exchangeListOrganizationInferenceSites(
            final UUID organizationId, final String model, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(model, "model");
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
                        .addPathSegments("inference/sites");
        url.addQueryParameter("model", model);
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "401", "403", "500")
                .options(requestOptions)
                .returning(ModelSitesResponse.class);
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
     * @return the response body
     */
    public UsageBySiteResponse retrieveOrganizationInferenceUsageBySite(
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
     * @return the response body
     */
    public UsageBySiteResponse retrieveOrganizationInferenceUsageBySite(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationInferenceUsageBySite(
                        organizationId, from, to, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<UsageBySiteResponse>
            exchangeRetrieveOrganizationInferenceUsageBySite(
                    final UUID organizationId,
                    final OffsetDateTime from,
                    final OffsetDateTime to,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(from, "from");
        Objects.requireNonNull(to, "to");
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
                        .addPathSegments("inference/usage-by-site");
        url.addQueryParameter("from", Utils.serializeQueryParam(from));
        url.addQueryParameter("to", Utils.serializeQueryParam(to));
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "401", "403")
                .options(requestOptions)
                .returning(UsageBySiteResponse.class);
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
     * @return the response body
     */
    public AiUsageBreakdownResponse retrieveOrganizationSapienceAiUsageBreakdown(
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
     * @return the response body
     */
    public AiUsageBreakdownResponse retrieveOrganizationSapienceAiUsageBreakdown(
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
     * @return the response body
     */
    public AiUsageBreakdownResponse retrieveOrganizationSapienceAiUsageBreakdown(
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
     * @return the response body
     */
    public AiUsageBreakdownResponse retrieveOrganizationSapienceAiUsageBreakdown(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final OrgAiUsageGroupBy groupBy,
            final TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationSapienceAiUsageBreakdown(
                        organizationId, from, to, groupBy, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AiUsageBreakdownResponse>
            exchangeRetrieveOrganizationSapienceAiUsageBreakdown(
                    final UUID organizationId,
                    final OffsetDateTime from,
                    final OffsetDateTime to,
                    final OrgAiUsageGroupBy groupBy,
                    final TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions options,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(from, "from");
        Objects.requireNonNull(to, "to");
        Objects.requireNonNull(groupBy, "group_by");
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
                        .addPathSegments("sapience/ai-usage/breakdown");
        url.addQueryParameter("from", Utils.serializeQueryParam(from));
        url.addQueryParameter("to", Utils.serializeQueryParam(to));
        String value3 = options.models().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("models", value3);
        }
        AiUsagePrincipalType value4 = options.principalType().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("principal_type", Utils.serializeQueryParam(value4));
        }
        String value5 = options.principalId().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("principal_id", value5);
        }
        url.addQueryParameter("group_by", Utils.serializeQueryParam(groupBy));
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "401", "403", "503")
                .options(requestOptions)
                .returning(AiUsageBreakdownResponse.class);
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
     * @return the response body
     */
    public AiUsageSummaryResponse retrieveOrganizationSapienceAiUsageSummary(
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
     * @return the response body
     */
    public AiUsageSummaryResponse retrieveOrganizationSapienceAiUsageSummary(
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
     * @return the response body
     */
    public AiUsageSummaryResponse retrieveOrganizationSapienceAiUsageSummary(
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
     * @return the response body
     */
    public AiUsageSummaryResponse retrieveOrganizationSapienceAiUsageSummary(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationSapienceAiUsageSummary(
                        organizationId, from, to, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AiUsageSummaryResponse>
            exchangeRetrieveOrganizationSapienceAiUsageSummary(
                    final UUID organizationId,
                    final OffsetDateTime from,
                    final OffsetDateTime to,
                    final TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions options,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(from, "from");
        Objects.requireNonNull(to, "to");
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
                        .addPathSegments("sapience/ai-usage/summary");
        url.addQueryParameter("from", Utils.serializeQueryParam(from));
        url.addQueryParameter("to", Utils.serializeQueryParam(to));
        String value3 = options.models().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("models", value3);
        }
        AiUsagePrincipalType value4 = options.principalType().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("principal_type", Utils.serializeQueryParam(value4));
        }
        String value5 = options.principalId().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("principal_id", value5);
        }
        Boolean value6 = options.compare().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("compare", Utils.serializeQueryParam(value6));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "401", "403", "503")
                .options(requestOptions)
                .returning(AiUsageSummaryResponse.class);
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
     * @return the response body
     */
    public AiUsageTimeseriesResponse listOrganizationSapienceAiUsageTimeseries(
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
     * @return the response body
     */
    public AiUsageTimeseriesResponse listOrganizationSapienceAiUsageTimeseries(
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
     * @return the response body
     */
    public AiUsageTimeseriesResponse listOrganizationSapienceAiUsageTimeseries(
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
     * @return the response body
     */
    public AiUsageTimeseriesResponse listOrganizationSapienceAiUsageTimeseries(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final OrgAiUsageGroupBy groupBy,
            final TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions options,
            final RequestOptions requestOptions) {
        return exchangeListOrganizationSapienceAiUsageTimeseries(
                        organizationId, from, to, groupBy, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AiUsageTimeseriesResponse>
            exchangeListOrganizationSapienceAiUsageTimeseries(
                    final UUID organizationId,
                    final OffsetDateTime from,
                    final OffsetDateTime to,
                    final OrgAiUsageGroupBy groupBy,
                    final TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions options,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(from, "from");
        Objects.requireNonNull(to, "to");
        Objects.requireNonNull(groupBy, "group_by");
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
                        .addPathSegments("sapience/ai-usage/timeseries");
        url.addQueryParameter("from", Utils.serializeQueryParam(from));
        url.addQueryParameter("to", Utils.serializeQueryParam(to));
        String value3 = options.models().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("models", value3);
        }
        AiUsagePrincipalType value4 = options.principalType().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("principal_type", Utils.serializeQueryParam(value4));
        }
        String value5 = options.principalId().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("principal_id", value5);
        }
        url.addQueryParameter("group_by", Utils.serializeQueryParam(groupBy));
        Integer value7 = options.limit().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value7));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "401", "403", "503")
                .options(requestOptions)
                .returning(AiUsageTimeseriesResponse.class);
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
                .returning(new TypeReference<List<PrincipalUsage>>() {});
    }

    /**
     * Org-wide token totals for the window.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public UsageSummary retrieveSummary(final UUID organizationId) {
        return retrieveSummary(
                organizationId, TokenUsageRetrieveSummaryOptions.none(), RequestOptions.none());
    }

    /**
     * Org-wide token totals for the window.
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
     * Org-wide token totals for the window.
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
     * Org-wide token totals for the window.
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
         * @return the status, headers and body
         */
        public ApiResponse<ModelSitesResponse> listOrganizationInferenceSites(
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
         * @return the status, headers and body
         */
        public ApiResponse<ModelSitesResponse> listOrganizationInferenceSites(
                final UUID organizationId,
                final String model,
                final RequestOptions requestOptions) {
            return TokenUsage.this
                    .exchangeListOrganizationInferenceSites(organizationId, model, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<UsageBySiteResponse> retrieveOrganizationInferenceUsageBySite(
                final UUID organizationId, final OffsetDateTime from, final OffsetDateTime to) {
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
         * @return the status, headers and body
         */
        public ApiResponse<UsageBySiteResponse> retrieveOrganizationInferenceUsageBySite(
                final UUID organizationId,
                final OffsetDateTime from,
                final OffsetDateTime to,
                final RequestOptions requestOptions) {
            return TokenUsage.this
                    .exchangeRetrieveOrganizationInferenceUsageBySite(
                            organizationId, from, to, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<AiUsageBreakdownResponse> retrieveOrganizationSapienceAiUsageBreakdown(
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
         * @return the status, headers and body
         */
        public ApiResponse<AiUsageBreakdownResponse> retrieveOrganizationSapienceAiUsageBreakdown(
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
         * @return the status, headers and body
         */
        public ApiResponse<AiUsageBreakdownResponse> retrieveOrganizationSapienceAiUsageBreakdown(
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
         * @return the status, headers and body
         */
        public ApiResponse<AiUsageBreakdownResponse> retrieveOrganizationSapienceAiUsageBreakdown(
                final UUID organizationId,
                final OffsetDateTime from,
                final OffsetDateTime to,
                final OrgAiUsageGroupBy groupBy,
                final TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions options,
                final RequestOptions requestOptions) {
            return TokenUsage.this
                    .exchangeRetrieveOrganizationSapienceAiUsageBreakdown(
                            organizationId, from, to, groupBy, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<AiUsageSummaryResponse> retrieveOrganizationSapienceAiUsageSummary(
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
         * rollup otherwise (<code>source</code>). On the rollup the error count and the latency
         * figures are <code>null</code>. With <code>compare=true</code>, <code>previous</code>
         * holds the same totals for the window of equal length that ends at <code>from</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<AiUsageSummaryResponse> retrieveOrganizationSapienceAiUsageSummary(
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
         * @return the status, headers and body
         */
        public ApiResponse<AiUsageSummaryResponse> retrieveOrganizationSapienceAiUsageSummary(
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
         * @return the status, headers and body
         */
        public ApiResponse<AiUsageSummaryResponse> retrieveOrganizationSapienceAiUsageSummary(
                final UUID organizationId,
                final OffsetDateTime from,
                final OffsetDateTime to,
                final TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions options,
                final RequestOptions requestOptions) {
            return TokenUsage.this
                    .exchangeRetrieveOrganizationSapienceAiUsageSummary(
                            organizationId, from, to, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<AiUsageTimeseriesResponse> listOrganizationSapienceAiUsageTimeseries(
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
         * @return the status, headers and body
         */
        public ApiResponse<AiUsageTimeseriesResponse> listOrganizationSapienceAiUsageTimeseries(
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
         * @return the status, headers and body
         */
        public ApiResponse<AiUsageTimeseriesResponse> listOrganizationSapienceAiUsageTimeseries(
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
         * @return the status, headers and body
         */
        public ApiResponse<AiUsageTimeseriesResponse> listOrganizationSapienceAiUsageTimeseries(
                final UUID organizationId,
                final OffsetDateTime from,
                final OffsetDateTime to,
                final OrgAiUsageGroupBy groupBy,
                final TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions options,
                final RequestOptions requestOptions) {
            return TokenUsage.this
                    .exchangeListOrganizationSapienceAiUsageTimeseries(
                            organizationId, from, to, groupBy, options, requestOptions)
                    .sendRaw();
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
         * Org-wide token totals for the window.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<UsageSummary> retrieveSummary(final UUID organizationId) {
            return retrieveSummary(
                    organizationId, TokenUsageRetrieveSummaryOptions.none(), RequestOptions.none());
        }

        /**
         * Org-wide token totals for the window.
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
         * Org-wide token totals for the window.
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
         * Org-wide token totals for the window.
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
