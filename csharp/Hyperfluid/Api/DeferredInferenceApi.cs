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

/// <summary>The <c>deferred_inference</c> operations, as <see cref="IHyperfluidClient.DeferredInference"/> exposes them; mock it in tests.</summary>
public interface IDeferredInferenceApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDeferredInferenceApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>async_files</c> operations.</summary>
    IDeferredInferenceAsyncFilesApi AsyncFiles { get; }

    /// <summary>The <c>async_jobs</c> operations.</summary>
    IDeferredInferenceAsyncJobsApi AsyncJobs { get; }

    /// <summary>
    /// How many batches, async requests and files the organization has: the totals of the three
    /// lists of the Deferred page.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<LlmAsyncCounts> ListOrganizationSapienceAsyncCountsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// How long the organization keeps the content of its batches and async requests after they end:
    /// the value in force, where it comes from, and the bounds of a new value.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<LlmAsyncRetentionView> RetrieveOrganizationSapienceAsyncRetentionAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Set how long the organization keeps the content of its batches and async requests after they
    /// end. Requires <c>llm_async_job:set_retention</c>.
    /// </summary>
    /// <remarks>
    /// Whole hours within the rule's bounds (1 to 720). Applies to jobs that end after the change: a
    /// job already ended keeps the date it was given. The change is recorded in the organization's
    /// audit log.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="setLlmAsyncRetentionBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<LlmAsyncRetentionView> UpdateOrganizationSapienceAsyncRetentionAsync(
        Guid organizationId,
        SetLlmAsyncRetentionBody setLlmAsyncRetentionBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Stored bytes and queued items of the organization against the platform's limits.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<LlmAsyncUsageView> RetrieveOrganizationSapienceAsyncUsageAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>deferred_inference</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDeferredInferenceApiWithRawResponse
{
    /// <summary>The <c>async_files</c> operations, returning the status and headers of the response with its body.</summary>
    IDeferredInferenceAsyncFilesApiWithRawResponse AsyncFiles { get; }

    /// <summary>The <c>async_jobs</c> operations, returning the status and headers of the response with its body.</summary>
    IDeferredInferenceAsyncJobsApiWithRawResponse AsyncJobs { get; }

    /// <summary><see cref="IDeferredInferenceApi.ListOrganizationSapienceAsyncCountsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<LlmAsyncCounts>> ListOrganizationSapienceAsyncCountsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDeferredInferenceApi.RetrieveOrganizationSapienceAsyncRetentionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<LlmAsyncRetentionView>> RetrieveOrganizationSapienceAsyncRetentionAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDeferredInferenceApi.UpdateOrganizationSapienceAsyncRetentionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="setLlmAsyncRetentionBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<LlmAsyncRetentionView>> UpdateOrganizationSapienceAsyncRetentionAsync(
        Guid organizationId,
        SetLlmAsyncRetentionBody setLlmAsyncRetentionBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDeferredInferenceApi.RetrieveOrganizationSapienceAsyncUsageAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<LlmAsyncUsageView>> RetrieveOrganizationSapienceAsyncUsageAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>deferred_inference</c> operations. Get it from <see cref="HyperfluidClient.DeferredInference"/>.</summary>
public sealed partial class DeferredInferenceApi : IDeferredInferenceApi
{
    internal DeferredInferenceApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        AsyncFiles = new(transport);
        AsyncJobs = new(transport);
    }

    /// <inheritdoc cref="IDeferredInferenceApi.WithRawResponse"/>
    public DeferredInferenceApiWithRawResponse WithRawResponse { get; }

    IDeferredInferenceApiWithRawResponse IDeferredInferenceApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IDeferredInferenceApi.AsyncFiles"/>
    public DeferredInferenceAsyncFilesApi AsyncFiles { get; }

    IDeferredInferenceAsyncFilesApi IDeferredInferenceApi.AsyncFiles => AsyncFiles;

    /// <inheritdoc cref="IDeferredInferenceApi.AsyncJobs"/>
    public DeferredInferenceAsyncJobsApi AsyncJobs { get; }

    IDeferredInferenceAsyncJobsApi IDeferredInferenceApi.AsyncJobs => AsyncJobs;

    /// <inheritdoc/>
    public async Task<LlmAsyncCounts> ListOrganizationSapienceAsyncCountsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationSapienceAsyncCountsAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<LlmAsyncRetentionView> RetrieveOrganizationSapienceAsyncRetentionAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationSapienceAsyncRetentionAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<LlmAsyncRetentionView> UpdateOrganizationSapienceAsyncRetentionAsync(
        Guid organizationId,
        SetLlmAsyncRetentionBody setLlmAsyncRetentionBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateOrganizationSapienceAsyncRetentionAsync(
                organizationId,
                setLlmAsyncRetentionBody,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<LlmAsyncUsageView> RetrieveOrganizationSapienceAsyncUsageAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationSapienceAsyncUsageAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>deferred_inference</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DeferredInferenceApiWithRawResponse : IDeferredInferenceApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DeferredInferenceApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        AsyncFiles = new(transport);
        AsyncJobs = new(transport);
    }

    /// <inheritdoc cref="IDeferredInferenceApiWithRawResponse.AsyncFiles"/>
    public DeferredInferenceAsyncFilesApiWithRawResponse AsyncFiles { get; }

    IDeferredInferenceAsyncFilesApiWithRawResponse IDeferredInferenceApiWithRawResponse.AsyncFiles => AsyncFiles;

    /// <inheritdoc cref="IDeferredInferenceApiWithRawResponse.AsyncJobs"/>
    public DeferredInferenceAsyncJobsApiWithRawResponse AsyncJobs { get; }

    IDeferredInferenceAsyncJobsApiWithRawResponse IDeferredInferenceApiWithRawResponse.AsyncJobs => AsyncJobs;

    /// <inheritdoc/>
    public Task<ApiResponse<LlmAsyncCounts>> ListOrganizationSapienceAsyncCountsAsync(
        Guid organizationId,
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
            $"/api/v1/organizations/{organizationIdSegment}/sapience/async-counts",
            "deferred_inference.list_organization_sapience_async_counts"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.LlmAsyncCounts,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<LlmAsyncRetentionView>> RetrieveOrganizationSapienceAsyncRetentionAsync(
        Guid organizationId,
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
            $"/api/v1/organizations/{organizationIdSegment}/sapience/async-retention",
            "deferred_inference.retrieve_organization_sapience_async_retention"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.LlmAsyncRetentionView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<LlmAsyncRetentionView>> UpdateOrganizationSapienceAsyncRetentionAsync(
        Guid organizationId,
        SetLlmAsyncRetentionBody setLlmAsyncRetentionBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(setLlmAsyncRetentionBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/sapience/async-retention",
            "deferred_inference.update_organization_sapience_async_retention"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(setLlmAsyncRetentionBody, HyperfluidJsonContext.Default.SetLlmAsyncRetentionBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.LlmAsyncRetentionView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<LlmAsyncUsageView>> RetrieveOrganizationSapienceAsyncUsageAsync(
        Guid organizationId,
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
            $"/api/v1/organizations/{organizationIdSegment}/sapience/async-usage",
            "deferred_inference.retrieve_organization_sapience_async_usage"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.LlmAsyncUsageView,
            requestOptions,
            cancellationToken
        );
    }
}
