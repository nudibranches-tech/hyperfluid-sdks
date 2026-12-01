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

/// <summary>The <c>network_map.edges</c> operations, as <see cref="INetworkMapApi.Edges"/> exposes them; mock it in tests.</summary>
public interface INetworkMapEdgesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    INetworkMapEdgesApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Cut an edge: revoke the access it represents.
    /// </summary>
    /// <remarks>
    /// Writes the cut on the Hyperfluid object that declares the access (a
    /// <c>ContainerApp</c>'s public ingress or internet egress, a <c>ServiceLink</c>); the
    /// operator reconciles it. Needs the write permission on that resource.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="edgeId">The <c>edge_id</c> path parameter.</param>
    /// <param name="edgeActionBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EdgeActionResponse> CutAsync(
        Guid organizationId,
        Guid harborId,
        Guid edgeId,
        EdgeActionBody edgeActionBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Restore a cut edge: bring the access back.
    /// </summary>
    /// <remarks>
    /// A cut a platform administrator made cannot be restored by the organization.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="edgeId">The <c>edge_id</c> path parameter.</param>
    /// <param name="edgeActionBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EdgeActionResponse> RestoreAsync(
        Guid organizationId,
        Guid harborId,
        Guid edgeId,
        EdgeActionBody edgeActionBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The traffic of one edge over a window: forwarded and dropped flows a second,
    /// their totals, and why flows were dropped.
    /// </summary>
    /// <remarks>
    /// <c>scope</c> says what the series count: <c>pair</c> when both ends are workloads,
    /// <c>source_to_world</c> for an app's flows to the internet, and <c>unsupported</c> (an
    /// empty series) when an end cannot be named to the caller. <c>available: false</c>
    /// means the metrics store did not answer, which is not the same as no traffic.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="edgeId">The <c>edge_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EdgeTrafficResponse> RetrieveTrafficAsync(
        Guid organizationId,
        Guid harborId,
        Guid edgeId,
        NetworkMapEdgesRetrieveTrafficOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>network_map.edges</c> operations, returning the status and headers of the response with its body.</summary>
public interface INetworkMapEdgesApiWithRawResponse
{
    /// <summary><see cref="INetworkMapEdgesApi.CutAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="edgeId">The <c>edge_id</c> path parameter.</param>
    /// <param name="edgeActionBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EdgeActionResponse>> CutAsync(
        Guid organizationId,
        Guid harborId,
        Guid edgeId,
        EdgeActionBody edgeActionBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="INetworkMapEdgesApi.RestoreAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="edgeId">The <c>edge_id</c> path parameter.</param>
    /// <param name="edgeActionBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EdgeActionResponse>> RestoreAsync(
        Guid organizationId,
        Guid harborId,
        Guid edgeId,
        EdgeActionBody edgeActionBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="INetworkMapEdgesApi.RetrieveTrafficAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="edgeId">The <c>edge_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EdgeTrafficResponse>> RetrieveTrafficAsync(
        Guid organizationId,
        Guid harborId,
        Guid edgeId,
        NetworkMapEdgesRetrieveTrafficOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>network_map.edges</c> operations. Get it from <see cref="NetworkMapApi.Edges"/>.</summary>
public sealed partial class NetworkMapEdgesApi : INetworkMapEdgesApi
{
    internal NetworkMapEdgesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="INetworkMapEdgesApi.WithRawResponse"/>
    public NetworkMapEdgesApiWithRawResponse WithRawResponse { get; }

    INetworkMapEdgesApiWithRawResponse INetworkMapEdgesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<EdgeActionResponse> CutAsync(
        Guid organizationId,
        Guid harborId,
        Guid edgeId,
        EdgeActionBody edgeActionBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CutAsync(organizationId, harborId, edgeId, edgeActionBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<EdgeActionResponse> RestoreAsync(
        Guid organizationId,
        Guid harborId,
        Guid edgeId,
        EdgeActionBody edgeActionBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RestoreAsync(organizationId, harborId, edgeId, edgeActionBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<EdgeTrafficResponse> RetrieveTrafficAsync(
        Guid organizationId,
        Guid harborId,
        Guid edgeId,
        NetworkMapEdgesRetrieveTrafficOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveTrafficAsync(organizationId, harborId, edgeId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>network_map.edges</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class NetworkMapEdgesApiWithRawResponse : INetworkMapEdgesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal NetworkMapEdgesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EdgeActionResponse>> CutAsync(
        Guid organizationId,
        Guid harborId,
        Guid edgeId,
        EdgeActionBody edgeActionBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(edgeActionBody);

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
        var edgeIdSegment = ApiRequest.EncodePathParam(
            "edge_id",
            edgeId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/network-map/edges/{edgeIdSegment}/cut",
            "network_map_edges.cut"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(edgeActionBody, HyperfluidJsonContext.Default.EdgeActionBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.EdgeActionResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EdgeActionResponse>> RestoreAsync(
        Guid organizationId,
        Guid harborId,
        Guid edgeId,
        EdgeActionBody edgeActionBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(edgeActionBody);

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
        var edgeIdSegment = ApiRequest.EncodePathParam(
            "edge_id",
            edgeId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/network-map/edges/{edgeIdSegment}/restore",
            "network_map_edges.restore"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(edgeActionBody, HyperfluidJsonContext.Default.EdgeActionBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.EdgeActionResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EdgeTrafficResponse>> RetrieveTrafficAsync(
        Guid organizationId,
        Guid harborId,
        Guid edgeId,
        NetworkMapEdgesRetrieveTrafficOptions? options = null,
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
        var edgeIdSegment = ApiRequest.EncodePathParam(
            "edge_id",
            edgeId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/network-map/edges/{edgeIdSegment}/traffic",
            "network_map_edges.retrieve_traffic"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("since_secs", options?.SinceSecs);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.EdgeTrafficResponse,
            requestOptions,
            cancellationToken
        );
    }
}
