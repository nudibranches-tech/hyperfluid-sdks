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

/// <summary>The <c>trino_connectors</c> operations, as <see cref="IHyperfluidClient.TrinoConnectors"/> exposes them; mock it in tests.</summary>
public interface ITrinoConnectorsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ITrinoConnectorsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/trino/connectors</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<TrinoConnectorDescriptorResponse>> ListOrganizationTrinoConnectorsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>trino_connectors</c> operations, returning the status and headers of the response with its body.</summary>
public interface ITrinoConnectorsApiWithRawResponse
{
    /// <summary><see cref="ITrinoConnectorsApi.ListOrganizationTrinoConnectorsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<TrinoConnectorDescriptorResponse>>> ListOrganizationTrinoConnectorsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>trino_connectors</c> operations. Get it from <see cref="HyperfluidClient.TrinoConnectors"/>.</summary>
public sealed partial class TrinoConnectorsApi : ITrinoConnectorsApi
{
    internal TrinoConnectorsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ITrinoConnectorsApi.WithRawResponse"/>
    public TrinoConnectorsApiWithRawResponse WithRawResponse { get; }

    ITrinoConnectorsApiWithRawResponse ITrinoConnectorsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<TrinoConnectorDescriptorResponse>> ListOrganizationTrinoConnectorsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationTrinoConnectorsAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>trino_connectors</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class TrinoConnectorsApiWithRawResponse : ITrinoConnectorsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal TrinoConnectorsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<TrinoConnectorDescriptorResponse>>> ListOrganizationTrinoConnectorsAsync(
        Guid organizationId,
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
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/trino/connectors",
            "trino_connectors.list_organization_trino_connectors"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListTrinoConnectorDescriptorResponse,
            requestOptions,
            cancellationToken
        );
    }
}
