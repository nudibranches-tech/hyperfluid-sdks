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

/// <summary>The <c>cli</c> operations, as <see cref="IHyperfluidClient.Cli"/> exposes them; mock it in tests.</summary>
public interface ICliApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ICliApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/cli/version</c>.</summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CliVersionResponse> RetrieveVersionAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>cli</c> operations, returning the status and headers of the response with its body.</summary>
public interface ICliApiWithRawResponse
{
    /// <summary><see cref="ICliApi.RetrieveVersionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CliVersionResponse>> RetrieveVersionAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>cli</c> operations. Get it from <see cref="HyperfluidClient.Cli"/>.</summary>
public sealed partial class CliApi : ICliApi
{
    internal CliApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ICliApi.WithRawResponse"/>
    public CliApiWithRawResponse WithRawResponse { get; }

    ICliApiWithRawResponse ICliApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<CliVersionResponse> RetrieveVersionAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveVersionAsync(requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>cli</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class CliApiWithRawResponse : ICliApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal CliApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CliVersionResponse>> RetrieveVersionAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var request = new ApiRequest(HttpMethod.Get, "/api/v1/cli/version", "cli.retrieve_version");
        request.Security = [];
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CliVersionResponse,
            requestOptions,
            cancellationToken
        );
    }
}
