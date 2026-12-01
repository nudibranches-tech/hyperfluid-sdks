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

/// <summary>The <c>network_map</c> operations, as <see cref="IHyperfluidClient.NetworkMap"/> exposes them; mock it in tests.</summary>
public interface INetworkMapApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    INetworkMapApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>edges</c> operations.</summary>
    INetworkMapEdgesApi Edges { get; }

    /// <summary>
    /// The network map of an environment: what talks to what, in both directions,
    /// forwarded and dropped, with the external network at the edge of it.
    /// </summary>
    /// <remarks>
    /// With <c>resource_kind</c> and <c>resource_name</c>, only the edges of that resource.
    /// <c>collector</c> says whether the map can be trusted to be complete: an empty map
    /// with an <c>unavailable</c> or <c>disabled</c> collector is an unobserved network, not
    /// a quiet one.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<NetworkMapResponse> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        NetworkMapRetrieveOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>network_map</c> operations, returning the status and headers of the response with its body.</summary>
public interface INetworkMapApiWithRawResponse
{
    /// <summary>The <c>edges</c> operations, returning the status and headers of the response with its body.</summary>
    INetworkMapEdgesApiWithRawResponse Edges { get; }

    /// <summary><see cref="INetworkMapApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<NetworkMapResponse>> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        NetworkMapRetrieveOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>network_map</c> operations. Get it from <see cref="HyperfluidClient.NetworkMap"/>.</summary>
public sealed partial class NetworkMapApi : INetworkMapApi
{
    internal NetworkMapApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Edges = new(transport);
    }

    /// <inheritdoc cref="INetworkMapApi.WithRawResponse"/>
    public NetworkMapApiWithRawResponse WithRawResponse { get; }

    INetworkMapApiWithRawResponse INetworkMapApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="INetworkMapApi.Edges"/>
    public NetworkMapEdgesApi Edges { get; }

    INetworkMapEdgesApi INetworkMapApi.Edges => Edges;

    /// <inheritdoc/>
    public async Task<NetworkMapResponse> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        NetworkMapRetrieveOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, harborId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>network_map</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class NetworkMapApiWithRawResponse : INetworkMapApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal NetworkMapApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Edges = new(transport);
    }

    /// <inheritdoc cref="INetworkMapApiWithRawResponse.Edges"/>
    public NetworkMapEdgesApiWithRawResponse Edges { get; }

    INetworkMapEdgesApiWithRawResponse INetworkMapApiWithRawResponse.Edges => Edges;

    /// <inheritdoc/>
    public Task<ApiResponse<NetworkMapResponse>> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        NetworkMapRetrieveOptions? options = null,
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
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/network-map",
            "network_map.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("since_secs", options?.SinceSecs);
        request.AddQuery("direction", options?.Direction);
        request.AddQuery("verdict", options?.Verdict);
        request.AddQuery("external_only", options?.ExternalOnly);
        request.AddQuery("resource_kind", options?.ResourceKind);
        request.AddQuery("resource_name", options?.ResourceName);
        request.AddQuery("include_declared", options?.IncludeDeclared);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.NetworkMapResponse,
            requestOptions,
            cancellationToken
        );
    }
}
