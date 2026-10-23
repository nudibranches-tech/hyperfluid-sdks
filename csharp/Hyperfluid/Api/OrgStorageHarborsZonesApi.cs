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

/// <summary>The <c>org_storage.harbors.zones</c> operations, as <see cref="IOrgStorageHarborsApi.Zones"/> exposes them; mock it in tests.</summary>
public interface IOrgStorageHarborsZonesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IOrgStorageHarborsZonesApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborSlug">The <c>harbor_slug</c> path parameter.</param>
    /// <param name="zoneId">The <c>zone_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<HarborStorageBindingView> EnableStorageAsync(
        Guid organizationId,
        string harborSlug,
        string zoneId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborSlug">The <c>harbor_slug</c> path parameter.</param>
    /// <param name="zoneId">The <c>zone_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DisableStorageAsync(
        Guid organizationId,
        string harborSlug,
        string zoneId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>org_storage.harbors.zones</c> operations, returning the status and headers of the response with its body.</summary>
public interface IOrgStorageHarborsZonesApiWithRawResponse
{
    /// <summary><see cref="IOrgStorageHarborsZonesApi.EnableStorageAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborSlug">The <c>harbor_slug</c> path parameter.</param>
    /// <param name="zoneId">The <c>zone_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<HarborStorageBindingView>> EnableStorageAsync(
        Guid organizationId,
        string harborSlug,
        string zoneId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOrgStorageHarborsZonesApi.DisableStorageAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborSlug">The <c>harbor_slug</c> path parameter.</param>
    /// <param name="zoneId">The <c>zone_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DisableStorageAsync(
        Guid organizationId,
        string harborSlug,
        string zoneId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>org_storage.harbors.zones</c> operations. Get it from <see cref="OrgStorageHarborsApi.Zones"/>.</summary>
public sealed partial class OrgStorageHarborsZonesApi : IOrgStorageHarborsZonesApi
{
    internal OrgStorageHarborsZonesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IOrgStorageHarborsZonesApi.WithRawResponse"/>
    public OrgStorageHarborsZonesApiWithRawResponse WithRawResponse { get; }

    IOrgStorageHarborsZonesApiWithRawResponse IOrgStorageHarborsZonesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<HarborStorageBindingView> EnableStorageAsync(
        Guid organizationId,
        string harborSlug,
        string zoneId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .EnableStorageAsync(organizationId, harborSlug, zoneId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DisableStorageAsync(
        Guid organizationId,
        string harborSlug,
        string zoneId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DisableStorageAsync(organizationId, harborSlug, zoneId, requestOptions, cancellationToken);
}

/// <summary>The <c>org_storage.harbors.zones</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class OrgStorageHarborsZonesApiWithRawResponse : IOrgStorageHarborsZonesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal OrgStorageHarborsZonesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<HarborStorageBindingView>> EnableStorageAsync(
        Guid organizationId,
        string harborSlug,
        string zoneId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(harborSlug);
        ArgumentException.ThrowIfNullOrEmpty(zoneId);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/storage/harbors/{Uri.EscapeDataString(harborSlug)}/zones/{Uri.EscapeDataString(zoneId)}",
            "org_storage_harbors_zones.enable_storage"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.HarborStorageBindingView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DisableStorageAsync(
        Guid organizationId,
        string harborSlug,
        string zoneId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(harborSlug);
        ArgumentException.ThrowIfNullOrEmpty(zoneId);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/storage/harbors/{Uri.EscapeDataString(harborSlug)}/zones/{Uri.EscapeDataString(zoneId)}",
            "org_storage_harbors_zones.disable_storage"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
