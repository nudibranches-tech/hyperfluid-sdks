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

/// <summary>The <c>org_storage</c> operations, as <see cref="IHyperfluidClient.OrgStorage"/> exposes them; mock it in tests.</summary>
public interface IOrgStorageApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IOrgStorageApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>harbors</c> operations.</summary>
    IOrgStorageHarborsApi Harbors { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/storage</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OrgStorageView> RetrieveOrganizationStorageAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/organizations/{organization_id}/storage</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="patchOrgStorageRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OrgStorageView> UpdateOrganizationStorageAsync(
        Guid organizationId,
        PatchOrgStorageRequest patchOrgStorageRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/storage/zones</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<StorageZoneView>> ListOrganizationStorageZonesAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>org_storage</c> operations, returning the status and headers of the response with its body.</summary>
public interface IOrgStorageApiWithRawResponse
{
    /// <summary>The <c>harbors</c> operations, returning the status and headers of the response with its body.</summary>
    IOrgStorageHarborsApiWithRawResponse Harbors { get; }

    /// <summary><see cref="IOrgStorageApi.RetrieveOrganizationStorageAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OrgStorageView>> RetrieveOrganizationStorageAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOrgStorageApi.UpdateOrganizationStorageAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="patchOrgStorageRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OrgStorageView>> UpdateOrganizationStorageAsync(
        Guid organizationId,
        PatchOrgStorageRequest patchOrgStorageRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOrgStorageApi.ListOrganizationStorageZonesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<StorageZoneView>>> ListOrganizationStorageZonesAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>org_storage</c> operations. Get it from <see cref="HyperfluidClient.OrgStorage"/>.</summary>
public sealed partial class OrgStorageApi : IOrgStorageApi
{
    internal OrgStorageApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Harbors = new(transport);
    }

    /// <inheritdoc cref="IOrgStorageApi.WithRawResponse"/>
    public OrgStorageApiWithRawResponse WithRawResponse { get; }

    IOrgStorageApiWithRawResponse IOrgStorageApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IOrgStorageApi.Harbors"/>
    public OrgStorageHarborsApi Harbors { get; }

    IOrgStorageHarborsApi IOrgStorageApi.Harbors => Harbors;

    /// <inheritdoc/>
    public async Task<OrgStorageView> RetrieveOrganizationStorageAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationStorageAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<OrgStorageView> UpdateOrganizationStorageAsync(
        Guid organizationId,
        PatchOrgStorageRequest patchOrgStorageRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateOrganizationStorageAsync(organizationId, patchOrgStorageRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<StorageZoneView>> ListOrganizationStorageZonesAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationStorageZonesAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>org_storage</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class OrgStorageApiWithRawResponse : IOrgStorageApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal OrgStorageApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Harbors = new(transport);
    }

    /// <inheritdoc cref="IOrgStorageApiWithRawResponse.Harbors"/>
    public OrgStorageHarborsApiWithRawResponse Harbors { get; }

    IOrgStorageHarborsApiWithRawResponse IOrgStorageApiWithRawResponse.Harbors => Harbors;

    /// <inheritdoc/>
    public Task<ApiResponse<OrgStorageView>> RetrieveOrganizationStorageAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/storage",
            "org_storage.retrieve_organization_storage"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OrgStorageView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<OrgStorageView>> UpdateOrganizationStorageAsync(
        Guid organizationId,
        PatchOrgStorageRequest patchOrgStorageRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(patchOrgStorageRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/v1/organizations/{organizationIdSegment}/storage",
            "org_storage.update_organization_storage"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(patchOrgStorageRequest, HyperfluidJsonContext.Default.PatchOrgStorageRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OrgStorageView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<StorageZoneView>>> ListOrganizationStorageZonesAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/storage/zones",
            "org_storage.list_organization_storage_zones"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListStorageZoneView,
            requestOptions,
            cancellationToken
        );
    }
}
