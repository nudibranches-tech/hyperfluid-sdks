// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AnalyticsSummary;
import cloud.hyperfluid.models.AnalyticsTrends;
import cloud.hyperfluid.models.CreateSavedQueryRequest;
import cloud.hyperfluid.models.ExecuteRequest;
import cloud.hyperfluid.models.QueryHistoryEntry;
import cloud.hyperfluid.models.QueryHistoryPage;
import cloud.hyperfluid.models.QueryHistorySort;
import cloud.hyperfluid.models.QueryResult;
import cloud.hyperfluid.models.QueryRun;
import cloud.hyperfluid.models.ResultsPage;
import cloud.hyperfluid.models.SavedQueriesPage;
import cloud.hyperfluid.models.SavedQuery;
import cloud.hyperfluid.models.SavedQuerySort;
import cloud.hyperfluid.models.SortDir;
import cloud.hyperfluid.models.SqlCopilotRequest;
import cloud.hyperfluid.models.SqlCopilotResponse;
import cloud.hyperfluid.models.TagOptions;
import cloud.hyperfluid.models.TinyQueryLimitsResponse;
import cloud.hyperfluid.models.TrinoMetadata;
import cloud.hyperfluid.models.UpdateSavedQueryRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code petite_requete} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class PetiteRequete {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public PetiteRequete(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/slow-queries}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<QueryHistoryEntry> listHarborTinyQueryAnalyticsSlowQueries(final UUID harborId) {
        return listHarborTinyQueryAnalyticsSlowQueries(
                harborId,
                PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/slow-queries}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<QueryHistoryEntry> listHarborTinyQueryAnalyticsSlowQueries(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions options) {
        return listHarborTinyQueryAnalyticsSlowQueries(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/slow-queries}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<QueryHistoryEntry> listHarborTinyQueryAnalyticsSlowQueries(
            final UUID harborId, final RequestOptions requestOptions) {
        return listHarborTinyQueryAnalyticsSlowQueries(
                harborId,
                PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/slow-queries}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<QueryHistoryEntry> listHarborTinyQueryAnalyticsSlowQueries(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions options,
            final RequestOptions requestOptions) {
        return exchangeListHarborTinyQueryAnalyticsSlowQueries(harborId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<QueryHistoryEntry>>
            exchangeListHarborTinyQueryAnalyticsSlowQueries(
                    final UUID harborId,
                    final PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions options,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("tiny-query/analytics/slow-queries");
        String value1 = options.timeRange().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("time_range", value1);
        }
        OffsetDateTime value2 = options.from().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("from", Utils.serializeQueryParam(value2));
        }
        OffsetDateTime value3 = options.to().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("to", Utils.serializeQueryParam(value3));
        }
        UUID value4 = options.dataDockId().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("data_dock_id", Utils.serializeQueryParam(value4));
        }
        Long value5 = options.limit().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value5));
        }
        String value6 = options.sortBy().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("sort_by", value6);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(new TypeReference<List<QueryHistoryEntry>>() {});
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/summary}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public AnalyticsSummary retrieveHarborTinyQueryAnalyticsSummary(final UUID harborId) {
        return retrieveHarborTinyQueryAnalyticsSummary(
                harborId,
                PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/summary}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public AnalyticsSummary retrieveHarborTinyQueryAnalyticsSummary(
            final UUID harborId,
            final PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions options) {
        return retrieveHarborTinyQueryAnalyticsSummary(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/summary}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AnalyticsSummary retrieveHarborTinyQueryAnalyticsSummary(
            final UUID harborId, final RequestOptions requestOptions) {
        return retrieveHarborTinyQueryAnalyticsSummary(
                harborId,
                PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/summary}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AnalyticsSummary retrieveHarborTinyQueryAnalyticsSummary(
            final UUID harborId,
            final PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveHarborTinyQueryAnalyticsSummary(harborId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AnalyticsSummary> exchangeRetrieveHarborTinyQueryAnalyticsSummary(
            final UUID harborId,
            final PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("tiny-query/analytics/summary");
        String value1 = options.timeRange().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("time_range", value1);
        }
        OffsetDateTime value2 = options.from().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("from", Utils.serializeQueryParam(value2));
        }
        OffsetDateTime value3 = options.to().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("to", Utils.serializeQueryParam(value3));
        }
        UUID value4 = options.dataDockId().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("data_dock_id", Utils.serializeQueryParam(value4));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(AnalyticsSummary.class);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/trends}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public AnalyticsTrends listHarborTinyQueryAnalyticsTrends(final UUID harborId) {
        return listHarborTinyQueryAnalyticsTrends(
                harborId,
                PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/trends}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public AnalyticsTrends listHarborTinyQueryAnalyticsTrends(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions options) {
        return listHarborTinyQueryAnalyticsTrends(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/trends}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AnalyticsTrends listHarborTinyQueryAnalyticsTrends(
            final UUID harborId, final RequestOptions requestOptions) {
        return listHarborTinyQueryAnalyticsTrends(
                harborId,
                PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/trends}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AnalyticsTrends listHarborTinyQueryAnalyticsTrends(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListHarborTinyQueryAnalyticsTrends(harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AnalyticsTrends> exchangeListHarborTinyQueryAnalyticsTrends(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("tiny-query/analytics/trends");
        String value1 = options.timeRange().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("time_range", value1);
        }
        OffsetDateTime value2 = options.from().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("from", Utils.serializeQueryParam(value2));
        }
        OffsetDateTime value3 = options.to().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("to", Utils.serializeQueryParam(value3));
        }
        UUID value4 = options.dataDockId().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("data_dock_id", Utils.serializeQueryParam(value4));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(AnalyticsTrends.class);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/history}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public PetiteRequeteListHarborTinyQueryHistoryPage listHarborTinyQueryHistory(
            final UUID harborId) {
        return listHarborTinyQueryHistory(
                harborId,
                PetiteRequeteListHarborTinyQueryHistoryOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/history}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public PetiteRequeteListHarborTinyQueryHistoryPage listHarborTinyQueryHistory(
            final UUID harborId, final PetiteRequeteListHarborTinyQueryHistoryOptions options) {
        return listHarborTinyQueryHistory(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/history}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public PetiteRequeteListHarborTinyQueryHistoryPage listHarborTinyQueryHistory(
            final UUID harborId, final RequestOptions requestOptions) {
        return listHarborTinyQueryHistory(
                harborId, PetiteRequeteListHarborTinyQueryHistoryOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/history}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public PetiteRequeteListHarborTinyQueryHistoryPage listHarborTinyQueryHistory(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryHistoryOptions options,
            final RequestOptions requestOptions) {
        return pageOfListHarborTinyQueryHistory(
                exchangeListHarborTinyQueryHistory(harborId, options, requestOptions).send(),
                harborId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<QueryHistoryPage> exchangeListHarborTinyQueryHistory(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryHistoryOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("tiny-query/history");
        UUID value1 = options.dataDockId().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("data_dock_id", Utils.serializeQueryParam(value1));
        }
        String value2 = options.status().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("status", value2);
        }
        String value3 = options.statementType().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("statement_type", value3);
        }
        String value4 = options.search().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("search", value4);
        }
        UUID value5 = options.scheduledQueryId().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("scheduled_query_id", Utils.serializeQueryParam(value5));
        }
        QueryHistorySort value6 = options.sort().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("sort", Utils.serializeQueryParam(value6));
        }
        SortDir value7 = options.dir().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("dir", Utils.serializeQueryParam(value7));
        }
        Long value8 = options.page().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("page", Utils.serializeQueryParam(value8));
        }
        Long value9 = options.perPage().orElse(null);
        if (value9 != null) {
            url.addQueryParameter("per_page", Utils.serializeQueryParam(value9));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(QueryHistoryPage.class);
    }

    private PetiteRequeteListHarborTinyQueryHistoryPage pageOfListHarborTinyQueryHistory(
            QueryHistoryPage response,
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryHistoryOptions options,
            final RequestOptions requestOptions) {
        List<QueryHistoryEntry> items = itemsOfListHarborTinyQueryHistory(response);
        Long next = nextOfListHarborTinyQueryHistory(response, items, options.page().orElse(0L));
        return new PetiteRequeteListHarborTinyQueryHistoryPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listHarborTinyQueryHistory(
                                        harborId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    static List<QueryHistoryEntry> itemsOfListHarborTinyQueryHistory(QueryHistoryPage response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfListHarborTinyQueryHistory(
            QueryHistoryPage response, List<QueryHistoryEntry> items, Long current) {
        if (items.isEmpty()) {
            return null;
        }
        return current + 1;
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/limits}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public TinyQueryLimitsResponse listHarborTinyQueryLimits(final UUID harborId) {
        return listHarborTinyQueryLimits(harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/limits}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public TinyQueryLimitsResponse listHarborTinyQueryLimits(
            final UUID harborId, final RequestOptions requestOptions) {
        return exchangeListHarborTinyQueryLimits(harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<TinyQueryLimitsResponse> exchangeListHarborTinyQueryLimits(
            final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("tiny-query/limits")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(TinyQueryLimitsResponse.class);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/queries}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public PetiteRequeteListHarborTinyQueryQueriesPage listHarborTinyQueryQueries(
            final UUID harborId) {
        return listHarborTinyQueryQueries(
                harborId,
                PetiteRequeteListHarborTinyQueryQueriesOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/queries}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public PetiteRequeteListHarborTinyQueryQueriesPage listHarborTinyQueryQueries(
            final UUID harborId, final PetiteRequeteListHarborTinyQueryQueriesOptions options) {
        return listHarborTinyQueryQueries(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/queries}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public PetiteRequeteListHarborTinyQueryQueriesPage listHarborTinyQueryQueries(
            final UUID harborId, final RequestOptions requestOptions) {
        return listHarborTinyQueryQueries(
                harborId, PetiteRequeteListHarborTinyQueryQueriesOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/queries}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public PetiteRequeteListHarborTinyQueryQueriesPage listHarborTinyQueryQueries(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryQueriesOptions options,
            final RequestOptions requestOptions) {
        return pageOfListHarborTinyQueryQueries(
                exchangeListHarborTinyQueryQueries(harborId, options, requestOptions).send(),
                harborId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<SavedQueriesPage> exchangeListHarborTinyQueryQueries(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryQueriesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("tiny-query/queries");
        UUID value1 = options.dataDockId().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("data_dock_id", Utils.serializeQueryParam(value1));
        }
        String value2 = options.visibility().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("visibility", value2);
        }
        String value3 = options.search().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("search", value3);
        }
        Boolean value4 = options.mine().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("mine", Utils.serializeQueryParam(value4));
        }
        Boolean value5 = options.scheduled().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("scheduled", Utils.serializeQueryParam(value5));
        }
        Boolean value6 = options.failing().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("failing", Utils.serializeQueryParam(value6));
        }
        Boolean value7 = options.suspended().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("suspended", Utils.serializeQueryParam(value7));
        }
        Boolean value8 = options.neverRun().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("never_run", Utils.serializeQueryParam(value8));
        }
        SavedQuerySort value9 = options.sort().orElse(null);
        if (value9 != null) {
            url.addQueryParameter("sort", Utils.serializeQueryParam(value9));
        }
        SortDir value10 = options.dir().orElse(null);
        if (value10 != null) {
            url.addQueryParameter("dir", Utils.serializeQueryParam(value10));
        }
        Long value11 = options.page().orElse(null);
        if (value11 != null) {
            url.addQueryParameter("page", Utils.serializeQueryParam(value11));
        }
        Long value12 = options.limit().orElse(null);
        if (value12 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value12));
        }
        List<String> value13 = options.tags().orElse(null);
        if (value13 != null) {
            Utils.addExplodedQueryParameter(url, "tags", value13);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(SavedQueriesPage.class);
    }

    private PetiteRequeteListHarborTinyQueryQueriesPage pageOfListHarborTinyQueryQueries(
            SavedQueriesPage response,
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryQueriesOptions options,
            final RequestOptions requestOptions) {
        List<SavedQuery> items = itemsOfListHarborTinyQueryQueries(response);
        Long next = nextOfListHarborTinyQueryQueries(response, items, options.page().orElse(0L));
        return new PetiteRequeteListHarborTinyQueryQueriesPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listHarborTinyQueryQueries(
                                        harborId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    static List<SavedQuery> itemsOfListHarborTinyQueryQueries(SavedQueriesPage response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfListHarborTinyQueryQueries(
            SavedQueriesPage response, List<SavedQuery> items, Long current) {
        if (items.isEmpty()) {
            return null;
        }
        return current + 1;
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/queries/tags}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public TagOptions listHarborTinyQueryQueriesTags(final UUID harborId) {
        return listHarborTinyQueryQueriesTags(
                harborId,
                PetiteRequeteListHarborTinyQueryQueriesTagsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/queries/tags}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public TagOptions listHarborTinyQueryQueriesTags(
            final UUID harborId, final PetiteRequeteListHarborTinyQueryQueriesTagsOptions options) {
        return listHarborTinyQueryQueriesTags(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/queries/tags}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public TagOptions listHarborTinyQueryQueriesTags(
            final UUID harborId, final RequestOptions requestOptions) {
        return listHarborTinyQueryQueriesTags(
                harborId,
                PetiteRequeteListHarborTinyQueryQueriesTagsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/queries/tags}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public TagOptions listHarborTinyQueryQueriesTags(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryQueriesTagsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListHarborTinyQueryQueriesTags(harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<TagOptions> exchangeListHarborTinyQueryQueriesTags(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryQueriesTagsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("tiny-query/queries/tags");
        Boolean value1 = options.scheduled().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("scheduled", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(TagOptions.class);
    }

    /**
     * NL → SQL. The schema grounding is fetched with the *caller's* JWT (same trust boundary as the
     * SQL editor and <code>execute_query_handler</code>). Unlike the dashboards copilot, the result
     * is not restricted to SELECT — Tiny Query is a general SQL IDE — and it lands in the editor as
     * a draft; running it is still a separate, explicit action. One repair round if the generated
     * SQL fails schema validation (<code>TinyQueryService::validate_sql</code>, a non-executing
     * <code>EXPLAIN (TYPE VALIDATE)</code>), so a hallucinated table/column name is corrected — or
     * clearly still wrong — before the caller sees it, rather than silently returned.
     *
     * @param sqlCopilotRequest the request body
     * @return the response body
     */
    public SqlCopilotResponse tinyQueryCopilotGenerate(final SqlCopilotRequest sqlCopilotRequest) {
        return tinyQueryCopilotGenerate(sqlCopilotRequest, RequestOptions.none());
    }

    /**
     * NL → SQL. The schema grounding is fetched with the *caller's* JWT (same trust boundary as the
     * SQL editor and <code>execute_query_handler</code>). Unlike the dashboards copilot, the result
     * is not restricted to SELECT — Tiny Query is a general SQL IDE — and it lands in the editor as
     * a draft; running it is still a separate, explicit action. One repair round if the generated
     * SQL fails schema validation (<code>TinyQueryService::validate_sql</code>, a non-executing
     * <code>EXPLAIN (TYPE VALIDATE)</code>), so a hallucinated table/column name is corrected — or
     * clearly still wrong — before the caller sees it, rather than silently returned.
     *
     * @param sqlCopilotRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SqlCopilotResponse tinyQueryCopilotGenerate(
            final SqlCopilotRequest sqlCopilotRequest, final RequestOptions requestOptions) {
        return exchangeTinyQueryCopilotGenerate(sqlCopilotRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SqlCopilotResponse> exchangeTinyQueryCopilotGenerate(
            final SqlCopilotRequest sqlCopilotRequest, final RequestOptions requestOptions) {
        Objects.requireNonNull(sqlCopilotRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/tiny-query/copilot/generate")
                        .build();
        return client.call("POST", url)
                .json(sqlCopilotRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "500")
                .options(requestOptions)
                .returning(SqlCopilotResponse.class);
    }

    /**
     * Run a query and wait for its result
     *
     * <p>The request stays silent for the whole run, so a gateway idle timeout (300 s on Cilium)
     * cuts off a longer one: start those with <code>POST /api/v1/tiny-query/runs</code> and poll
     * instead.
     *
     * @param executeRequest the request body
     * @return the response body
     */
    public QueryResult tinyQueryExecute(final ExecuteRequest executeRequest) {
        return tinyQueryExecute(executeRequest, RequestOptions.none());
    }

    /**
     * Run a query and wait for its result
     *
     * <p>The request stays silent for the whole run, so a gateway idle timeout (300 s on Cilium)
     * cuts off a longer one: start those with <code>POST /api/v1/tiny-query/runs</code> and poll
     * instead.
     *
     * @param executeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public QueryResult tinyQueryExecute(
            final ExecuteRequest executeRequest, final RequestOptions requestOptions) {
        return exchangeTinyQueryExecute(executeRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<QueryResult> exchangeTinyQueryExecute(
            final ExecuteRequest executeRequest, final RequestOptions requestOptions) {
        Objects.requireNonNull(executeRequest, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/tiny-query/execute").build();
        return client.call("POST", url)
                .json(executeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409", "500")
                .options(requestOptions)
                .returning(QueryResult.class);
    }

    /**
     * A single run's full detail, including its (possibly truncated) output — unlike the list
     * endpoint, which never selects <code>result_data</code> to stay light for the interactive
     * History tab. Org-scoped, not restricted to the entry's own <code>user_id</code>: a scheduled
     * run executes under the schedule's owner, not necessarily the viewer, and anyone who can see
     * the scheduled query on the Data Engineering list can already see that it ran.
     *
     * @param historyId the {@code history_id} path parameter
     * @return the response body
     */
    public QueryHistoryEntry retrieveTinyQueryHistory(final UUID historyId) {
        return retrieveTinyQueryHistory(historyId, RequestOptions.none());
    }

    /**
     * A single run's full detail, including its (possibly truncated) output — unlike the list
     * endpoint, which never selects <code>result_data</code> to stay light for the interactive
     * History tab. Org-scoped, not restricted to the entry's own <code>user_id</code>: a scheduled
     * run executes under the schedule's owner, not necessarily the viewer, and anyone who can see
     * the scheduled query on the Data Engineering list can already see that it ran.
     *
     * @param historyId the {@code history_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public QueryHistoryEntry retrieveTinyQueryHistory(
            final UUID historyId, final RequestOptions requestOptions) {
        return exchangeRetrieveTinyQueryHistory(historyId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<QueryHistoryEntry> exchangeRetrieveTinyQueryHistory(
            final UUID historyId, final RequestOptions requestOptions) {
        Objects.requireNonNull(historyId, "history_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/tiny-query/history")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "history_id",
                                        Utils.encodePathParam(
                                                "history_id", historyId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(QueryHistoryEntry.class);
    }

    /**
     * Cancel a running query by its history id — the <code>query_id</code> the caller sent to
     * <code>/execute</code>, so it is known while the query runs.
     *
     * @param historyId the {@code history_id} path parameter
     */
    public void cancelTinyQueryHistory(final UUID historyId) {
        cancelTinyQueryHistory(historyId, RequestOptions.none());
    }

    /**
     * Cancel a running query by its history id — the <code>query_id</code> the caller sent to
     * <code>/execute</code>, so it is known while the query runs.
     *
     * @param historyId the {@code history_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void cancelTinyQueryHistory(final UUID historyId, final RequestOptions requestOptions) {
        exchangeCancelTinyQueryHistory(historyId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCancelTinyQueryHistory(
            final UUID historyId, final RequestOptions requestOptions) {
        Objects.requireNonNull(historyId, "history_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/tiny-query/history")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "history_id",
                                        Utils.encodePathParam(
                                                "history_id", historyId, "simple", false)))
                        .addPathSegments("cancel")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/v1/tiny-query/queries}.
     *
     * @param createSavedQueryRequest the request body
     * @return the response body
     */
    public SavedQuery createTinyQueryQuery(final CreateSavedQueryRequest createSavedQueryRequest) {
        return createTinyQueryQuery(createSavedQueryRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/tiny-query/queries}.
     *
     * @param createSavedQueryRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SavedQuery createTinyQueryQuery(
            final CreateSavedQueryRequest createSavedQueryRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateTinyQueryQuery(createSavedQueryRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SavedQuery> exchangeCreateTinyQueryQuery(
            final CreateSavedQueryRequest createSavedQueryRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(createSavedQueryRequest, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/tiny-query/queries").build();
        return client.call("POST", url)
                .json(createSavedQueryRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(SavedQuery.class);
    }

    /**
     * {@code GET /api/v1/tiny-query/queries/{query_id}}.
     *
     * @param queryId the {@code query_id} path parameter
     * @return the response body
     */
    public SavedQuery retrieveTinyQueryQuery(final UUID queryId) {
        return retrieveTinyQueryQuery(queryId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/tiny-query/queries/{query_id}}.
     *
     * @param queryId the {@code query_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SavedQuery retrieveTinyQueryQuery(
            final UUID queryId, final RequestOptions requestOptions) {
        return exchangeRetrieveTinyQueryQuery(queryId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SavedQuery> exchangeRetrieveTinyQueryQuery(
            final UUID queryId, final RequestOptions requestOptions) {
        Objects.requireNonNull(queryId, "query_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/tiny-query/queries")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "query_id",
                                        Utils.encodePathParam(
                                                "query_id", queryId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(SavedQuery.class);
    }

    /**
     * {@code PUT /api/v1/tiny-query/queries/{query_id}}.
     *
     * @param queryId the {@code query_id} path parameter
     * @param updateSavedQueryRequest the request body
     * @return the response body
     */
    public SavedQuery updateTinyQueryQuery(
            final UUID queryId, final UpdateSavedQueryRequest updateSavedQueryRequest) {
        return updateTinyQueryQuery(queryId, updateSavedQueryRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/tiny-query/queries/{query_id}}.
     *
     * @param queryId the {@code query_id} path parameter
     * @param updateSavedQueryRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SavedQuery updateTinyQueryQuery(
            final UUID queryId,
            final UpdateSavedQueryRequest updateSavedQueryRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateTinyQueryQuery(queryId, updateSavedQueryRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SavedQuery> exchangeUpdateTinyQueryQuery(
            final UUID queryId,
            final UpdateSavedQueryRequest updateSavedQueryRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(queryId, "query_id");
        Objects.requireNonNull(updateSavedQueryRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/tiny-query/queries")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "query_id",
                                        Utils.encodePathParam(
                                                "query_id", queryId, "simple", false)))
                        .build();
        return client.call("PUT", url)
                .json(updateSavedQueryRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(SavedQuery.class);
    }

    /**
     * {@code DELETE /api/v1/tiny-query/queries/{query_id}}.
     *
     * @param queryId the {@code query_id} path parameter
     */
    public void deleteTinyQueryQuery(final UUID queryId) {
        deleteTinyQueryQuery(queryId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/tiny-query/queries/{query_id}}.
     *
     * @param queryId the {@code query_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteTinyQueryQuery(final UUID queryId, final RequestOptions requestOptions) {
        exchangeDeleteTinyQueryQuery(queryId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteTinyQueryQuery(
            final UUID queryId, final RequestOptions requestOptions) {
        Objects.requireNonNull(queryId, "query_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/tiny-query/queries")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "query_id",
                                        Utils.encodePathParam(
                                                "query_id", queryId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Executes a scheduled query's SQL on demand, under the *caller's* own session (same trust
     * boundary as <code>execute_query_handler</code>) — not the schedule owner's identity, so this
     * never depends on the owner having granted background execution. Writes to <code>query_history
     * </code> like any run (visible in the run-history detail view, output included) but never
     * updates the schedule's own tracked health.
     *
     * @param queryId the {@code query_id} path parameter
     * @return the response body
     */
    public QueryResult runTinyQueryQuery(final UUID queryId) {
        return runTinyQueryQuery(queryId, RequestOptions.none());
    }

    /**
     * Executes a scheduled query's SQL on demand, under the *caller's* own session (same trust
     * boundary as <code>execute_query_handler</code>) — not the schedule owner's identity, so this
     * never depends on the owner having granted background execution. Writes to <code>query_history
     * </code> like any run (visible in the run-history detail view, output included) but never
     * updates the schedule's own tracked health.
     *
     * @param queryId the {@code query_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public QueryResult runTinyQueryQuery(final UUID queryId, final RequestOptions requestOptions) {
        return exchangeRunTinyQueryQuery(queryId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<QueryResult> exchangeRunTinyQueryQuery(
            final UUID queryId, final RequestOptions requestOptions) {
        Objects.requireNonNull(queryId, "query_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/tiny-query/queries")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "query_id",
                                        Utils.encodePathParam(
                                                "query_id", queryId, "simple", false)))
                        .addPathSegments("run")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(QueryResult.class);
    }

    /**
     * {@code GET /api/v1/tiny-query/results/{query_id}}.
     *
     * @param queryId the {@code query_id} path parameter
     * @return the response body
     */
    public ResultsPage retrieveTinyQueryResult(final UUID queryId) {
        return retrieveTinyQueryResult(
                queryId, PetiteRequeteRetrieveTinyQueryResultOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/tiny-query/results/{query_id}}.
     *
     * @param queryId the {@code query_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResultsPage retrieveTinyQueryResult(
            final UUID queryId, final PetiteRequeteRetrieveTinyQueryResultOptions options) {
        return retrieveTinyQueryResult(queryId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/tiny-query/results/{query_id}}.
     *
     * @param queryId the {@code query_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResultsPage retrieveTinyQueryResult(
            final UUID queryId, final RequestOptions requestOptions) {
        return retrieveTinyQueryResult(
                queryId, PetiteRequeteRetrieveTinyQueryResultOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/tiny-query/results/{query_id}}.
     *
     * @param queryId the {@code query_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResultsPage retrieveTinyQueryResult(
            final UUID queryId,
            final PetiteRequeteRetrieveTinyQueryResultOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveTinyQueryResult(queryId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ResultsPage> exchangeRetrieveTinyQueryResult(
            final UUID queryId,
            final PetiteRequeteRetrieveTinyQueryResultOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(queryId, "query_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/tiny-query/results")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "query_id",
                                        Utils.encodePathParam(
                                                "query_id", queryId, "simple", false)));
        Long value1 = options.offset().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("offset", Utils.serializeQueryParam(value1));
        }
        Long value2 = options.limit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(ResultsPage.class);
    }

    /**
     * Start a query run
     *
     * <p>Answers at once with the run's id; poll <code>GET /api/v1/tiny-query/runs/{query_id}
     * </code> for its outcome. Takes the same body as <code>POST /api/v1/tiny-query/execute</code>.
     *
     * @param executeRequest the request body
     * @return the response body
     */
    public QueryRun createTinyQueryRun(final ExecuteRequest executeRequest) {
        return createTinyQueryRun(executeRequest, RequestOptions.none());
    }

    /**
     * Start a query run
     *
     * <p>Answers at once with the run's id; poll <code>GET /api/v1/tiny-query/runs/{query_id}
     * </code> for its outcome. Takes the same body as <code>POST /api/v1/tiny-query/execute</code>.
     *
     * @param executeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public QueryRun createTinyQueryRun(
            final ExecuteRequest executeRequest, final RequestOptions requestOptions) {
        return exchangeCreateTinyQueryRun(executeRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<QueryRun> exchangeCreateTinyQueryRun(
            final ExecuteRequest executeRequest, final RequestOptions requestOptions) {
        Objects.requireNonNull(executeRequest, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/tiny-query/runs").build();
        return client.call("POST", url)
                .json(executeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409")
                .options(requestOptions)
                .returning(QueryRun.class);
    }

    /**
     * Poll a query run
     *
     * <p>Waits up to <code>wait_seconds</code> for the run to end, then answers where it stands:
     * <code>running</code>, <code>completed</code> with the first page of rows, or <code>failed
     * </code> with the status and message <code>POST /api/v1/tiny-query/execute</code> would have
     * returned.
     *
     * @param queryId the {@code query_id} path parameter
     * @return the response body
     */
    public QueryRun retrieveTinyQueryRun(final UUID queryId) {
        return retrieveTinyQueryRun(
                queryId, PetiteRequeteRetrieveTinyQueryRunOptions.none(), RequestOptions.none());
    }

    /**
     * Poll a query run
     *
     * <p>Waits up to <code>wait_seconds</code> for the run to end, then answers where it stands:
     * <code>running</code>, <code>completed</code> with the first page of rows, or <code>failed
     * </code> with the status and message <code>POST /api/v1/tiny-query/execute</code> would have
     * returned.
     *
     * @param queryId the {@code query_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public QueryRun retrieveTinyQueryRun(
            final UUID queryId, final PetiteRequeteRetrieveTinyQueryRunOptions options) {
        return retrieveTinyQueryRun(queryId, options, RequestOptions.none());
    }

    /**
     * Poll a query run
     *
     * <p>Waits up to <code>wait_seconds</code> for the run to end, then answers where it stands:
     * <code>running</code>, <code>completed</code> with the first page of rows, or <code>failed
     * </code> with the status and message <code>POST /api/v1/tiny-query/execute</code> would have
     * returned.
     *
     * @param queryId the {@code query_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public QueryRun retrieveTinyQueryRun(final UUID queryId, final RequestOptions requestOptions) {
        return retrieveTinyQueryRun(
                queryId, PetiteRequeteRetrieveTinyQueryRunOptions.none(), requestOptions);
    }

    /**
     * Poll a query run
     *
     * <p>Waits up to <code>wait_seconds</code> for the run to end, then answers where it stands:
     * <code>running</code>, <code>completed</code> with the first page of rows, or <code>failed
     * </code> with the status and message <code>POST /api/v1/tiny-query/execute</code> would have
     * returned.
     *
     * @param queryId the {@code query_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public QueryRun retrieveTinyQueryRun(
            final UUID queryId,
            final PetiteRequeteRetrieveTinyQueryRunOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveTinyQueryRun(queryId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<QueryRun> exchangeRetrieveTinyQueryRun(
            final UUID queryId,
            final PetiteRequeteRetrieveTinyQueryRunOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(queryId, "query_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/tiny-query/runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "query_id",
                                        Utils.encodePathParam(
                                                "query_id", queryId, "simple", false)));
        Long value1 = options.waitSeconds().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("wait_seconds", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(QueryRun.class);
    }

    /**
     * {@code GET /api/v1/tiny-query/schema/{data_dock_id}}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body
     */
    public TrinoMetadata retrieveTinyQuerySchema(final UUID dataDockId) {
        return retrieveTinyQuerySchema(
                dataDockId,
                PetiteRequeteRetrieveTinyQuerySchemaOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/tiny-query/schema/{data_dock_id}}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public TrinoMetadata retrieveTinyQuerySchema(
            final UUID dataDockId, final PetiteRequeteRetrieveTinyQuerySchemaOptions options) {
        return retrieveTinyQuerySchema(dataDockId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/tiny-query/schema/{data_dock_id}}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public TrinoMetadata retrieveTinyQuerySchema(
            final UUID dataDockId, final RequestOptions requestOptions) {
        return retrieveTinyQuerySchema(
                dataDockId, PetiteRequeteRetrieveTinyQuerySchemaOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/tiny-query/schema/{data_dock_id}}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public TrinoMetadata retrieveTinyQuerySchema(
            final UUID dataDockId,
            final PetiteRequeteRetrieveTinyQuerySchemaOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveTinyQuerySchema(dataDockId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<TrinoMetadata> exchangeRetrieveTinyQuerySchema(
            final UUID dataDockId,
            final PetiteRequeteRetrieveTinyQuerySchemaOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataDockId, "data_dock_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/tiny-query/schema")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_dock_id",
                                        Utils.encodePathParam(
                                                "data_dock_id", dataDockId, "simple", false)));
        Boolean value1 = options.refresh().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("refresh", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(TrinoMetadata.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/slow-queries}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<QueryHistoryEntry>> listHarborTinyQueryAnalyticsSlowQueries(
                final UUID harborId) {
            return listHarborTinyQueryAnalyticsSlowQueries(
                    harborId,
                    PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/slow-queries}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<QueryHistoryEntry>> listHarborTinyQueryAnalyticsSlowQueries(
                final UUID harborId,
                final PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions options) {
            return listHarborTinyQueryAnalyticsSlowQueries(
                    harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/slow-queries}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<QueryHistoryEntry>> listHarborTinyQueryAnalyticsSlowQueries(
                final UUID harborId, final RequestOptions requestOptions) {
            return listHarborTinyQueryAnalyticsSlowQueries(
                    harborId,
                    PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/slow-queries}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<QueryHistoryEntry>> listHarborTinyQueryAnalyticsSlowQueries(
                final UUID harborId,
                final PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions options,
                final RequestOptions requestOptions) {
            return PetiteRequete.this
                    .exchangeListHarborTinyQueryAnalyticsSlowQueries(
                            harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/summary}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AnalyticsSummary> retrieveHarborTinyQueryAnalyticsSummary(
                final UUID harborId) {
            return retrieveHarborTinyQueryAnalyticsSummary(
                    harborId,
                    PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/summary}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<AnalyticsSummary> retrieveHarborTinyQueryAnalyticsSummary(
                final UUID harborId,
                final PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions options) {
            return retrieveHarborTinyQueryAnalyticsSummary(
                    harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/summary}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AnalyticsSummary> retrieveHarborTinyQueryAnalyticsSummary(
                final UUID harborId, final RequestOptions requestOptions) {
            return retrieveHarborTinyQueryAnalyticsSummary(
                    harborId,
                    PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/summary}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AnalyticsSummary> retrieveHarborTinyQueryAnalyticsSummary(
                final UUID harborId,
                final PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions options,
                final RequestOptions requestOptions) {
            return PetiteRequete.this
                    .exchangeRetrieveHarborTinyQueryAnalyticsSummary(
                            harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/trends}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AnalyticsTrends> listHarborTinyQueryAnalyticsTrends(
                final UUID harborId) {
            return listHarborTinyQueryAnalyticsTrends(
                    harborId,
                    PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/trends}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<AnalyticsTrends> listHarborTinyQueryAnalyticsTrends(
                final UUID harborId,
                final PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions options) {
            return listHarborTinyQueryAnalyticsTrends(harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/trends}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AnalyticsTrends> listHarborTinyQueryAnalyticsTrends(
                final UUID harborId, final RequestOptions requestOptions) {
            return listHarborTinyQueryAnalyticsTrends(
                    harborId,
                    PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/trends}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AnalyticsTrends> listHarborTinyQueryAnalyticsTrends(
                final UUID harborId,
                final PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions options,
                final RequestOptions requestOptions) {
            return PetiteRequete.this
                    .exchangeListHarborTinyQueryAnalyticsTrends(harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/history}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<PetiteRequeteListHarborTinyQueryHistoryPage> listHarborTinyQueryHistory(
                final UUID harborId) {
            return listHarborTinyQueryHistory(
                    harborId,
                    PetiteRequeteListHarborTinyQueryHistoryOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/history}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<PetiteRequeteListHarborTinyQueryHistoryPage> listHarborTinyQueryHistory(
                final UUID harborId, final PetiteRequeteListHarborTinyQueryHistoryOptions options) {
            return listHarborTinyQueryHistory(harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/history}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<PetiteRequeteListHarborTinyQueryHistoryPage> listHarborTinyQueryHistory(
                final UUID harborId, final RequestOptions requestOptions) {
            return listHarborTinyQueryHistory(
                    harborId,
                    PetiteRequeteListHarborTinyQueryHistoryOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/history}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<PetiteRequeteListHarborTinyQueryHistoryPage> listHarborTinyQueryHistory(
                final UUID harborId,
                final PetiteRequeteListHarborTinyQueryHistoryOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<QueryHistoryPage> response =
                    exchangeListHarborTinyQueryHistory(harborId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListHarborTinyQueryHistory(
                            response.body(), harborId, options, requestOptions));
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/limits}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<TinyQueryLimitsResponse> listHarborTinyQueryLimits(final UUID harborId) {
            return listHarborTinyQueryLimits(harborId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/limits}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<TinyQueryLimitsResponse> listHarborTinyQueryLimits(
                final UUID harborId, final RequestOptions requestOptions) {
            return PetiteRequete.this
                    .exchangeListHarborTinyQueryLimits(harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/queries}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<PetiteRequeteListHarborTinyQueryQueriesPage> listHarborTinyQueryQueries(
                final UUID harborId) {
            return listHarborTinyQueryQueries(
                    harborId,
                    PetiteRequeteListHarborTinyQueryQueriesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/queries}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<PetiteRequeteListHarborTinyQueryQueriesPage> listHarborTinyQueryQueries(
                final UUID harborId, final PetiteRequeteListHarborTinyQueryQueriesOptions options) {
            return listHarborTinyQueryQueries(harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/queries}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<PetiteRequeteListHarborTinyQueryQueriesPage> listHarborTinyQueryQueries(
                final UUID harborId, final RequestOptions requestOptions) {
            return listHarborTinyQueryQueries(
                    harborId,
                    PetiteRequeteListHarborTinyQueryQueriesOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/queries}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<PetiteRequeteListHarborTinyQueryQueriesPage> listHarborTinyQueryQueries(
                final UUID harborId,
                final PetiteRequeteListHarborTinyQueryQueriesOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<SavedQueriesPage> response =
                    exchangeListHarborTinyQueryQueries(harborId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListHarborTinyQueryQueries(
                            response.body(), harborId, options, requestOptions));
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/queries/tags}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<TagOptions> listHarborTinyQueryQueriesTags(final UUID harborId) {
            return listHarborTinyQueryQueriesTags(
                    harborId,
                    PetiteRequeteListHarborTinyQueryQueriesTagsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/queries/tags}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<TagOptions> listHarborTinyQueryQueriesTags(
                final UUID harborId,
                final PetiteRequeteListHarborTinyQueryQueriesTagsOptions options) {
            return listHarborTinyQueryQueriesTags(harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/queries/tags}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<TagOptions> listHarborTinyQueryQueriesTags(
                final UUID harborId, final RequestOptions requestOptions) {
            return listHarborTinyQueryQueriesTags(
                    harborId,
                    PetiteRequeteListHarborTinyQueryQueriesTagsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/queries/tags}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<TagOptions> listHarborTinyQueryQueriesTags(
                final UUID harborId,
                final PetiteRequeteListHarborTinyQueryQueriesTagsOptions options,
                final RequestOptions requestOptions) {
            return PetiteRequete.this
                    .exchangeListHarborTinyQueryQueriesTags(harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * NL → SQL. The schema grounding is fetched with the *caller's* JWT (same trust boundary as
         * the SQL editor and <code>execute_query_handler</code>). Unlike the dashboards copilot,
         * the result is not restricted to SELECT — Tiny Query is a general SQL IDE — and it lands
         * in the editor as a draft; running it is still a separate, explicit action. One repair
         * round if the generated SQL fails schema validation (<code>TinyQueryService::validate_sql
         * </code>, a non-executing <code>EXPLAIN (TYPE VALIDATE)</code>), so a hallucinated
         * table/column name is corrected — or clearly still wrong — before the caller sees it,
         * rather than silently returned.
         *
         * @param sqlCopilotRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SqlCopilotResponse> tinyQueryCopilotGenerate(
                final SqlCopilotRequest sqlCopilotRequest) {
            return tinyQueryCopilotGenerate(sqlCopilotRequest, RequestOptions.none());
        }

        /**
         * NL → SQL. The schema grounding is fetched with the *caller's* JWT (same trust boundary as
         * the SQL editor and <code>execute_query_handler</code>). Unlike the dashboards copilot,
         * the result is not restricted to SELECT — Tiny Query is a general SQL IDE — and it lands
         * in the editor as a draft; running it is still a separate, explicit action. One repair
         * round if the generated SQL fails schema validation (<code>TinyQueryService::validate_sql
         * </code>, a non-executing <code>EXPLAIN (TYPE VALIDATE)</code>), so a hallucinated
         * table/column name is corrected — or clearly still wrong — before the caller sees it,
         * rather than silently returned.
         *
         * @param sqlCopilotRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SqlCopilotResponse> tinyQueryCopilotGenerate(
                final SqlCopilotRequest sqlCopilotRequest, final RequestOptions requestOptions) {
            return PetiteRequete.this
                    .exchangeTinyQueryCopilotGenerate(sqlCopilotRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Run a query and wait for its result
         *
         * <p>The request stays silent for the whole run, so a gateway idle timeout (300 s on
         * Cilium) cuts off a longer one: start those with <code>POST /api/v1/tiny-query/runs</code>
         * and poll instead.
         *
         * @param executeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<QueryResult> tinyQueryExecute(final ExecuteRequest executeRequest) {
            return tinyQueryExecute(executeRequest, RequestOptions.none());
        }

        /**
         * Run a query and wait for its result
         *
         * <p>The request stays silent for the whole run, so a gateway idle timeout (300 s on
         * Cilium) cuts off a longer one: start those with <code>POST /api/v1/tiny-query/runs</code>
         * and poll instead.
         *
         * @param executeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<QueryResult> tinyQueryExecute(
                final ExecuteRequest executeRequest, final RequestOptions requestOptions) {
            return PetiteRequete.this
                    .exchangeTinyQueryExecute(executeRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * A single run's full detail, including its (possibly truncated) output — unlike the list
         * endpoint, which never selects <code>result_data</code> to stay light for the interactive
         * History tab. Org-scoped, not restricted to the entry's own <code>user_id</code>: a
         * scheduled run executes under the schedule's owner, not necessarily the viewer, and anyone
         * who can see the scheduled query on the Data Engineering list can already see that it ran.
         *
         * @param historyId the {@code history_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<QueryHistoryEntry> retrieveTinyQueryHistory(final UUID historyId) {
            return retrieveTinyQueryHistory(historyId, RequestOptions.none());
        }

        /**
         * A single run's full detail, including its (possibly truncated) output — unlike the list
         * endpoint, which never selects <code>result_data</code> to stay light for the interactive
         * History tab. Org-scoped, not restricted to the entry's own <code>user_id</code>: a
         * scheduled run executes under the schedule's owner, not necessarily the viewer, and anyone
         * who can see the scheduled query on the Data Engineering list can already see that it ran.
         *
         * @param historyId the {@code history_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<QueryHistoryEntry> retrieveTinyQueryHistory(
                final UUID historyId, final RequestOptions requestOptions) {
            return PetiteRequete.this
                    .exchangeRetrieveTinyQueryHistory(historyId, requestOptions)
                    .sendRaw();
        }

        /**
         * Cancel a running query by its history id — the <code>query_id</code> the caller sent to
         * <code>/execute</code>, so it is known while the query runs.
         *
         * @param historyId the {@code history_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> cancelTinyQueryHistory(final UUID historyId) {
            return cancelTinyQueryHistory(historyId, RequestOptions.none());
        }

        /**
         * Cancel a running query by its history id — the <code>query_id</code> the caller sent to
         * <code>/execute</code>, so it is known while the query runs.
         *
         * @param historyId the {@code history_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> cancelTinyQueryHistory(
                final UUID historyId, final RequestOptions requestOptions) {
            return PetiteRequete.this
                    .exchangeCancelTinyQueryHistory(historyId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/tiny-query/queries}.
         *
         * @param createSavedQueryRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SavedQuery> createTinyQueryQuery(
                final CreateSavedQueryRequest createSavedQueryRequest) {
            return createTinyQueryQuery(createSavedQueryRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/tiny-query/queries}.
         *
         * @param createSavedQueryRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SavedQuery> createTinyQueryQuery(
                final CreateSavedQueryRequest createSavedQueryRequest,
                final RequestOptions requestOptions) {
            return PetiteRequete.this
                    .exchangeCreateTinyQueryQuery(createSavedQueryRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/tiny-query/queries/{query_id}}.
         *
         * @param queryId the {@code query_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<SavedQuery> retrieveTinyQueryQuery(final UUID queryId) {
            return retrieveTinyQueryQuery(queryId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/tiny-query/queries/{query_id}}.
         *
         * @param queryId the {@code query_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SavedQuery> retrieveTinyQueryQuery(
                final UUID queryId, final RequestOptions requestOptions) {
            return PetiteRequete.this
                    .exchangeRetrieveTinyQueryQuery(queryId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/tiny-query/queries/{query_id}}.
         *
         * @param queryId the {@code query_id} path parameter
         * @param updateSavedQueryRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SavedQuery> updateTinyQueryQuery(
                final UUID queryId, final UpdateSavedQueryRequest updateSavedQueryRequest) {
            return updateTinyQueryQuery(queryId, updateSavedQueryRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/tiny-query/queries/{query_id}}.
         *
         * @param queryId the {@code query_id} path parameter
         * @param updateSavedQueryRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SavedQuery> updateTinyQueryQuery(
                final UUID queryId,
                final UpdateSavedQueryRequest updateSavedQueryRequest,
                final RequestOptions requestOptions) {
            return PetiteRequete.this
                    .exchangeUpdateTinyQueryQuery(queryId, updateSavedQueryRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/tiny-query/queries/{query_id}}.
         *
         * @param queryId the {@code query_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteTinyQueryQuery(final UUID queryId) {
            return deleteTinyQueryQuery(queryId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/tiny-query/queries/{query_id}}.
         *
         * @param queryId the {@code query_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteTinyQueryQuery(
                final UUID queryId, final RequestOptions requestOptions) {
            return PetiteRequete.this
                    .exchangeDeleteTinyQueryQuery(queryId, requestOptions)
                    .sendRaw();
        }

        /**
         * Executes a scheduled query's SQL on demand, under the *caller's* own session (same trust
         * boundary as <code>execute_query_handler</code>) — not the schedule owner's identity, so
         * this never depends on the owner having granted background execution. Writes to <code>
         * query_history</code> like any run (visible in the run-history detail view, output
         * included) but never updates the schedule's own tracked health.
         *
         * @param queryId the {@code query_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<QueryResult> runTinyQueryQuery(final UUID queryId) {
            return runTinyQueryQuery(queryId, RequestOptions.none());
        }

        /**
         * Executes a scheduled query's SQL on demand, under the *caller's* own session (same trust
         * boundary as <code>execute_query_handler</code>) — not the schedule owner's identity, so
         * this never depends on the owner having granted background execution. Writes to <code>
         * query_history</code> like any run (visible in the run-history detail view, output
         * included) but never updates the schedule's own tracked health.
         *
         * @param queryId the {@code query_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<QueryResult> runTinyQueryQuery(
                final UUID queryId, final RequestOptions requestOptions) {
            return PetiteRequete.this.exchangeRunTinyQueryQuery(queryId, requestOptions).sendRaw();
        }

        /**
         * {@code GET /api/v1/tiny-query/results/{query_id}}.
         *
         * @param queryId the {@code query_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResultsPage> retrieveTinyQueryResult(final UUID queryId) {
            return retrieveTinyQueryResult(
                    queryId,
                    PetiteRequeteRetrieveTinyQueryResultOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/tiny-query/results/{query_id}}.
         *
         * @param queryId the {@code query_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResultsPage> retrieveTinyQueryResult(
                final UUID queryId, final PetiteRequeteRetrieveTinyQueryResultOptions options) {
            return retrieveTinyQueryResult(queryId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/tiny-query/results/{query_id}}.
         *
         * @param queryId the {@code query_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResultsPage> retrieveTinyQueryResult(
                final UUID queryId, final RequestOptions requestOptions) {
            return retrieveTinyQueryResult(
                    queryId, PetiteRequeteRetrieveTinyQueryResultOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/tiny-query/results/{query_id}}.
         *
         * @param queryId the {@code query_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResultsPage> retrieveTinyQueryResult(
                final UUID queryId,
                final PetiteRequeteRetrieveTinyQueryResultOptions options,
                final RequestOptions requestOptions) {
            return PetiteRequete.this
                    .exchangeRetrieveTinyQueryResult(queryId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Start a query run
         *
         * <p>Answers at once with the run's id; poll <code>GET /api/v1/tiny-query/runs/{query_id}
         * </code> for its outcome. Takes the same body as <code>POST /api/v1/tiny-query/execute
         * </code>.
         *
         * @param executeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<QueryRun> createTinyQueryRun(final ExecuteRequest executeRequest) {
            return createTinyQueryRun(executeRequest, RequestOptions.none());
        }

        /**
         * Start a query run
         *
         * <p>Answers at once with the run's id; poll <code>GET /api/v1/tiny-query/runs/{query_id}
         * </code> for its outcome. Takes the same body as <code>POST /api/v1/tiny-query/execute
         * </code>.
         *
         * @param executeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<QueryRun> createTinyQueryRun(
                final ExecuteRequest executeRequest, final RequestOptions requestOptions) {
            return PetiteRequete.this
                    .exchangeCreateTinyQueryRun(executeRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Poll a query run
         *
         * <p>Waits up to <code>wait_seconds</code> for the run to end, then answers where it
         * stands: <code>running</code>, <code>completed</code> with the first page of rows, or
         * <code>failed</code> with the status and message <code>POST /api/v1/tiny-query/execute
         * </code> would have returned.
         *
         * @param queryId the {@code query_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<QueryRun> retrieveTinyQueryRun(final UUID queryId) {
            return retrieveTinyQueryRun(
                    queryId,
                    PetiteRequeteRetrieveTinyQueryRunOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Poll a query run
         *
         * <p>Waits up to <code>wait_seconds</code> for the run to end, then answers where it
         * stands: <code>running</code>, <code>completed</code> with the first page of rows, or
         * <code>failed</code> with the status and message <code>POST /api/v1/tiny-query/execute
         * </code> would have returned.
         *
         * @param queryId the {@code query_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<QueryRun> retrieveTinyQueryRun(
                final UUID queryId, final PetiteRequeteRetrieveTinyQueryRunOptions options) {
            return retrieveTinyQueryRun(queryId, options, RequestOptions.none());
        }

        /**
         * Poll a query run
         *
         * <p>Waits up to <code>wait_seconds</code> for the run to end, then answers where it
         * stands: <code>running</code>, <code>completed</code> with the first page of rows, or
         * <code>failed</code> with the status and message <code>POST /api/v1/tiny-query/execute
         * </code> would have returned.
         *
         * @param queryId the {@code query_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<QueryRun> retrieveTinyQueryRun(
                final UUID queryId, final RequestOptions requestOptions) {
            return retrieveTinyQueryRun(
                    queryId, PetiteRequeteRetrieveTinyQueryRunOptions.none(), requestOptions);
        }

        /**
         * Poll a query run
         *
         * <p>Waits up to <code>wait_seconds</code> for the run to end, then answers where it
         * stands: <code>running</code>, <code>completed</code> with the first page of rows, or
         * <code>failed</code> with the status and message <code>POST /api/v1/tiny-query/execute
         * </code> would have returned.
         *
         * @param queryId the {@code query_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<QueryRun> retrieveTinyQueryRun(
                final UUID queryId,
                final PetiteRequeteRetrieveTinyQueryRunOptions options,
                final RequestOptions requestOptions) {
            return PetiteRequete.this
                    .exchangeRetrieveTinyQueryRun(queryId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/tiny-query/schema/{data_dock_id}}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<TrinoMetadata> retrieveTinyQuerySchema(final UUID dataDockId) {
            return retrieveTinyQuerySchema(
                    dataDockId,
                    PetiteRequeteRetrieveTinyQuerySchemaOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/tiny-query/schema/{data_dock_id}}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<TrinoMetadata> retrieveTinyQuerySchema(
                final UUID dataDockId, final PetiteRequeteRetrieveTinyQuerySchemaOptions options) {
            return retrieveTinyQuerySchema(dataDockId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/tiny-query/schema/{data_dock_id}}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<TrinoMetadata> retrieveTinyQuerySchema(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return retrieveTinyQuerySchema(
                    dataDockId, PetiteRequeteRetrieveTinyQuerySchemaOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/tiny-query/schema/{data_dock_id}}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<TrinoMetadata> retrieveTinyQuerySchema(
                final UUID dataDockId,
                final PetiteRequeteRetrieveTinyQuerySchemaOptions options,
                final RequestOptions requestOptions) {
            return PetiteRequete.this
                    .exchangeRetrieveTinyQuerySchema(dataDockId, options, requestOptions)
                    .sendRaw();
        }
    }
}
