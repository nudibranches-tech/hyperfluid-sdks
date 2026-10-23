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

/// <summary>The <c>nextflow.runs.tasks</c> operations, as <see cref="INextflowRunsApi.Tasks"/> exposes them; mock it in tests.</summary>
public interface INextflowRunsTasksApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    INextflowRunsTasksApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="nextflowId">The <c>nextflow_id</c> path parameter.</param>
    /// <param name="runId">The <c>run_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<NextflowRunTaskResponse>> ListAsync(
        Guid organizationId,
        Guid nextflowId,
        Guid runId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="nextflowId">The <c>nextflow_id</c> path parameter.</param>
    /// <param name="runId">The <c>run_id</c> path parameter.</param>
    /// <param name="podName">The <c>pod_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EventStream> ListLogsAsync(
        Guid organizationId,
        Guid nextflowId,
        Guid runId,
        string podName,
        NextflowRunsTasksListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>nextflow.runs.tasks</c> operations, returning the status and headers of the response with its body.</summary>
public interface INextflowRunsTasksApiWithRawResponse
{
    /// <summary><see cref="INextflowRunsTasksApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="nextflowId">The <c>nextflow_id</c> path parameter.</param>
    /// <param name="runId">The <c>run_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<NextflowRunTaskResponse>>> ListAsync(
        Guid organizationId,
        Guid nextflowId,
        Guid runId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="INextflowRunsTasksApi.ListLogsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="nextflowId">The <c>nextflow_id</c> path parameter.</param>
    /// <param name="runId">The <c>run_id</c> path parameter.</param>
    /// <param name="podName">The <c>pod_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EventStream>> ListLogsAsync(
        Guid organizationId,
        Guid nextflowId,
        Guid runId,
        string podName,
        NextflowRunsTasksListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>nextflow.runs.tasks</c> operations. Get it from <see cref="NextflowRunsApi.Tasks"/>.</summary>
public sealed partial class NextflowRunsTasksApi : INextflowRunsTasksApi
{
    internal NextflowRunsTasksApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="INextflowRunsTasksApi.WithRawResponse"/>
    public NextflowRunsTasksApiWithRawResponse WithRawResponse { get; }

    INextflowRunsTasksApiWithRawResponse INextflowRunsTasksApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<NextflowRunTaskResponse>> ListAsync(
        Guid organizationId,
        Guid nextflowId,
        Guid runId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, nextflowId, runId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<EventStream> ListLogsAsync(
        Guid organizationId,
        Guid nextflowId,
        Guid runId,
        string podName,
        NextflowRunsTasksListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListLogsAsync(organizationId, nextflowId, runId, podName, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>nextflow.runs.tasks</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class NextflowRunsTasksApiWithRawResponse : INextflowRunsTasksApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal NextflowRunsTasksApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<NextflowRunTaskResponse>>> ListAsync(
        Guid organizationId,
        Guid nextflowId,
        Guid runId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var nextflowIdSegment = ApiRequest.EncodePathParam(
            "nextflow_id",
            nextflowId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var runIdSegment = ApiRequest.EncodePathParam(
            "run_id",
            runId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/nextflows/{nextflowIdSegment}/runs/{runIdSegment}/tasks",
            "nextflow_runs_tasks.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListNextflowRunTaskResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EventStream>> ListLogsAsync(
        Guid organizationId,
        Guid nextflowId,
        Guid runId,
        string podName,
        NextflowRunsTasksListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(podName);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var nextflowIdSegment = ApiRequest.EncodePathParam(
            "nextflow_id",
            nextflowId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var runIdSegment = ApiRequest.EncodePathParam(
            "run_id",
            runId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/nextflows/{nextflowIdSegment}/runs/{runIdSegment}/tasks/{Uri.EscapeDataString(podName)}/logs",
            "nextflow_runs_tasks.list_logs"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("tail_lines", options?.TailLines);
        return _transport.SendEventStreamAsync(request, requestOptions, cancellationToken);
    }
}
