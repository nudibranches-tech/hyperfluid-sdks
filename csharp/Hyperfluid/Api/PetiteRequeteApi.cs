// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Net.Http;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization.Metadata;
using System.Threading;
using System.Threading.Tasks;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>The <c>petite_requete</c> operations, as <see cref="IHyperfluidClient.PetiteRequete"/> exposes them; mock it in tests.</summary>
public interface IPetiteRequeteApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IPetiteRequeteApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/slow-queries</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<QueryHistoryEntry>> ListHarborTinyQueryAnalyticsSlowQueriesAsync(
        Guid harborId,
        PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/summary</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AnalyticsSummary> RetrieveHarborTinyQueryAnalyticsSummaryAsync(
        Guid harborId,
        PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/harbors/{harbor_id}/tiny-query/analytics/trends</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AnalyticsTrends> ListHarborTinyQueryAnalyticsTrendsAsync(
        Guid harborId,
        PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/harbors/{harbor_id}/tiny-query/history</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="PetiteRequeteListHarborTinyQueryHistoryPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<PetiteRequeteListHarborTinyQueryHistoryPage, QueryHistoryEntry> ListHarborTinyQueryHistoryAsync(
        Guid harborId,
        PetiteRequeteListHarborTinyQueryHistoryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/harbors/{harbor_id}/tiny-query/limits</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<TinyQueryLimitsResponse> ListHarborTinyQueryLimitsAsync(
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/harbors/{harbor_id}/tiny-query/queries</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="PetiteRequeteListHarborTinyQueryQueriesPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<PetiteRequeteListHarborTinyQueryQueriesPage, SavedQuery> ListHarborTinyQueryQueriesAsync(
        Guid harborId,
        PetiteRequeteListHarborTinyQueryQueriesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/harbors/{harbor_id}/tiny-query/queries/tags</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<TagOptions> ListHarborTinyQueryQueriesTagsAsync(
        Guid harborId,
        PetiteRequeteListHarborTinyQueryQueriesTagsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// NL → SQL. The schema grounding is fetched with the *caller's* JWT (same
    /// trust boundary as the SQL editor and <c>execute_query_handler</c>). Unlike the
    /// dashboards copilot, the result is not restricted to SELECT — Tiny Query is
    /// a general SQL IDE — and it lands in the editor as a draft; running it is
    /// still a separate, explicit action. One repair round if the generated SQL
    /// fails schema validation (<c>TinyQueryService::validate_sql</c>, a
    /// non-executing <c>EXPLAIN (TYPE VALIDATE)</c>), so a hallucinated table/column
    /// name is corrected — or clearly still wrong — before the caller sees it,
    /// rather than silently returned.
    /// </summary>
    /// <param name="sqlCopilotRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SqlCopilotResponse> TinyQueryCopilotGenerateAsync(
        SqlCopilotRequest sqlCopilotRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Run a query and wait for its result
    /// </summary>
    /// <remarks>
    /// The request stays silent for the whole run, so a gateway idle timeout
    /// (300 s on Cilium) cuts off a longer one: start those with
    /// <c>POST /api/v1/tiny-query/runs</c> and poll instead.
    /// </remarks>
    /// <param name="executeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<QueryResult> TinyQueryExecuteAsync(
        ExecuteRequest executeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// A single run's full detail, including its (possibly truncated) output —
    /// unlike the list endpoint, which never selects <c>result_data</c> to stay light
    /// for the interactive History tab. Org-scoped, not restricted to the
    /// entry's own <c>user_id</c>: a scheduled run executes under the schedule's
    /// owner, not necessarily the viewer, and anyone who can see the scheduled
    /// query on the Data Engineering list can already see that it ran.
    /// </summary>
    /// <param name="historyId">The <c>history_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<QueryHistoryEntry> RetrieveTinyQueryHistoryAsync(
        Guid historyId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Cancel a running query by its history id — the <c>query_id</c> the caller sent
    /// to <c>/execute</c>, so it is known while the query runs.
    /// </summary>
    /// <param name="historyId">The <c>history_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task CancelTinyQueryHistoryAsync(
        Guid historyId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/tiny-query/queries</c>.</summary>
    /// <param name="createSavedQueryRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SavedQuery> CreateTinyQueryQueryAsync(
        CreateSavedQueryRequest createSavedQueryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/tiny-query/queries/{query_id}</c>.</summary>
    /// <param name="queryId">The <c>query_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SavedQuery> RetrieveTinyQueryQueryAsync(
        Guid queryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PUT /api/v1/tiny-query/queries/{query_id}</c>.</summary>
    /// <param name="queryId">The <c>query_id</c> path parameter.</param>
    /// <param name="updateSavedQueryRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SavedQuery> UpdateTinyQueryQueryAsync(
        Guid queryId,
        UpdateSavedQueryRequest updateSavedQueryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/tiny-query/queries/{query_id}</c>.</summary>
    /// <param name="queryId">The <c>query_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteTinyQueryQueryAsync(
        Guid queryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Executes a scheduled query's SQL on demand, under the *caller's* own
    /// session (same trust boundary as <c>execute_query_handler</c>) — not the
    /// schedule owner's identity, so this never depends on the owner having
    /// granted background execution. Writes to <c>query_history</c> like any run
    /// (visible in the run-history detail view, output included) but never
    /// updates the schedule's own tracked health.
    /// </summary>
    /// <param name="queryId">The <c>query_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<QueryResult> RunTinyQueryQueryAsync(
        Guid queryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/tiny-query/results/{query_id}</c>.</summary>
    /// <param name="queryId">The <c>query_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ResultsPage> RetrieveTinyQueryResultAsync(
        Guid queryId,
        PetiteRequeteRetrieveTinyQueryResultOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Start a query run
    /// </summary>
    /// <remarks>
    /// Answers at once with the run's id; poll <c>GET /api/v1/tiny-query/runs/{query_id}</c>
    /// for its outcome. Takes the same body as <c>POST /api/v1/tiny-query/execute</c>.
    /// </remarks>
    /// <param name="executeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<QueryRun> CreateTinyQueryRunAsync(
        ExecuteRequest executeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Poll a query run
    /// </summary>
    /// <remarks>
    /// Waits up to <c>wait_seconds</c> for the run to end, then answers where it stands:
    /// <c>running</c>, <c>completed</c> with the first page of rows, or <c>failed</c> with the
    /// status and message <c>POST /api/v1/tiny-query/execute</c> would have returned.
    /// </remarks>
    /// <param name="queryId">The <c>query_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<QueryRun> RetrieveTinyQueryRunAsync(
        Guid queryId,
        PetiteRequeteRetrieveTinyQueryRunOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/tiny-query/schema/{data_dock_id}</c>.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<TrinoMetadata> RetrieveTinyQuerySchemaAsync(
        Guid dataDockId,
        PetiteRequeteRetrieveTinyQuerySchemaOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>petite_requete</c> operations, returning the status and headers of the response with its body.</summary>
public interface IPetiteRequeteApiWithRawResponse
{
    /// <summary><see cref="IPetiteRequeteApi.ListHarborTinyQueryAnalyticsSlowQueriesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<QueryHistoryEntry>>> ListHarborTinyQueryAnalyticsSlowQueriesAsync(
        Guid harborId,
        PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPetiteRequeteApi.RetrieveHarborTinyQueryAnalyticsSummaryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AnalyticsSummary>> RetrieveHarborTinyQueryAnalyticsSummaryAsync(
        Guid harborId,
        PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPetiteRequeteApi.ListHarborTinyQueryAnalyticsTrendsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AnalyticsTrends>> ListHarborTinyQueryAnalyticsTrendsAsync(
        Guid harborId,
        PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>The single request of a page of <see cref="IPetiteRequeteApi.ListHarborTinyQueryHistoryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<QueryHistoryPage>> ListHarborTinyQueryHistoryAsync(
        Guid harborId,
        PetiteRequeteListHarborTinyQueryHistoryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPetiteRequeteApi.ListHarborTinyQueryLimitsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<TinyQueryLimitsResponse>> ListHarborTinyQueryLimitsAsync(
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>The single request of a page of <see cref="IPetiteRequeteApi.ListHarborTinyQueryQueriesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SavedQueriesPage>> ListHarborTinyQueryQueriesAsync(
        Guid harborId,
        PetiteRequeteListHarborTinyQueryQueriesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPetiteRequeteApi.ListHarborTinyQueryQueriesTagsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<TagOptions>> ListHarborTinyQueryQueriesTagsAsync(
        Guid harborId,
        PetiteRequeteListHarborTinyQueryQueriesTagsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPetiteRequeteApi.TinyQueryCopilotGenerateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="sqlCopilotRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SqlCopilotResponse>> TinyQueryCopilotGenerateAsync(
        SqlCopilotRequest sqlCopilotRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPetiteRequeteApi.TinyQueryExecuteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="executeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<QueryResult>> TinyQueryExecuteAsync(
        ExecuteRequest executeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPetiteRequeteApi.RetrieveTinyQueryHistoryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="historyId">The <c>history_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<QueryHistoryEntry>> RetrieveTinyQueryHistoryAsync(
        Guid historyId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPetiteRequeteApi.CancelTinyQueryHistoryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="historyId">The <c>history_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> CancelTinyQueryHistoryAsync(
        Guid historyId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPetiteRequeteApi.CreateTinyQueryQueryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="createSavedQueryRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SavedQuery>> CreateTinyQueryQueryAsync(
        CreateSavedQueryRequest createSavedQueryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPetiteRequeteApi.RetrieveTinyQueryQueryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="queryId">The <c>query_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SavedQuery>> RetrieveTinyQueryQueryAsync(
        Guid queryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPetiteRequeteApi.UpdateTinyQueryQueryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="queryId">The <c>query_id</c> path parameter.</param>
    /// <param name="updateSavedQueryRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SavedQuery>> UpdateTinyQueryQueryAsync(
        Guid queryId,
        UpdateSavedQueryRequest updateSavedQueryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPetiteRequeteApi.DeleteTinyQueryQueryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="queryId">The <c>query_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteTinyQueryQueryAsync(
        Guid queryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPetiteRequeteApi.RunTinyQueryQueryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="queryId">The <c>query_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<QueryResult>> RunTinyQueryQueryAsync(
        Guid queryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPetiteRequeteApi.RetrieveTinyQueryResultAsync"/>, with the status and headers of the response.</summary>
    /// <param name="queryId">The <c>query_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResultsPage>> RetrieveTinyQueryResultAsync(
        Guid queryId,
        PetiteRequeteRetrieveTinyQueryResultOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPetiteRequeteApi.CreateTinyQueryRunAsync"/>, with the status and headers of the response.</summary>
    /// <param name="executeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<QueryRun>> CreateTinyQueryRunAsync(
        ExecuteRequest executeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPetiteRequeteApi.RetrieveTinyQueryRunAsync"/>, with the status and headers of the response.</summary>
    /// <param name="queryId">The <c>query_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<QueryRun>> RetrieveTinyQueryRunAsync(
        Guid queryId,
        PetiteRequeteRetrieveTinyQueryRunOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPetiteRequeteApi.RetrieveTinyQuerySchemaAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<TrinoMetadata>> RetrieveTinyQuerySchemaAsync(
        Guid dataDockId,
        PetiteRequeteRetrieveTinyQuerySchemaOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>petite_requete</c> operations. Get it from <see cref="HyperfluidClient.PetiteRequete"/>.</summary>
public sealed partial class PetiteRequeteApi : IPetiteRequeteApi
{
    internal PetiteRequeteApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IPetiteRequeteApi.WithRawResponse"/>
    public PetiteRequeteApiWithRawResponse WithRawResponse { get; }

    IPetiteRequeteApiWithRawResponse IPetiteRequeteApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<QueryHistoryEntry>> ListHarborTinyQueryAnalyticsSlowQueriesAsync(
        Guid harborId,
        PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListHarborTinyQueryAnalyticsSlowQueriesAsync(harborId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AnalyticsSummary> RetrieveHarborTinyQueryAnalyticsSummaryAsync(
        Guid harborId,
        PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveHarborTinyQueryAnalyticsSummaryAsync(harborId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AnalyticsTrends> ListHarborTinyQueryAnalyticsTrendsAsync(
        Guid harborId,
        PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListHarborTinyQueryAnalyticsTrendsAsync(harborId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public AsyncPager<PetiteRequeteListHarborTinyQueryHistoryPage, QueryHistoryEntry> ListHarborTinyQueryHistoryAsync(
        Guid harborId,
        PetiteRequeteListHarborTinyQueryHistoryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<PetiteRequeteListHarborTinyQueryHistoryPage, QueryHistoryPage, QueryHistoryEntry>(
            options?.Page ?? 0,
            0,
            pages: true,
            (param, ct) =>
                WithRawResponse.ListHarborTinyQueryHistoryAsync(
                    harborId,
                    (options ?? new()) with
                    {
                        Page = (long)param,
                    },
                    requestOptions,
                    ct
                ),
            (body, items, next) => new(body, items, next),
            body => body.Data,
            null,
            null,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public async Task<TinyQueryLimitsResponse> ListHarborTinyQueryLimitsAsync(
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListHarborTinyQueryLimitsAsync(harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public AsyncPager<PetiteRequeteListHarborTinyQueryQueriesPage, SavedQuery> ListHarborTinyQueryQueriesAsync(
        Guid harborId,
        PetiteRequeteListHarborTinyQueryQueriesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<PetiteRequeteListHarborTinyQueryQueriesPage, SavedQueriesPage, SavedQuery>(
            options?.Page ?? 0,
            0,
            pages: true,
            (param, ct) =>
                WithRawResponse.ListHarborTinyQueryQueriesAsync(
                    harborId,
                    (options ?? new()) with
                    {
                        Page = (long)param,
                    },
                    requestOptions,
                    ct
                ),
            (body, items, next) => new(body, items, next),
            body => body.Data,
            null,
            null,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public async Task<TagOptions> ListHarborTinyQueryQueriesTagsAsync(
        Guid harborId,
        PetiteRequeteListHarborTinyQueryQueriesTagsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListHarborTinyQueryQueriesTagsAsync(harborId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SqlCopilotResponse> TinyQueryCopilotGenerateAsync(
        SqlCopilotRequest sqlCopilotRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .TinyQueryCopilotGenerateAsync(sqlCopilotRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<QueryResult> TinyQueryExecuteAsync(
        ExecuteRequest executeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .TinyQueryExecuteAsync(executeRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<QueryHistoryEntry> RetrieveTinyQueryHistoryAsync(
        Guid historyId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveTinyQueryHistoryAsync(historyId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task CancelTinyQueryHistoryAsync(
        Guid historyId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.CancelTinyQueryHistoryAsync(historyId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<SavedQuery> CreateTinyQueryQueryAsync(
        CreateSavedQueryRequest createSavedQueryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateTinyQueryQueryAsync(createSavedQueryRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SavedQuery> RetrieveTinyQueryQueryAsync(
        Guid queryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveTinyQueryQueryAsync(queryId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SavedQuery> UpdateTinyQueryQueryAsync(
        Guid queryId,
        UpdateSavedQueryRequest updateSavedQueryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateTinyQueryQueryAsync(queryId, updateSavedQueryRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteTinyQueryQueryAsync(
        Guid queryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteTinyQueryQueryAsync(queryId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<QueryResult> RunTinyQueryQueryAsync(
        Guid queryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RunTinyQueryQueryAsync(queryId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ResultsPage> RetrieveTinyQueryResultAsync(
        Guid queryId,
        PetiteRequeteRetrieveTinyQueryResultOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveTinyQueryResultAsync(queryId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<QueryRun> CreateTinyQueryRunAsync(
        ExecuteRequest executeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateTinyQueryRunAsync(executeRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<QueryRun> RetrieveTinyQueryRunAsync(
        Guid queryId,
        PetiteRequeteRetrieveTinyQueryRunOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveTinyQueryRunAsync(queryId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<TrinoMetadata> RetrieveTinyQuerySchemaAsync(
        Guid dataDockId,
        PetiteRequeteRetrieveTinyQuerySchemaOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveTinyQuerySchemaAsync(dataDockId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>petite_requete</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class PetiteRequeteApiWithRawResponse : IPetiteRequeteApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal PetiteRequeteApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<QueryHistoryEntry>>> ListHarborTinyQueryAnalyticsSlowQueriesAsync(
        Guid harborId,
        PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/harbors/{harborIdSegment}/tiny-query/analytics/slow-queries",
            "petite_requete.list_harbor_tiny_query_analytics_slow_queries"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("time_range", options?.TimeRange);
        request.AddQuery("from", options?.From);
        request.AddQuery("to", options?.To);
        request.AddQuery("data_dock_id", options?.DataDockId);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("sort_by", options?.SortBy);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListQueryHistoryEntry,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AnalyticsSummary>> RetrieveHarborTinyQueryAnalyticsSummaryAsync(
        Guid harborId,
        PetiteRequeteRetrieveHarborTinyQueryAnalyticsSummaryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/harbors/{harborIdSegment}/tiny-query/analytics/summary",
            "petite_requete.retrieve_harbor_tiny_query_analytics_summary"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("time_range", options?.TimeRange);
        request.AddQuery("from", options?.From);
        request.AddQuery("to", options?.To);
        request.AddQuery("data_dock_id", options?.DataDockId);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AnalyticsSummary,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AnalyticsTrends>> ListHarborTinyQueryAnalyticsTrendsAsync(
        Guid harborId,
        PetiteRequeteListHarborTinyQueryAnalyticsTrendsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/harbors/{harborIdSegment}/tiny-query/analytics/trends",
            "petite_requete.list_harbor_tiny_query_analytics_trends"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("time_range", options?.TimeRange);
        request.AddQuery("from", options?.From);
        request.AddQuery("to", options?.To);
        request.AddQuery("data_dock_id", options?.DataDockId);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AnalyticsTrends,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<QueryHistoryPage>> ListHarborTinyQueryHistoryAsync(
        Guid harborId,
        PetiteRequeteListHarborTinyQueryHistoryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/harbors/{harborIdSegment}/tiny-query/history",
            "petite_requete.list_harbor_tiny_query_history"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("data_dock_id", options?.DataDockId);
        request.AddQuery("status", options?.Status);
        request.AddQuery("statement_type", options?.StatementType);
        request.AddQuery("search", options?.Search);
        request.AddQuery("scheduled_query_id", options?.ScheduledQueryId);
        request.AddQuery("sort", options?.Sort);
        request.AddQuery("dir", options?.Dir);
        request.AddQuery("page", options?.Page);
        request.AddQuery("per_page", options?.PerPage);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.QueryHistoryPage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<TinyQueryLimitsResponse>> ListHarborTinyQueryLimitsAsync(
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/harbors/{harborIdSegment}/tiny-query/limits",
            "petite_requete.list_harbor_tiny_query_limits"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.TinyQueryLimitsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SavedQueriesPage>> ListHarborTinyQueryQueriesAsync(
        Guid harborId,
        PetiteRequeteListHarborTinyQueryQueriesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/harbors/{harborIdSegment}/tiny-query/queries",
            "petite_requete.list_harbor_tiny_query_queries"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("data_dock_id", options?.DataDockId);
        request.AddQuery("visibility", options?.Visibility);
        request.AddQuery("search", options?.Search);
        request.AddQuery("mine", options?.Mine);
        request.AddQuery("scheduled", options?.Scheduled);
        request.AddQuery("failing", options?.Failing);
        request.AddQuery("suspended", options?.Suspended);
        request.AddQuery("never_run", options?.NeverRun);
        request.AddQuery("sort", options?.Sort);
        request.AddQuery("dir", options?.Dir);
        request.AddQuery("page", options?.Page);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("tags", options?.Tags);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SavedQueriesPage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<TagOptions>> ListHarborTinyQueryQueriesTagsAsync(
        Guid harborId,
        PetiteRequeteListHarborTinyQueryQueriesTagsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/harbors/{harborIdSegment}/tiny-query/queries/tags",
            "petite_requete.list_harbor_tiny_query_queries_tags"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("scheduled", options?.Scheduled);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.TagOptions,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SqlCopilotResponse>> TinyQueryCopilotGenerateAsync(
        SqlCopilotRequest sqlCopilotRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(sqlCopilotRequest);

        var request = new ApiRequest(
            HttpMethod.Post,
            "/api/v1/tiny-query/copilot/generate",
            "petite_requete.tiny_query_copilot_generate"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(sqlCopilotRequest, HyperfluidJsonContext.Default.SqlCopilotRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SqlCopilotResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<QueryResult>> TinyQueryExecuteAsync(
        ExecuteRequest executeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(executeRequest);

        var request = new ApiRequest(
            HttpMethod.Post,
            "/api/v1/tiny-query/execute",
            "petite_requete.tiny_query_execute"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(executeRequest, HyperfluidJsonContext.Default.ExecuteRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.QueryResult,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<QueryHistoryEntry>> RetrieveTinyQueryHistoryAsync(
        Guid historyId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var historyIdSegment = ApiRequest.EncodePathParam(
            "history_id",
            historyId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/tiny-query/history/{historyIdSegment}",
            "petite_requete.retrieve_tiny_query_history"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.QueryHistoryEntry,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> CancelTinyQueryHistoryAsync(
        Guid historyId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var historyIdSegment = ApiRequest.EncodePathParam(
            "history_id",
            historyId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/tiny-query/history/{historyIdSegment}/cancel",
            "petite_requete.cancel_tiny_query_history"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SavedQuery>> CreateTinyQueryQueryAsync(
        CreateSavedQueryRequest createSavedQueryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createSavedQueryRequest);

        var request = new ApiRequest(
            HttpMethod.Post,
            "/api/v1/tiny-query/queries",
            "petite_requete.create_tiny_query_query"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createSavedQueryRequest, HyperfluidJsonContext.Default.CreateSavedQueryRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SavedQuery,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SavedQuery>> RetrieveTinyQueryQueryAsync(
        Guid queryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var queryIdSegment = ApiRequest.EncodePathParam(
            "query_id",
            queryId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/tiny-query/queries/{queryIdSegment}",
            "petite_requete.retrieve_tiny_query_query"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SavedQuery,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SavedQuery>> UpdateTinyQueryQueryAsync(
        Guid queryId,
        UpdateSavedQueryRequest updateSavedQueryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateSavedQueryRequest);

        var queryIdSegment = ApiRequest.EncodePathParam(
            "query_id",
            queryId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/tiny-query/queries/{queryIdSegment}",
            "petite_requete.update_tiny_query_query"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateSavedQueryRequest, HyperfluidJsonContext.Default.UpdateSavedQueryRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SavedQuery,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteTinyQueryQueryAsync(
        Guid queryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var queryIdSegment = ApiRequest.EncodePathParam(
            "query_id",
            queryId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/tiny-query/queries/{queryIdSegment}",
            "petite_requete.delete_tiny_query_query"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<QueryResult>> RunTinyQueryQueryAsync(
        Guid queryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var queryIdSegment = ApiRequest.EncodePathParam(
            "query_id",
            queryId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/tiny-query/queries/{queryIdSegment}/run",
            "petite_requete.run_tiny_query_query"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.QueryResult,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ResultsPage>> RetrieveTinyQueryResultAsync(
        Guid queryId,
        PetiteRequeteRetrieveTinyQueryResultOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var queryIdSegment = ApiRequest.EncodePathParam(
            "query_id",
            queryId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/tiny-query/results/{queryIdSegment}",
            "petite_requete.retrieve_tiny_query_result"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("offset", options?.Offset);
        request.AddQuery("limit", options?.Limit);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ResultsPage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<QueryRun>> CreateTinyQueryRunAsync(
        ExecuteRequest executeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(executeRequest);

        var request = new ApiRequest(
            HttpMethod.Post,
            "/api/v1/tiny-query/runs",
            "petite_requete.create_tiny_query_run"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(executeRequest, HyperfluidJsonContext.Default.ExecuteRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.QueryRun,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<QueryRun>> RetrieveTinyQueryRunAsync(
        Guid queryId,
        PetiteRequeteRetrieveTinyQueryRunOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var queryIdSegment = ApiRequest.EncodePathParam(
            "query_id",
            queryId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/tiny-query/runs/{queryIdSegment}",
            "petite_requete.retrieve_tiny_query_run"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("wait_seconds", options?.WaitSeconds);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.QueryRun,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<TrinoMetadata>> RetrieveTinyQuerySchemaAsync(
        Guid dataDockId,
        PetiteRequeteRetrieveTinyQuerySchemaOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var dataDockIdSegment = ApiRequest.EncodePathParam(
            "data_dock_id",
            dataDockId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/tiny-query/schema/{dataDockIdSegment}",
            "petite_requete.retrieve_tiny_query_schema"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("refresh", options?.Refresh);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.TrinoMetadata,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="PetiteRequeteApi.ListHarborTinyQueryHistoryAsync"/>: its <see cref="QueryHistoryPage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class PetiteRequeteListHarborTinyQueryHistoryPage
    : Page<PetiteRequeteListHarborTinyQueryHistoryPage, QueryHistoryPage, QueryHistoryEntry>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public PetiteRequeteListHarborTinyQueryHistoryPage(
        QueryHistoryPage body,
        IReadOnlyList<QueryHistoryEntry> items,
        Func<CancellationToken, Task<PetiteRequeteListHarborTinyQueryHistoryPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="QueryHistoryPage.Data"/>
    public IReadOnlyList<QueryHistoryEntry> Data => Body.Data;

    /// <inheritdoc cref="QueryHistoryPage.Limit"/>
    public long Limit => Body.Limit;

    /// <inheritdoc cref="QueryHistoryPage.Page"/>
    public long Page => Body.Page;

    /// <inheritdoc cref="QueryHistoryPage.Total"/>
    public long Total => Body.Total;
}

/// <summary>A page of <see cref="PetiteRequeteApi.ListHarborTinyQueryQueriesAsync"/>: its <see cref="SavedQueriesPage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class PetiteRequeteListHarborTinyQueryQueriesPage
    : Page<PetiteRequeteListHarborTinyQueryQueriesPage, SavedQueriesPage, SavedQuery>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public PetiteRequeteListHarborTinyQueryQueriesPage(
        SavedQueriesPage body,
        IReadOnlyList<SavedQuery> items,
        Func<CancellationToken, Task<PetiteRequeteListHarborTinyQueryQueriesPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="SavedQueriesPage.Data"/>
    public IReadOnlyList<SavedQuery> Data => Body.Data;

    /// <inheritdoc cref="SavedQueriesPage.Limit"/>
    public long Limit => Body.Limit;

    /// <inheritdoc cref="SavedQueriesPage.Page"/>
    public long Page => Body.Page;

    /// <inheritdoc cref="SavedQueriesPage.Total"/>
    public long Total => Body.Total;
}
