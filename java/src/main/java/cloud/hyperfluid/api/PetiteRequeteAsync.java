// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.AsyncPaginator;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AnalyticsSummary;
import cloud.hyperfluid.models.AnalyticsTrends;
import cloud.hyperfluid.models.CreateSavedQueryRequest;
import cloud.hyperfluid.models.ExecuteRequest;
import cloud.hyperfluid.models.QueryHistoryEntry;
import cloud.hyperfluid.models.QueryHistoryPage;
import cloud.hyperfluid.models.QueryResult;
import cloud.hyperfluid.models.ResultsPage;
import cloud.hyperfluid.models.SavedQueriesPage;
import cloud.hyperfluid.models.SavedQuery;
import cloud.hyperfluid.models.SqlCopilotRequest;
import cloud.hyperfluid.models.SqlCopilotResponse;
import cloud.hyperfluid.models.TrinoMetadata;
import cloud.hyperfluid.models.UpdateSavedQueryRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code petite_requete} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class PetiteRequeteAsync {
    private final PetiteRequete sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public PetiteRequeteAsync(PetiteRequete sync) {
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
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/slow-queries}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<QueryHistoryEntry>> listHarborTinyQueryAnalyticsSlowQueries(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<QueryHistoryEntry>> listHarborTinyQueryAnalyticsSlowQueries(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions options) {
        return listHarborTinyQueryAnalyticsSlowQueries(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/slow-queries}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<QueryHistoryEntry>> listHarborTinyQueryAnalyticsSlowQueries(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<QueryHistoryEntry>> listHarborTinyQueryAnalyticsSlowQueries(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListHarborTinyQueryAnalyticsSlowQueries(
                        harborId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/summary}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AnalyticsSummary> retrieveHarborTinyQueryAnalyticsSummary(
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
     * @return the response body, once received
     */
    public CompletableFuture<AnalyticsSummary> retrieveHarborTinyQueryAnalyticsSummary(
            final UUID harborId,
            final PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions options) {
        return retrieveHarborTinyQueryAnalyticsSummary(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/summary}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AnalyticsSummary> retrieveHarborTinyQueryAnalyticsSummary(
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
     * @return the response body, once received
     */
    public CompletableFuture<AnalyticsSummary> retrieveHarborTinyQueryAnalyticsSummary(
            final UUID harborId,
            final PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveHarborTinyQueryAnalyticsSummary(
                        harborId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/trends}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AnalyticsTrends> listHarborTinyQueryAnalyticsTrends(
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
     * @return the response body, once received
     */
    public CompletableFuture<AnalyticsTrends> listHarborTinyQueryAnalyticsTrends(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions options) {
        return listHarborTinyQueryAnalyticsTrends(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/trends}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AnalyticsTrends> listHarborTinyQueryAnalyticsTrends(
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
     * @return the response body, once received
     */
    public CompletableFuture<AnalyticsTrends> listHarborTinyQueryAnalyticsTrends(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListHarborTinyQueryAnalyticsTrends(harborId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/history}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<QueryHistoryPage> listHarborTinyQueryHistory(final UUID harborId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<QueryHistoryPage> listHarborTinyQueryHistory(
            final UUID harborId, final PetiteRequeteListHarborTinyQueryHistoryOptions options) {
        return listHarborTinyQueryHistory(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/history}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<QueryHistoryPage> listHarborTinyQueryHistory(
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
     * @return the response body, once received
     */
    public CompletableFuture<QueryHistoryPage> listHarborTinyQueryHistory(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryHistoryOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListHarborTinyQueryHistory(harborId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Iterates over every item of {@link #listHarborTinyQueryHistory}, fetching further pages on
     * demand.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return every item, across pages
     */
    public AsyncPaginator<QueryHistoryEntry> listHarborTinyQueryHistoryIter(final UUID harborId) {
        return listHarborTinyQueryHistoryIter(
                harborId,
                PetiteRequeteListHarborTinyQueryHistoryOptions.none(),
                RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #listHarborTinyQueryHistory}, fetching further pages on
     * demand.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters, the first page's included
     * @return every item, across pages
     */
    public AsyncPaginator<QueryHistoryEntry> listHarborTinyQueryHistoryIter(
            final UUID harborId, final PetiteRequeteListHarborTinyQueryHistoryOptions options) {
        return listHarborTinyQueryHistoryIter(harborId, options, RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #listHarborTinyQueryHistory}, fetching further pages on
     * demand.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public AsyncPaginator<QueryHistoryEntry> listHarborTinyQueryHistoryIter(
            final UUID harborId, final RequestOptions requestOptions) {
        return listHarborTinyQueryHistoryIter(
                harborId, PetiteRequeteListHarborTinyQueryHistoryOptions.none(), requestOptions);
    }

    /**
     * Iterates over every item of {@link #listHarborTinyQueryHistory}, fetching further pages on
     * demand.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters, the first page's included
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public AsyncPaginator<QueryHistoryEntry> listHarborTinyQueryHistoryIter(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryHistoryOptions options,
            final RequestOptions requestOptions) {
        return new AsyncPaginator<>(
                () -> pageOfListHarborTinyQueryHistory(harborId, options, requestOptions));
    }

    private CompletableFuture<AsyncPage<QueryHistoryEntry>> pageOfListHarborTinyQueryHistory(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryHistoryOptions options,
            final RequestOptions requestOptions) {
        return listHarborTinyQueryHistory(harborId, options, requestOptions)
                .thenApply(
                        response -> {
                            List<QueryHistoryEntry> items =
                                    PetiteRequete.itemsOfListHarborTinyQueryHistory(response);
                            Long next =
                                    PetiteRequete.nextOfListHarborTinyQueryHistory(
                                            response, items, options.page().orElse(0L));
                            return AsyncPage.of(
                                    items,
                                    next == null
                                            ? null
                                            : () ->
                                                    pageOfListHarborTinyQueryHistory(
                                                            harborId,
                                                            options.toBuilder().page(next).build(),
                                                            requestOptions));
                        });
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/queries}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SavedQueriesPage> listHarborTinyQueryQueries(final UUID harborId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<SavedQueriesPage> listHarborTinyQueryQueries(
            final UUID harborId, final PetiteRequeteListHarborTinyQueryQueriesOptions options) {
        return listHarborTinyQueryQueries(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/queries}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SavedQueriesPage> listHarborTinyQueryQueries(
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
     * @return the response body, once received
     */
    public CompletableFuture<SavedQueriesPage> listHarborTinyQueryQueries(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryQueriesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListHarborTinyQueryQueries(harborId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Iterates over every item of {@link #listHarborTinyQueryQueries}, fetching further pages on
     * demand.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return every item, across pages
     */
    public AsyncPaginator<SavedQuery> listHarborTinyQueryQueriesIter(final UUID harborId) {
        return listHarborTinyQueryQueriesIter(
                harborId,
                PetiteRequeteListHarborTinyQueryQueriesOptions.none(),
                RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #listHarborTinyQueryQueries}, fetching further pages on
     * demand.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters, the first page's included
     * @return every item, across pages
     */
    public AsyncPaginator<SavedQuery> listHarborTinyQueryQueriesIter(
            final UUID harborId, final PetiteRequeteListHarborTinyQueryQueriesOptions options) {
        return listHarborTinyQueryQueriesIter(harborId, options, RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #listHarborTinyQueryQueries}, fetching further pages on
     * demand.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public AsyncPaginator<SavedQuery> listHarborTinyQueryQueriesIter(
            final UUID harborId, final RequestOptions requestOptions) {
        return listHarborTinyQueryQueriesIter(
                harborId, PetiteRequeteListHarborTinyQueryQueriesOptions.none(), requestOptions);
    }

    /**
     * Iterates over every item of {@link #listHarborTinyQueryQueries}, fetching further pages on
     * demand.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters, the first page's included
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public AsyncPaginator<SavedQuery> listHarborTinyQueryQueriesIter(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryQueriesOptions options,
            final RequestOptions requestOptions) {
        return new AsyncPaginator<>(
                () -> pageOfListHarborTinyQueryQueries(harborId, options, requestOptions));
    }

    private CompletableFuture<AsyncPage<SavedQuery>> pageOfListHarborTinyQueryQueries(
            final UUID harborId,
            final PetiteRequeteListHarborTinyQueryQueriesOptions options,
            final RequestOptions requestOptions) {
        return listHarborTinyQueryQueries(harborId, options, requestOptions)
                .thenApply(
                        response -> {
                            List<SavedQuery> items =
                                    PetiteRequete.itemsOfListHarborTinyQueryQueries(response);
                            Long next =
                                    PetiteRequete.nextOfListHarborTinyQueryQueries(
                                            response, items, options.page().orElse(0L));
                            return AsyncPage.of(
                                    items,
                                    next == null
                                            ? null
                                            : () ->
                                                    pageOfListHarborTinyQueryQueries(
                                                            harborId,
                                                            options.toBuilder().page(next).build(),
                                                            requestOptions));
                        });
    }

    /**
     * {@code POST /api/v1/tiny-query/cancel/{trino_query_id}}.
     *
     * @param trinoQueryId the {@code trino_query_id} path parameter
     * @param dataDockId the {@code data_dock_id} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> cancelQueryHandler(
            final String trinoQueryId, final UUID dataDockId) {
        return cancelQueryHandler(trinoQueryId, dataDockId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/tiny-query/cancel/{trino_query_id}}.
     *
     * @param trinoQueryId the {@code trino_query_id} path parameter
     * @param dataDockId the {@code data_dock_id} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> cancelQueryHandler(
            final String trinoQueryId, final UUID dataDockId, final RequestOptions requestOptions) {
        return sync.exchangeCancelQueryHandler(trinoQueryId, dataDockId, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<SqlCopilotResponse> tinyQueryCopilotGenerate(
            final SqlCopilotRequest sqlCopilotRequest) {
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
     * @return the response body, once received
     */
    public CompletableFuture<SqlCopilotResponse> tinyQueryCopilotGenerate(
            final SqlCopilotRequest sqlCopilotRequest, final RequestOptions requestOptions) {
        return sync.exchangeTinyQueryCopilotGenerate(sqlCopilotRequest, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/tiny-query/execute}.
     *
     * @param executeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<QueryResult> tinyQueryExecute(final ExecuteRequest executeRequest) {
        return tinyQueryExecute(executeRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/tiny-query/execute}.
     *
     * @param executeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<QueryResult> tinyQueryExecute(
            final ExecuteRequest executeRequest, final RequestOptions requestOptions) {
        return sync.exchangeTinyQueryExecute(executeRequest, requestOptions).sendAsync();
    }

    /**
     * A single run's full detail, including its (possibly truncated) output — unlike the list
     * endpoint, which never selects <code>result_data</code> to stay light for the interactive
     * History tab. Org-scoped, not restricted to the entry's own <code>user_id</code>: a scheduled
     * run executes under the schedule's owner, not necessarily the viewer, and anyone who can see
     * the scheduled query on the Data Engineering list can already see that it ran.
     *
     * @param historyId the {@code history_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<QueryHistoryEntry> retrieveTinyQueryHistory(final UUID historyId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<QueryHistoryEntry> retrieveTinyQueryHistory(
            final UUID historyId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveTinyQueryHistory(historyId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/tiny-query/queries}.
     *
     * @param createSavedQueryRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SavedQuery> createTinyQueryQuery(
            final CreateSavedQueryRequest createSavedQueryRequest) {
        return createTinyQueryQuery(createSavedQueryRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/tiny-query/queries}.
     *
     * @param createSavedQueryRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SavedQuery> createTinyQueryQuery(
            final CreateSavedQueryRequest createSavedQueryRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateTinyQueryQuery(createSavedQueryRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/tiny-query/queries/{query_id}}.
     *
     * @param queryId the {@code query_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SavedQuery> retrieveTinyQueryQuery(final UUID queryId) {
        return retrieveTinyQueryQuery(queryId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/tiny-query/queries/{query_id}}.
     *
     * @param queryId the {@code query_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SavedQuery> retrieveTinyQueryQuery(
            final UUID queryId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveTinyQueryQuery(queryId, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/tiny-query/queries/{query_id}}.
     *
     * @param queryId the {@code query_id} path parameter
     * @param updateSavedQueryRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SavedQuery> updateTinyQueryQuery(
            final UUID queryId, final UpdateSavedQueryRequest updateSavedQueryRequest) {
        return updateTinyQueryQuery(queryId, updateSavedQueryRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/tiny-query/queries/{query_id}}.
     *
     * @param queryId the {@code query_id} path parameter
     * @param updateSavedQueryRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SavedQuery> updateTinyQueryQuery(
            final UUID queryId,
            final UpdateSavedQueryRequest updateSavedQueryRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateTinyQueryQuery(queryId, updateSavedQueryRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/tiny-query/queries/{query_id}}.
     *
     * @param queryId the {@code query_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteTinyQueryQuery(final UUID queryId) {
        return deleteTinyQueryQuery(queryId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/tiny-query/queries/{query_id}}.
     *
     * @param queryId the {@code query_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteTinyQueryQuery(
            final UUID queryId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteTinyQueryQuery(queryId, requestOptions).sendAsync();
    }

    /**
     * Executes a scheduled query's SQL on demand, under the *caller's* own session (same trust
     * boundary as <code>execute_query_handler</code>) — not the schedule owner's identity, so this
     * never depends on the owner having granted background execution. Writes to <code>query_history
     * </code> like any run (visible in the run-history detail view, output included) but never
     * updates the schedule's own tracked health.
     *
     * @param queryId the {@code query_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<QueryResult> runTinyQueryQuery(final UUID queryId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<QueryResult> runTinyQueryQuery(
            final UUID queryId, final RequestOptions requestOptions) {
        return sync.exchangeRunTinyQueryQuery(queryId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/tiny-query/results/{query_id}}.
     *
     * @param queryId the {@code query_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResultsPage> retrieveTinyQueryResult(final UUID queryId) {
        return retrieveTinyQueryResult(
                queryId, PetiteRequeteRetrieveTinyQueryResultOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/tiny-query/results/{query_id}}.
     *
     * @param queryId the {@code query_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResultsPage> retrieveTinyQueryResult(
            final UUID queryId, final PetiteRequeteRetrieveTinyQueryResultOptions options) {
        return retrieveTinyQueryResult(queryId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/tiny-query/results/{query_id}}.
     *
     * @param queryId the {@code query_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResultsPage> retrieveTinyQueryResult(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResultsPage> retrieveTinyQueryResult(
            final UUID queryId,
            final PetiteRequeteRetrieveTinyQueryResultOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveTinyQueryResult(queryId, options, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/tiny-query/schema/{data_dock_id}}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<TrinoMetadata> retrieveTinyQuerySchema(final UUID dataDockId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<TrinoMetadata> retrieveTinyQuerySchema(
            final UUID dataDockId, final PetiteRequeteRetrieveTinyQuerySchemaOptions options) {
        return retrieveTinyQuerySchema(dataDockId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/tiny-query/schema/{data_dock_id}}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<TrinoMetadata> retrieveTinyQuerySchema(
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
     * @return the response body, once received
     */
    public CompletableFuture<TrinoMetadata> retrieveTinyQuerySchema(
            final UUID dataDockId,
            final PetiteRequeteRetrieveTinyQuerySchemaOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveTinyQuerySchema(dataDockId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/slow-queries}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<QueryHistoryEntry>>>
                listHarborTinyQueryAnalyticsSlowQueries(final UUID harborId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<QueryHistoryEntry>>>
                listHarborTinyQueryAnalyticsSlowQueries(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<QueryHistoryEntry>>>
                listHarborTinyQueryAnalyticsSlowQueries(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<QueryHistoryEntry>>>
                listHarborTinyQueryAnalyticsSlowQueries(
                        final UUID harborId,
                        final PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListHarborTinyQueryAnalyticsSlowQueries(
                            harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/summary}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AnalyticsSummary>>
                retrieveHarborTinyQueryAnalyticsSummary(final UUID harborId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AnalyticsSummary>>
                retrieveHarborTinyQueryAnalyticsSummary(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AnalyticsSummary>>
                retrieveHarborTinyQueryAnalyticsSummary(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AnalyticsSummary>>
                retrieveHarborTinyQueryAnalyticsSummary(
                        final UUID harborId,
                        final PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveHarborTinyQueryAnalyticsSummary(
                            harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/trends}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AnalyticsTrends>> listHarborTinyQueryAnalyticsTrends(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AnalyticsTrends>> listHarborTinyQueryAnalyticsTrends(
                final UUID harborId,
                final PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions options) {
            return listHarborTinyQueryAnalyticsTrends(harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/trends}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AnalyticsTrends>> listHarborTinyQueryAnalyticsTrends(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AnalyticsTrends>> listHarborTinyQueryAnalyticsTrends(
                final UUID harborId,
                final PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListHarborTinyQueryAnalyticsTrends(
                            harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/history}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<QueryHistoryPage>> listHarborTinyQueryHistory(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<QueryHistoryPage>> listHarborTinyQueryHistory(
                final UUID harborId, final PetiteRequeteListHarborTinyQueryHistoryOptions options) {
            return listHarborTinyQueryHistory(harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/history}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<QueryHistoryPage>> listHarborTinyQueryHistory(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<QueryHistoryPage>> listHarborTinyQueryHistory(
                final UUID harborId,
                final PetiteRequeteListHarborTinyQueryHistoryOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListHarborTinyQueryHistory(harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/queries}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SavedQueriesPage>> listHarborTinyQueryQueries(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SavedQueriesPage>> listHarborTinyQueryQueries(
                final UUID harborId, final PetiteRequeteListHarborTinyQueryQueriesOptions options) {
            return listHarborTinyQueryQueries(harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/tiny-query/queries}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SavedQueriesPage>> listHarborTinyQueryQueries(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SavedQueriesPage>> listHarborTinyQueryQueries(
                final UUID harborId,
                final PetiteRequeteListHarborTinyQueryQueriesOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListHarborTinyQueryQueries(harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/tiny-query/cancel/{trino_query_id}}.
         *
         * @param trinoQueryId the {@code trino_query_id} path parameter
         * @param dataDockId the {@code data_dock_id} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> cancelQueryHandler(
                final String trinoQueryId, final UUID dataDockId) {
            return cancelQueryHandler(trinoQueryId, dataDockId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/tiny-query/cancel/{trino_query_id}}.
         *
         * @param trinoQueryId the {@code trino_query_id} path parameter
         * @param dataDockId the {@code data_dock_id} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> cancelQueryHandler(
                final String trinoQueryId,
                final UUID dataDockId,
                final RequestOptions requestOptions) {
            return sync.exchangeCancelQueryHandler(trinoQueryId, dataDockId, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SqlCopilotResponse>> tinyQueryCopilotGenerate(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SqlCopilotResponse>> tinyQueryCopilotGenerate(
                final SqlCopilotRequest sqlCopilotRequest, final RequestOptions requestOptions) {
            return sync.exchangeTinyQueryCopilotGenerate(sqlCopilotRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/tiny-query/execute}.
         *
         * @param executeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<QueryResult>> tinyQueryExecute(
                final ExecuteRequest executeRequest) {
            return tinyQueryExecute(executeRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/tiny-query/execute}.
         *
         * @param executeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<QueryResult>> tinyQueryExecute(
                final ExecuteRequest executeRequest, final RequestOptions requestOptions) {
            return sync.exchangeTinyQueryExecute(executeRequest, requestOptions).sendRawAsync();
        }

        /**
         * A single run's full detail, including its (possibly truncated) output — unlike the list
         * endpoint, which never selects <code>result_data</code> to stay light for the interactive
         * History tab. Org-scoped, not restricted to the entry's own <code>user_id</code>: a
         * scheduled run executes under the schedule's owner, not necessarily the viewer, and anyone
         * who can see the scheduled query on the Data Engineering list can already see that it ran.
         *
         * @param historyId the {@code history_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<QueryHistoryEntry>> retrieveTinyQueryHistory(
                final UUID historyId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<QueryHistoryEntry>> retrieveTinyQueryHistory(
                final UUID historyId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveTinyQueryHistory(historyId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/tiny-query/queries}.
         *
         * @param createSavedQueryRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SavedQuery>> createTinyQueryQuery(
                final CreateSavedQueryRequest createSavedQueryRequest) {
            return createTinyQueryQuery(createSavedQueryRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/tiny-query/queries}.
         *
         * @param createSavedQueryRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SavedQuery>> createTinyQueryQuery(
                final CreateSavedQueryRequest createSavedQueryRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateTinyQueryQuery(createSavedQueryRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/tiny-query/queries/{query_id}}.
         *
         * @param queryId the {@code query_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SavedQuery>> retrieveTinyQueryQuery(
                final UUID queryId) {
            return retrieveTinyQueryQuery(queryId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/tiny-query/queries/{query_id}}.
         *
         * @param queryId the {@code query_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SavedQuery>> retrieveTinyQueryQuery(
                final UUID queryId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveTinyQueryQuery(queryId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/tiny-query/queries/{query_id}}.
         *
         * @param queryId the {@code query_id} path parameter
         * @param updateSavedQueryRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SavedQuery>> updateTinyQueryQuery(
                final UUID queryId, final UpdateSavedQueryRequest updateSavedQueryRequest) {
            return updateTinyQueryQuery(queryId, updateSavedQueryRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/tiny-query/queries/{query_id}}.
         *
         * @param queryId the {@code query_id} path parameter
         * @param updateSavedQueryRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SavedQuery>> updateTinyQueryQuery(
                final UUID queryId,
                final UpdateSavedQueryRequest updateSavedQueryRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateTinyQueryQuery(
                            queryId, updateSavedQueryRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/tiny-query/queries/{query_id}}.
         *
         * @param queryId the {@code query_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteTinyQueryQuery(final UUID queryId) {
            return deleteTinyQueryQuery(queryId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/tiny-query/queries/{query_id}}.
         *
         * @param queryId the {@code query_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteTinyQueryQuery(
                final UUID queryId, final RequestOptions requestOptions) {
            return sync.exchangeDeleteTinyQueryQuery(queryId, requestOptions).sendRawAsync();
        }

        /**
         * Executes a scheduled query's SQL on demand, under the *caller's* own session (same trust
         * boundary as <code>execute_query_handler</code>) — not the schedule owner's identity, so
         * this never depends on the owner having granted background execution. Writes to <code>
         * query_history</code> like any run (visible in the run-history detail view, output
         * included) but never updates the schedule's own tracked health.
         *
         * @param queryId the {@code query_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<QueryResult>> runTinyQueryQuery(final UUID queryId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<QueryResult>> runTinyQueryQuery(
                final UUID queryId, final RequestOptions requestOptions) {
            return sync.exchangeRunTinyQueryQuery(queryId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/tiny-query/results/{query_id}}.
         *
         * @param queryId the {@code query_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResultsPage>> retrieveTinyQueryResult(
                final UUID queryId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResultsPage>> retrieveTinyQueryResult(
                final UUID queryId, final PetiteRequeteRetrieveTinyQueryResultOptions options) {
            return retrieveTinyQueryResult(queryId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/tiny-query/results/{query_id}}.
         *
         * @param queryId the {@code query_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResultsPage>> retrieveTinyQueryResult(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResultsPage>> retrieveTinyQueryResult(
                final UUID queryId,
                final PetiteRequeteRetrieveTinyQueryResultOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveTinyQueryResult(queryId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/tiny-query/schema/{data_dock_id}}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TrinoMetadata>> retrieveTinyQuerySchema(
                final UUID dataDockId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TrinoMetadata>> retrieveTinyQuerySchema(
                final UUID dataDockId, final PetiteRequeteRetrieveTinyQuerySchemaOptions options) {
            return retrieveTinyQuerySchema(dataDockId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/tiny-query/schema/{data_dock_id}}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TrinoMetadata>> retrieveTinyQuerySchema(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TrinoMetadata>> retrieveTinyQuerySchema(
                final UUID dataDockId,
                final PetiteRequeteRetrieveTinyQuerySchemaOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveTinyQuerySchema(dataDockId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
