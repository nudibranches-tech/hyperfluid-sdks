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

/// <summary>The <c>argo_cd</c> operations, as <see cref="IHyperfluidClient.ArgoCd"/> exposes them; mock it in tests.</summary>
public interface IArgoCdApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IArgoCdApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>applications</c> operations.</summary>
    IArgoCdApplicationsApi Applications { get; }

    /// <summary>The <c>connection</c> operations.</summary>
    IArgoCdConnectionApi Connection { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/argocd</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ContainerAppArgocdResponse> RetrieveAsync(
        Guid organizationId,
        Guid appId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>argo_cd</c> operations, returning the status and headers of the response with its body.</summary>
public interface IArgoCdApiWithRawResponse
{
    /// <summary>The <c>applications</c> operations, returning the status and headers of the response with its body.</summary>
    IArgoCdApplicationsApiWithRawResponse Applications { get; }

    /// <summary>The <c>connection</c> operations, returning the status and headers of the response with its body.</summary>
    IArgoCdConnectionApiWithRawResponse Connection { get; }

    /// <summary><see cref="IArgoCdApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="appId">The <c>app_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ContainerAppArgocdResponse>> RetrieveAsync(
        Guid organizationId,
        Guid appId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>argo_cd</c> operations. Get it from <see cref="HyperfluidClient.ArgoCd"/>.</summary>
public sealed partial class ArgoCdApi : IArgoCdApi
{
    internal ArgoCdApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Applications = new(transport);
        Connection = new(transport);
    }

    /// <inheritdoc cref="IArgoCdApi.WithRawResponse"/>
    public ArgoCdApiWithRawResponse WithRawResponse { get; }

    IArgoCdApiWithRawResponse IArgoCdApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IArgoCdApi.Applications"/>
    public ArgoCdApplicationsApi Applications { get; }

    IArgoCdApplicationsApi IArgoCdApi.Applications => Applications;

    /// <inheritdoc cref="IArgoCdApi.Connection"/>
    public ArgoCdConnectionApi Connection { get; }

    IArgoCdConnectionApi IArgoCdApi.Connection => Connection;

    /// <inheritdoc/>
    public async Task<ContainerAppArgocdResponse> RetrieveAsync(
        Guid organizationId,
        Guid appId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, appId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>argo_cd</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ArgoCdApiWithRawResponse : IArgoCdApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ArgoCdApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Applications = new(transport);
        Connection = new(transport);
    }

    /// <inheritdoc cref="IArgoCdApiWithRawResponse.Applications"/>
    public ArgoCdApplicationsApiWithRawResponse Applications { get; }

    IArgoCdApplicationsApiWithRawResponse IArgoCdApiWithRawResponse.Applications => Applications;

    /// <inheritdoc cref="IArgoCdApiWithRawResponse.Connection"/>
    public ArgoCdConnectionApiWithRawResponse Connection { get; }

    IArgoCdConnectionApiWithRawResponse IArgoCdApiWithRawResponse.Connection => Connection;

    /// <inheritdoc/>
    public Task<ApiResponse<ContainerAppArgocdResponse>> RetrieveAsync(
        Guid organizationId,
        Guid appId,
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
        var appIdSegment = ApiRequest.EncodePathParam(
            "app_id",
            appId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/container-apps/{appIdSegment}/argocd",
            "argo_cd.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ContainerAppArgocdResponse,
            requestOptions,
            cancellationToken
        );
    }
}
