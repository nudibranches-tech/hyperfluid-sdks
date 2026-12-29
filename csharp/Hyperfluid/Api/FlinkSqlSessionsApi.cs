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

/// <summary>The <c>flink_sql.sessions</c> operations, as <see cref="IFlinkSqlApi.Sessions"/> exposes them; mock it in tests.</summary>
public interface IFlinkSqlSessionsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IFlinkSqlSessionsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/flink-deployments/{deployment_id}/sql/sessions</c>.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OpenFlinkSqlSessionResponse> CreateAsync(
        Guid deploymentId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}</c>.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task CloseAsync(
        Guid deploymentId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/operations/{operation_id}/results</c>.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="operationId">The <c>operation_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<FlinkSqlResultsResponse> ListOperationResultsAsync(
        Guid deploymentId,
        Guid sessionId,
        Guid operationId,
        FlinkSqlSessionsListOperationResultsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/statements</c>.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="executeFlinkSqlStatementRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ExecuteFlinkSqlStatementResponse> CreateStatementAsync(
        Guid deploymentId,
        Guid sessionId,
        ExecuteFlinkSqlStatementRequest executeFlinkSqlStatementRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>flink_sql.sessions</c> operations, returning the status and headers of the response with its body.</summary>
public interface IFlinkSqlSessionsApiWithRawResponse
{
    /// <summary><see cref="IFlinkSqlSessionsApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OpenFlinkSqlSessionResponse>> CreateAsync(
        Guid deploymentId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IFlinkSqlSessionsApi.CloseAsync"/>, with the status and headers of the response.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> CloseAsync(
        Guid deploymentId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IFlinkSqlSessionsApi.ListOperationResultsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="operationId">The <c>operation_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FlinkSqlResultsResponse>> ListOperationResultsAsync(
        Guid deploymentId,
        Guid sessionId,
        Guid operationId,
        FlinkSqlSessionsListOperationResultsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IFlinkSqlSessionsApi.CreateStatementAsync"/>, with the status and headers of the response.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="executeFlinkSqlStatementRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ExecuteFlinkSqlStatementResponse>> CreateStatementAsync(
        Guid deploymentId,
        Guid sessionId,
        ExecuteFlinkSqlStatementRequest executeFlinkSqlStatementRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>flink_sql.sessions</c> operations. Get it from <see cref="FlinkSqlApi.Sessions"/>.</summary>
public sealed partial class FlinkSqlSessionsApi : IFlinkSqlSessionsApi
{
    internal FlinkSqlSessionsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IFlinkSqlSessionsApi.WithRawResponse"/>
    public FlinkSqlSessionsApiWithRawResponse WithRawResponse { get; }

    IFlinkSqlSessionsApiWithRawResponse IFlinkSqlSessionsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<OpenFlinkSqlSessionResponse> CreateAsync(
        Guid deploymentId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(deploymentId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task CloseAsync(
        Guid deploymentId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.CloseAsync(deploymentId, sessionId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<FlinkSqlResultsResponse> ListOperationResultsAsync(
        Guid deploymentId,
        Guid sessionId,
        Guid operationId,
        FlinkSqlSessionsListOperationResultsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOperationResultsAsync(deploymentId, sessionId, operationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ExecuteFlinkSqlStatementResponse> CreateStatementAsync(
        Guid deploymentId,
        Guid sessionId,
        ExecuteFlinkSqlStatementRequest executeFlinkSqlStatementRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateStatementAsync(
                deploymentId,
                sessionId,
                executeFlinkSqlStatementRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>flink_sql.sessions</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class FlinkSqlSessionsApiWithRawResponse : IFlinkSqlSessionsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal FlinkSqlSessionsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<OpenFlinkSqlSessionResponse>> CreateAsync(
        Guid deploymentId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var deploymentIdSegment = ApiRequest.EncodePathParam(
            "deployment_id",
            deploymentId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/flink-deployments/{deploymentIdSegment}/sql/sessions",
            "flink_sql_sessions.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OpenFlinkSqlSessionResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> CloseAsync(
        Guid deploymentId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var deploymentIdSegment = ApiRequest.EncodePathParam(
            "deployment_id",
            deploymentId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/flink-deployments/{deploymentIdSegment}/sql/sessions/{sessionIdSegment}",
            "flink_sql_sessions.close"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<FlinkSqlResultsResponse>> ListOperationResultsAsync(
        Guid deploymentId,
        Guid sessionId,
        Guid operationId,
        FlinkSqlSessionsListOperationResultsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var deploymentIdSegment = ApiRequest.EncodePathParam(
            "deployment_id",
            deploymentId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var operationIdSegment = ApiRequest.EncodePathParam(
            "operation_id",
            operationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/flink-deployments/{deploymentIdSegment}/sql/sessions/{sessionIdSegment}/operations/{operationIdSegment}/results",
            "flink_sql_sessions.list_operation_results"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
            new("504", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("token", options?.Token);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FlinkSqlResultsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ExecuteFlinkSqlStatementResponse>> CreateStatementAsync(
        Guid deploymentId,
        Guid sessionId,
        ExecuteFlinkSqlStatementRequest executeFlinkSqlStatementRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(executeFlinkSqlStatementRequest);

        var deploymentIdSegment = ApiRequest.EncodePathParam(
            "deployment_id",
            deploymentId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/flink-deployments/{deploymentIdSegment}/sql/sessions/{sessionIdSegment}/statements",
            "flink_sql_sessions.create_statement"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            executeFlinkSqlStatementRequest,
            HyperfluidJsonContext.Default.ExecuteFlinkSqlStatementRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ExecuteFlinkSqlStatementResponse,
            requestOptions,
            cancellationToken
        );
    }
}
