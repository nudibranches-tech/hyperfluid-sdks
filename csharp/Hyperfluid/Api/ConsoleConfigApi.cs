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

/// <summary>The <c>console_config</c> operations, as <see cref="IHyperfluidClient.ConsoleConfig"/> exposes them; mock it in tests.</summary>
public interface IConsoleConfigApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IConsoleConfigApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/config</c>.</summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<GetConsoleConfigResponse> RetrieveConfigAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>console_config</c> operations, returning the status and headers of the response with its body.</summary>
public interface IConsoleConfigApiWithRawResponse
{
    /// <summary><see cref="IConsoleConfigApi.RetrieveConfigAsync"/>, with the status and headers of the response.</summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<GetConsoleConfigResponse>> RetrieveConfigAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>console_config</c> operations. Get it from <see cref="HyperfluidClient.ConsoleConfig"/>.</summary>
public sealed partial class ConsoleConfigApi : IConsoleConfigApi
{
    internal ConsoleConfigApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IConsoleConfigApi.WithRawResponse"/>
    public ConsoleConfigApiWithRawResponse WithRawResponse { get; }

    IConsoleConfigApiWithRawResponse IConsoleConfigApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<GetConsoleConfigResponse> RetrieveConfigAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveConfigAsync(requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>console_config</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ConsoleConfigApiWithRawResponse : IConsoleConfigApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ConsoleConfigApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<GetConsoleConfigResponse>> RetrieveConfigAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var request = new ApiRequest(HttpMethod.Get, "/api/v1/config", "console_config.retrieve_config");
        request.Security = [];
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.GetConsoleConfigResponse,
            requestOptions,
            cancellationToken
        );
    }
}
