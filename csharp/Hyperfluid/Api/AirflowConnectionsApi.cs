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

/// <summary>The <c>airflow_connections</c> operations, as <see cref="IHyperfluidClient.AirflowConnections"/> exposes them; mock it in tests.</summary>
public interface IAirflowConnectionsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAirflowConnectionsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>connections</c> operations.</summary>
    IAirflowConnectionsConnectionsApi Connections { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/foreign-connections</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ForeignAirflowConnectionsResponse> ListOrganizationAirflowForeignConnectionsAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>airflow_connections</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAirflowConnectionsApiWithRawResponse
{
    /// <summary>The <c>connections</c> operations, returning the status and headers of the response with its body.</summary>
    IAirflowConnectionsConnectionsApiWithRawResponse Connections { get; }

    /// <summary><see cref="IAirflowConnectionsApi.ListOrganizationAirflowForeignConnectionsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ForeignAirflowConnectionsResponse>> ListOrganizationAirflowForeignConnectionsAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>airflow_connections</c> operations. Get it from <see cref="HyperfluidClient.AirflowConnections"/>.</summary>
public sealed partial class AirflowConnectionsApi : IAirflowConnectionsApi
{
    internal AirflowConnectionsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Connections = new(transport);
    }

    /// <inheritdoc cref="IAirflowConnectionsApi.WithRawResponse"/>
    public AirflowConnectionsApiWithRawResponse WithRawResponse { get; }

    IAirflowConnectionsApiWithRawResponse IAirflowConnectionsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IAirflowConnectionsApi.Connections"/>
    public AirflowConnectionsConnectionsApi Connections { get; }

    IAirflowConnectionsConnectionsApi IAirflowConnectionsApi.Connections => Connections;

    /// <inheritdoc/>
    public async Task<ForeignAirflowConnectionsResponse> ListOrganizationAirflowForeignConnectionsAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationAirflowForeignConnectionsAsync(
                organizationId,
                instanceId,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>airflow_connections</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AirflowConnectionsApiWithRawResponse : IAirflowConnectionsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AirflowConnectionsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Connections = new(transport);
    }

    /// <inheritdoc cref="IAirflowConnectionsApiWithRawResponse.Connections"/>
    public AirflowConnectionsConnectionsApiWithRawResponse Connections { get; }

    IAirflowConnectionsConnectionsApiWithRawResponse IAirflowConnectionsApiWithRawResponse.Connections => Connections;

    /// <inheritdoc/>
    public Task<ApiResponse<ForeignAirflowConnectionsResponse>> ListOrganizationAirflowForeignConnectionsAsync(
        Guid organizationId,
        Guid instanceId,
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
        var instanceIdSegment = ApiRequest.EncodePathParam(
            "instance_id",
            instanceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/airflows/{instanceIdSegment}/foreign-connections",
            "airflow_connections.list_organization_airflow_foreign_connections"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ForeignAirflowConnectionsResponse,
            requestOptions,
            cancellationToken
        );
    }
}
