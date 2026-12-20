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

/// <summary>The <c>deferred_inference.async_jobs</c> operations, as <see cref="IDeferredInferenceApi.AsyncJobs"/> exposes them; mock it in tests.</summary>
public interface IDeferredInferenceAsyncJobsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDeferredInferenceAsyncJobsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Batches and async requests of the organization, newest first.
    /// </summary>
    /// <remarks>
    /// Metadata only. <c>kind</c> separates batches from async requests; <c>state</c> narrows to one state.
    /// Pass the last <c>id</c> as <c>after</c> for the next page.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<LlmAsyncJobList> ListAsync(
        Guid organizationId,
        DeferredInferenceAsyncJobsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// One batch or async request: progress counters, tokens, errors of a rejected batch and the
    /// ids of its files.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="jobId">The <c>job_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<LlmAsyncJobView> RetrieveAsync(
        Guid organizationId,
        Guid jobId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Ask a batch or an async request to stop. Requires <c>llm_async_job:cancel</c>.
    /// </summary>
    /// <remarks>
    /// Items not started are cancelled; items already running finish and are kept. Asking again, or
    /// asking for a job that already stopped, answers the job as it is.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="jobId">The <c>job_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<LlmAsyncJobView> CancelAsync(
        Guid organizationId,
        Guid jobId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>deferred_inference.async_jobs</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDeferredInferenceAsyncJobsApiWithRawResponse
{
    /// <summary><see cref="IDeferredInferenceAsyncJobsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<LlmAsyncJobList>> ListAsync(
        Guid organizationId,
        DeferredInferenceAsyncJobsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDeferredInferenceAsyncJobsApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="jobId">The <c>job_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<LlmAsyncJobView>> RetrieveAsync(
        Guid organizationId,
        Guid jobId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDeferredInferenceAsyncJobsApi.CancelAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="jobId">The <c>job_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<LlmAsyncJobView>> CancelAsync(
        Guid organizationId,
        Guid jobId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>deferred_inference.async_jobs</c> operations. Get it from <see cref="DeferredInferenceApi.AsyncJobs"/>.</summary>
public sealed partial class DeferredInferenceAsyncJobsApi : IDeferredInferenceAsyncJobsApi
{
    internal DeferredInferenceAsyncJobsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDeferredInferenceAsyncJobsApi.WithRawResponse"/>
    public DeferredInferenceAsyncJobsApiWithRawResponse WithRawResponse { get; }

    IDeferredInferenceAsyncJobsApiWithRawResponse IDeferredInferenceAsyncJobsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<LlmAsyncJobList> ListAsync(
        Guid organizationId,
        DeferredInferenceAsyncJobsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<LlmAsyncJobView> RetrieveAsync(
        Guid organizationId,
        Guid jobId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, jobId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<LlmAsyncJobView> CancelAsync(
        Guid organizationId,
        Guid jobId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CancelAsync(organizationId, jobId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>deferred_inference.async_jobs</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DeferredInferenceAsyncJobsApiWithRawResponse : IDeferredInferenceAsyncJobsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DeferredInferenceAsyncJobsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<LlmAsyncJobList>> ListAsync(
        Guid organizationId,
        DeferredInferenceAsyncJobsListOptions? options = null,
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
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/sapience/async-jobs",
            "deferred_inference_async_jobs.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("state", options?.State);
        request.AddQuery("kind", options?.Kind);
        request.AddQuery("after", options?.After);
        request.AddQuery("limit", options?.Limit);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.LlmAsyncJobList,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<LlmAsyncJobView>> RetrieveAsync(
        Guid organizationId,
        Guid jobId,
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
        var jobIdSegment = ApiRequest.EncodePathParam(
            "job_id",
            jobId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/sapience/async-jobs/{jobIdSegment}",
            "deferred_inference_async_jobs.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.LlmAsyncJobView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<LlmAsyncJobView>> CancelAsync(
        Guid organizationId,
        Guid jobId,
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
        var jobIdSegment = ApiRequest.EncodePathParam(
            "job_id",
            jobId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/sapience/async-jobs/{jobIdSegment}/cancel",
            "deferred_inference_async_jobs.cancel"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.LlmAsyncJobView,
            requestOptions,
            cancellationToken
        );
    }
}
