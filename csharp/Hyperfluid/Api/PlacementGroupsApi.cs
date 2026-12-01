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

/// <summary>The <c>placement_groups</c> operations, as <see cref="IHyperfluidClient.PlacementGroups"/> exposes them; mock it in tests.</summary>
public interface IPlacementGroupsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IPlacementGroupsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>defaults</c> operations.</summary>
    IPlacementGroupsDefaultsApi Defaults { get; }

    /// <summary>
    /// The placements the organization may choose.
    /// </summary>
    /// <remarks>
    /// The shared pool is always first. Each option carries its machine and zone
    /// counts, never a machine name. A create or an edit naming any other group
    /// is refused with 422 <c>PLACEMENT_GROUP_NOT_USABLE</c>.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PlacementGroupListing> ListAsync(
        Guid organizationId,
        PlacementGroupsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>placement_groups</c> operations, returning the status and headers of the response with its body.</summary>
public interface IPlacementGroupsApiWithRawResponse
{
    /// <summary>The <c>defaults</c> operations, returning the status and headers of the response with its body.</summary>
    IPlacementGroupsDefaultsApiWithRawResponse Defaults { get; }

    /// <summary><see cref="IPlacementGroupsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PlacementGroupListing>> ListAsync(
        Guid organizationId,
        PlacementGroupsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>placement_groups</c> operations. Get it from <see cref="HyperfluidClient.PlacementGroups"/>.</summary>
public sealed partial class PlacementGroupsApi : IPlacementGroupsApi
{
    internal PlacementGroupsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Defaults = new(transport);
    }

    /// <inheritdoc cref="IPlacementGroupsApi.WithRawResponse"/>
    public PlacementGroupsApiWithRawResponse WithRawResponse { get; }

    IPlacementGroupsApiWithRawResponse IPlacementGroupsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IPlacementGroupsApi.Defaults"/>
    public PlacementGroupsDefaultsApi Defaults { get; }

    IPlacementGroupsDefaultsApi IPlacementGroupsApi.Defaults => Defaults;

    /// <inheritdoc/>
    public async Task<PlacementGroupListing> ListAsync(
        Guid organizationId,
        PlacementGroupsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>placement_groups</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class PlacementGroupsApiWithRawResponse : IPlacementGroupsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal PlacementGroupsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Defaults = new(transport);
    }

    /// <inheritdoc cref="IPlacementGroupsApiWithRawResponse.Defaults"/>
    public PlacementGroupsDefaultsApiWithRawResponse Defaults { get; }

    IPlacementGroupsDefaultsApiWithRawResponse IPlacementGroupsApiWithRawResponse.Defaults => Defaults;

    /// <inheritdoc/>
    public Task<ApiResponse<PlacementGroupListing>> ListAsync(
        Guid organizationId,
        PlacementGroupsListOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/placement-groups",
            "placement_groups.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("harbor", options?.Harbor);
        request.AddQuery("product", options?.Product);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PlacementGroupListing,
            requestOptions,
            cancellationToken
        );
    }
}
