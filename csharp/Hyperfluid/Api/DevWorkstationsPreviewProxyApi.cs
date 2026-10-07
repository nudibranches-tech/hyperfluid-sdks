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

/// <summary>The <c>dev_workstations_preview_proxy</c> operations, as <see cref="IHyperfluidClient.DevWorkstationsPreviewProxy"/> exposes them; mock it in tests.</summary>
public interface IDevWorkstationsPreviewProxyApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsPreviewProxyApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/dev/workstations/{id}/preview-authorize/{port}</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="port">The <c>port</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AuthorizePreviewResponse> AuthorizePreviewAsync(
        Guid id,
        int port,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_preview_proxy</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDevWorkstationsPreviewProxyApiWithRawResponse
{
    /// <summary><see cref="IDevWorkstationsPreviewProxyApi.AuthorizePreviewAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="port">The <c>port</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AuthorizePreviewResponse>> AuthorizePreviewAsync(
        Guid id,
        int port,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_preview_proxy</c> operations. Get it from <see cref="HyperfluidClient.DevWorkstationsPreviewProxy"/>.</summary>
public sealed partial class DevWorkstationsPreviewProxyApi : IDevWorkstationsPreviewProxyApi
{
    internal DevWorkstationsPreviewProxyApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsPreviewProxyApi.WithRawResponse"/>
    public DevWorkstationsPreviewProxyApiWithRawResponse WithRawResponse { get; }

    IDevWorkstationsPreviewProxyApiWithRawResponse IDevWorkstationsPreviewProxyApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<AuthorizePreviewResponse> AuthorizePreviewAsync(
        Guid id,
        int port,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .AuthorizePreviewAsync(id, port, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>dev_workstations_preview_proxy</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DevWorkstationsPreviewProxyApiWithRawResponse : IDevWorkstationsPreviewProxyApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DevWorkstationsPreviewProxyApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AuthorizePreviewResponse>> AuthorizePreviewAsync(
        Guid id,
        int port,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var portSegment = ApiRequest.EncodePathParam(
            "port",
            port,
            HyperfluidJsonContext.Default.Int32,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/workstations/{idSegment}/preview-authorize/{portSegment}",
            "dev_workstations_preview_proxy.authorize_preview"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AuthorizePreviewResponse,
            requestOptions,
            cancellationToken
        );
    }
}
