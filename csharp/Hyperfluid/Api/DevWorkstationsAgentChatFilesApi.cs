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

/// <summary>The <c>dev_workstations_agent_chat.files</c> operations, as <see cref="IDevWorkstationsAgentChatApi.Files"/> exposes them; mock it in tests.</summary>
public interface IDevWorkstationsAgentChatFilesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsAgentChatFilesApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/agent/files</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<WorkstationFile>> ListAsync(
        Guid id,
        DevWorkstationsAgentChatFilesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The quick-open fallback: the files of one clone whose path contains the
    /// query's characters in order (<c>git ls-files -co --exclude-standard</c>, so
    /// <c>.gitignore</c> is honoured).
    /// </summary>
    /// <remarks>
    /// The browser ranks the listing it already holds and calls this only for a
    /// root whose listing came back truncated (D10.4). The query is data: it is
    /// turned into a case-insensitive subsequence pattern here, every character
    /// escaped, so nothing the user types is ever a regex. The permit, the origin
    /// check and the hardened git are the listing's.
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
    Task<WorkstationFileFindResponse> FindAsync(
        Guid id,
        DevWorkstationsAgentChatFilesFindOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_agent_chat.files</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDevWorkstationsAgentChatFilesApiWithRawResponse
{
    /// <summary><see cref="IDevWorkstationsAgentChatFilesApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<WorkstationFile>>> ListAsync(
        Guid id,
        DevWorkstationsAgentChatFilesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsAgentChatFilesApi.FindAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<WorkstationFileFindResponse>> FindAsync(
        Guid id,
        DevWorkstationsAgentChatFilesFindOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_agent_chat.files</c> operations. Get it from <see cref="DevWorkstationsAgentChatApi.Files"/>.</summary>
public sealed partial class DevWorkstationsAgentChatFilesApi : IDevWorkstationsAgentChatFilesApi
{
    internal DevWorkstationsAgentChatFilesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsAgentChatFilesApi.WithRawResponse"/>
    public DevWorkstationsAgentChatFilesApiWithRawResponse WithRawResponse { get; }

    IDevWorkstationsAgentChatFilesApiWithRawResponse IDevWorkstationsAgentChatFilesApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<WorkstationFile>> ListAsync(
        Guid id,
        DevWorkstationsAgentChatFilesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(id, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<WorkstationFileFindResponse> FindAsync(
        Guid id,
        DevWorkstationsAgentChatFilesFindOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .FindAsync(id, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>dev_workstations_agent_chat.files</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DevWorkstationsAgentChatFilesApiWithRawResponse : IDevWorkstationsAgentChatFilesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DevWorkstationsAgentChatFilesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<WorkstationFile>>> ListAsync(
        Guid id,
        DevWorkstationsAgentChatFilesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/agent/files",
            "dev_workstations_agent_chat_files.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
            new("504", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("query", options?.Query);
        request.AddQuery("repo", options?.Repo);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListWorkstationFile,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<WorkstationFileFindResponse>> FindAsync(
        Guid id,
        DevWorkstationsAgentChatFilesFindOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(options);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/agent/files/find",
            "dev_workstations_agent_chat_files.find"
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
        request.AddQuery("limit", options.Limit);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.WorkstationFileFindResponse,
            requestOptions,
            cancellationToken
        );
    }
}
