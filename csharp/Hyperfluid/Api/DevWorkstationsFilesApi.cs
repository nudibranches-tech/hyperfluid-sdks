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

/// <summary>The <c>dev_workstations_files</c> operations, as <see cref="IHyperfluidClient.DevWorkstationsFiles"/> exposes them; mock it in tests.</summary>
public interface IDevWorkstationsFilesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsFilesApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>file</c> operations.</summary>
    IDevWorkstationsFilesFileApi File { get; }

    /// <summary>Calls <c>POST /api/dev/workstations/{id}/agent/folder</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="createFolderRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task CreateFolderAsync(
        Guid id,
        CreateFolderRequest createFolderRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Search the text of the files of one clone.
    /// </summary>
    /// <remarks>
    /// One read-exec permit per workstation is held for the whole search; a
    /// request waits up to 5 s for it before it is answered 429, so a fan-out over
    /// several clones queues instead of failing. The clone must still be the
    /// registered repository.
    /// </remarks>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<WorkstationSearchResponse> SearchWorkstationAsync(
        Guid id,
        DevWorkstationsFilesSearchWorkstationOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_files</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDevWorkstationsFilesApiWithRawResponse
{
    /// <summary>The <c>file</c> operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsFilesFileApiWithRawResponse File { get; }

    /// <summary><see cref="IDevWorkstationsFilesApi.CreateFolderAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="createFolderRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> CreateFolderAsync(
        Guid id,
        CreateFolderRequest createFolderRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsFilesApi.SearchWorkstationAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<WorkstationSearchResponse>> SearchWorkstationAsync(
        Guid id,
        DevWorkstationsFilesSearchWorkstationOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_files</c> operations. Get it from <see cref="HyperfluidClient.DevWorkstationsFiles"/>.</summary>
public sealed partial class DevWorkstationsFilesApi : IDevWorkstationsFilesApi
{
    internal DevWorkstationsFilesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        File = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsFilesApi.WithRawResponse"/>
    public DevWorkstationsFilesApiWithRawResponse WithRawResponse { get; }

    IDevWorkstationsFilesApiWithRawResponse IDevWorkstationsFilesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IDevWorkstationsFilesApi.File"/>
    public DevWorkstationsFilesFileApi File { get; }

    IDevWorkstationsFilesFileApi IDevWorkstationsFilesApi.File => File;

    /// <inheritdoc/>
    public Task CreateFolderAsync(
        Guid id,
        CreateFolderRequest createFolderRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.CreateFolderAsync(id, createFolderRequest, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<WorkstationSearchResponse> SearchWorkstationAsync(
        Guid id,
        DevWorkstationsFilesSearchWorkstationOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .SearchWorkstationAsync(id, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>dev_workstations_files</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DevWorkstationsFilesApiWithRawResponse : IDevWorkstationsFilesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DevWorkstationsFilesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        File = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsFilesApiWithRawResponse.File"/>
    public DevWorkstationsFilesFileApiWithRawResponse File { get; }

    IDevWorkstationsFilesFileApiWithRawResponse IDevWorkstationsFilesApiWithRawResponse.File => File;

    /// <inheritdoc/>
    public Task<ApiResponse> CreateFolderAsync(
        Guid id,
        CreateFolderRequest createFolderRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createFolderRequest);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/workstations/{idSegment}/agent/folder",
            "dev_workstations_files.create_folder"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createFolderRequest, HyperfluidJsonContext.Default.CreateFolderRequest);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<WorkstationSearchResponse>> SearchWorkstationAsync(
        Guid id,
        DevWorkstationsFilesSearchWorkstationOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(options);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/agent/search",
            "dev_workstations_files.search_workstation"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
            new("504", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("q", options.Q);
        request.AddQuery("repo", options.Repo);
        request.AddQuery("regex", options.Regex);
        request.AddQuery("case_sensitive", options.CaseSensitive);
        request.AddQuery("whole_word", options.WholeWord);
        request.AddQuery("include", options.Include);
        request.AddQuery("exclude", options.Exclude);
        request.AddQuery("limit", options.Limit);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.WorkstationSearchResponse,
            requestOptions,
            cancellationToken
        );
    }
}
