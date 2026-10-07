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

/// <summary>The <c>changelogs</c> operations, as <see cref="IHyperfluidClient.Changelogs"/> exposes them; mock it in tests.</summary>
public interface IChangelogsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IChangelogsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Published release notes, newest first.
    /// </summary>
    /// <remarks>
    /// Platform-wide, so there is no organization in the path and no membership to
    /// check: every authenticated user of the deployment sees the same list.
    /// Drafts never appear — the repository selects on <c>published</c> server-side.
    /// </remarks>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ListChangelogsResponse> ListAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>changelogs</c> operations, returning the status and headers of the response with its body.</summary>
public interface IChangelogsApiWithRawResponse
{
    /// <summary><see cref="IChangelogsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ListChangelogsResponse>> ListAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>changelogs</c> operations. Get it from <see cref="HyperfluidClient.Changelogs"/>.</summary>
public sealed partial class ChangelogsApi : IChangelogsApi
{
    internal ChangelogsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IChangelogsApi.WithRawResponse"/>
    public ChangelogsApiWithRawResponse WithRawResponse { get; }

    IChangelogsApiWithRawResponse IChangelogsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<ListChangelogsResponse> ListAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse.ListAsync(requestOptions, cancellationToken).ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>changelogs</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ChangelogsApiWithRawResponse : IChangelogsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ChangelogsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ListChangelogsResponse>> ListAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var request = new ApiRequest(HttpMethod.Get, "/api/v1/changelogs", "changelogs.list");
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ListChangelogsResponse,
            requestOptions,
            cancellationToken
        );
    }
}
