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

/// <summary>The <c>org_storage.harbors</c> operations, as <see cref="IOrgStorageApi.Harbors"/> exposes them; mock it in tests.</summary>
public interface IOrgStorageHarborsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IOrgStorageHarborsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>zones</c> operations.</summary>
    IOrgStorageHarborsZonesApi Zones { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/storage/harbors</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<HarborStorageBindingView>> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborSlug">The <c>harbor_slug</c> path parameter.</param>
    /// <param name="patchHarborStorageBindingRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<HarborStorageBindingView> UpdateAsync(
        Guid organizationId,
        string harborSlug,
        PatchHarborStorageBindingRequest patchHarborStorageBindingRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>org_storage.harbors</c> operations, returning the status and headers of the response with its body.</summary>
public interface IOrgStorageHarborsApiWithRawResponse
{
    /// <summary>The <c>zones</c> operations, returning the status and headers of the response with its body.</summary>
    IOrgStorageHarborsZonesApiWithRawResponse Zones { get; }

    /// <summary><see cref="IOrgStorageHarborsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<HarborStorageBindingView>>> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOrgStorageHarborsApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborSlug">The <c>harbor_slug</c> path parameter.</param>
    /// <param name="patchHarborStorageBindingRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<HarborStorageBindingView>> UpdateAsync(
        Guid organizationId,
        string harborSlug,
        PatchHarborStorageBindingRequest patchHarborStorageBindingRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>org_storage.harbors</c> operations. Get it from <see cref="OrgStorageApi.Harbors"/>.</summary>
public sealed partial class OrgStorageHarborsApi : IOrgStorageHarborsApi
{
    internal OrgStorageHarborsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Zones = new(transport);
    }

    /// <inheritdoc cref="IOrgStorageHarborsApi.WithRawResponse"/>
    public OrgStorageHarborsApiWithRawResponse WithRawResponse { get; }

    IOrgStorageHarborsApiWithRawResponse IOrgStorageHarborsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IOrgStorageHarborsApi.Zones"/>
    public OrgStorageHarborsZonesApi Zones { get; }

    IOrgStorageHarborsZonesApi IOrgStorageHarborsApi.Zones => Zones;

    /// <inheritdoc/>
    public async Task<List<HarborStorageBindingView>> ListAsync(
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
    public async Task<HarborStorageBindingView> UpdateAsync(
        Guid organizationId,
        string harborSlug,
        PatchHarborStorageBindingRequest patchHarborStorageBindingRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(
                organizationId,
                harborSlug,
                patchHarborStorageBindingRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>org_storage.harbors</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class OrgStorageHarborsApiWithRawResponse : IOrgStorageHarborsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal OrgStorageHarborsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Zones = new(transport);
    }

    /// <inheritdoc cref="IOrgStorageHarborsApiWithRawResponse.Zones"/>
    public OrgStorageHarborsZonesApiWithRawResponse Zones { get; }

    IOrgStorageHarborsZonesApiWithRawResponse IOrgStorageHarborsApiWithRawResponse.Zones => Zones;

    /// <inheritdoc/>
    public Task<ApiResponse<List<HarborStorageBindingView>>> ListAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/storage/harbors",
            "org_storage_harbors.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListHarborStorageBindingView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<HarborStorageBindingView>> UpdateAsync(
        Guid organizationId,
        string harborSlug,
        PatchHarborStorageBindingRequest patchHarborStorageBindingRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(harborSlug);
        ArgumentNullException.ThrowIfNull(patchHarborStorageBindingRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/v1/organizations/{organizationIdSegment}/storage/harbors/{Uri.EscapeDataString(harborSlug)}",
            "org_storage_harbors.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            patchHarborStorageBindingRequest,
            HyperfluidJsonContext.Default.PatchHarborStorageBindingRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.HarborStorageBindingView,
            requestOptions,
            cancellationToken
        );
    }
}
