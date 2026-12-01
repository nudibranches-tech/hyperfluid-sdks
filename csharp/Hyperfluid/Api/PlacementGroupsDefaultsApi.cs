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

/// <summary>The <c>placement_groups.defaults</c> operations, as <see cref="IPlacementGroupsApi.Defaults"/> exposes them; mock it in tests.</summary>
public interface IPlacementGroupsDefaultsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IPlacementGroupsDefaultsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// The defaults the organization has set itself, per product, at
    /// organization level and per harbor.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PlacementDefaults> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Set, or clear, the organization's default placement for one product at
    /// organization level or in one harbor.
    /// </summary>
    /// <remarks>
    /// The group must already be usable by the organization: a default never
    /// gives access. The default applies to the next workload created without a
    /// choice; nothing running moves or restarts.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="setPlacementDefaultRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task UpdateAsync(
        Guid organizationId,
        SetPlacementDefaultRequest setPlacementDefaultRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>placement_groups.defaults</c> operations, returning the status and headers of the response with its body.</summary>
public interface IPlacementGroupsDefaultsApiWithRawResponse
{
    /// <summary><see cref="IPlacementGroupsDefaultsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PlacementDefaults>> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IPlacementGroupsDefaultsApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="setPlacementDefaultRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> UpdateAsync(
        Guid organizationId,
        SetPlacementDefaultRequest setPlacementDefaultRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>placement_groups.defaults</c> operations. Get it from <see cref="PlacementGroupsApi.Defaults"/>.</summary>
public sealed partial class PlacementGroupsDefaultsApi : IPlacementGroupsDefaultsApi
{
    internal PlacementGroupsDefaultsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IPlacementGroupsDefaultsApi.WithRawResponse"/>
    public PlacementGroupsDefaultsApiWithRawResponse WithRawResponse { get; }

    IPlacementGroupsDefaultsApiWithRawResponse IPlacementGroupsDefaultsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<PlacementDefaults> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task UpdateAsync(
        Guid organizationId,
        SetPlacementDefaultRequest setPlacementDefaultRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.UpdateAsync(organizationId, setPlacementDefaultRequest, requestOptions, cancellationToken);
}

/// <summary>The <c>placement_groups.defaults</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class PlacementGroupsDefaultsApiWithRawResponse : IPlacementGroupsDefaultsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal PlacementGroupsDefaultsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PlacementDefaults>> ListAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/placement-groups/defaults",
            "placement_groups_defaults.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PlacementDefaults,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> UpdateAsync(
        Guid organizationId,
        SetPlacementDefaultRequest setPlacementDefaultRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(setPlacementDefaultRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/placement-groups/defaults",
            "placement_groups_defaults.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(setPlacementDefaultRequest, HyperfluidJsonContext.Default.SetPlacementDefaultRequest);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
