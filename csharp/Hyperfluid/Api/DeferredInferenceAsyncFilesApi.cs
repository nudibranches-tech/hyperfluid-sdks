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

/// <summary>The <c>deferred_inference.async_files</c> operations, as <see cref="IDeferredInferenceApi.AsyncFiles"/> exposes them; mock it in tests.</summary>
public interface IDeferredInferenceAsyncFilesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDeferredInferenceAsyncFilesApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Files of the organization: batch inputs, and the outputs and error files of finished batches.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<LlmAsyncFileList> ListAsync(
        Guid organizationId,
        DeferredInferenceAsyncFilesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// One file's metadata. Its content is downloaded through the public <c>/v1/files</c> API.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="fileId">The <c>file_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<LlmAsyncFileView> RetrieveAsync(
        Guid organizationId,
        Guid fileId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>deferred_inference.async_files</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDeferredInferenceAsyncFilesApiWithRawResponse
{
    /// <summary><see cref="IDeferredInferenceAsyncFilesApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<LlmAsyncFileList>> ListAsync(
        Guid organizationId,
        DeferredInferenceAsyncFilesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDeferredInferenceAsyncFilesApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="fileId">The <c>file_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<LlmAsyncFileView>> RetrieveAsync(
        Guid organizationId,
        Guid fileId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>deferred_inference.async_files</c> operations. Get it from <see cref="DeferredInferenceApi.AsyncFiles"/>.</summary>
public sealed partial class DeferredInferenceAsyncFilesApi : IDeferredInferenceAsyncFilesApi
{
    internal DeferredInferenceAsyncFilesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDeferredInferenceAsyncFilesApi.WithRawResponse"/>
    public DeferredInferenceAsyncFilesApiWithRawResponse WithRawResponse { get; }

    IDeferredInferenceAsyncFilesApiWithRawResponse IDeferredInferenceAsyncFilesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<LlmAsyncFileList> ListAsync(
        Guid organizationId,
        DeferredInferenceAsyncFilesListOptions? options = null,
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
    public async Task<LlmAsyncFileView> RetrieveAsync(
        Guid organizationId,
        Guid fileId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, fileId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>deferred_inference.async_files</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DeferredInferenceAsyncFilesApiWithRawResponse : IDeferredInferenceAsyncFilesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DeferredInferenceAsyncFilesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<LlmAsyncFileList>> ListAsync(
        Guid organizationId,
        DeferredInferenceAsyncFilesListOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/sapience/async-files",
            "deferred_inference_async_files.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("purpose", options?.Purpose);
        request.AddQuery("after", options?.After);
        request.AddQuery("limit", options?.Limit);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.LlmAsyncFileList,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<LlmAsyncFileView>> RetrieveAsync(
        Guid organizationId,
        Guid fileId,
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
        var fileIdSegment = ApiRequest.EncodePathParam(
            "file_id",
            fileId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/sapience/async-files/{fileIdSegment}",
            "deferred_inference_async_files.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.LlmAsyncFileView,
            requestOptions,
            cancellationToken
        );
    }
}
