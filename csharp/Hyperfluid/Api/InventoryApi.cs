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

/// <summary>The <c>inventory</c> operations, as <see cref="IHyperfluidClient.Inventory"/> exposes them; mock it in tests.</summary>
public interface IInventoryApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IInventoryApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// What the caller has deployed in the organization: counts per kind and
    /// environment, what needs attention and what was created lately. Read from the
    /// database only, and limited to what the caller's own list pages would show.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OrgHomeResponse> RetrieveOrganizationOverviewAsync(
        Guid organizationId,
        InventoryRetrieveOrganizationOverviewOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The resources the caller may see, with the filters of the home page.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OrgResourcesResponse> ListOrganizationResourcesAsync(
        Guid organizationId,
        InventoryListOrganizationResourcesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>inventory</c> operations, returning the status and headers of the response with its body.</summary>
public interface IInventoryApiWithRawResponse
{
    /// <summary><see cref="IInventoryApi.RetrieveOrganizationOverviewAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OrgHomeResponse>> RetrieveOrganizationOverviewAsync(
        Guid organizationId,
        InventoryRetrieveOrganizationOverviewOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IInventoryApi.ListOrganizationResourcesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OrgResourcesResponse>> ListOrganizationResourcesAsync(
        Guid organizationId,
        InventoryListOrganizationResourcesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>inventory</c> operations. Get it from <see cref="HyperfluidClient.Inventory"/>.</summary>
public sealed partial class InventoryApi : IInventoryApi
{
    internal InventoryApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IInventoryApi.WithRawResponse"/>
    public InventoryApiWithRawResponse WithRawResponse { get; }

    IInventoryApiWithRawResponse IInventoryApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<OrgHomeResponse> RetrieveOrganizationOverviewAsync(
        Guid organizationId,
        InventoryRetrieveOrganizationOverviewOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationOverviewAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<OrgResourcesResponse> ListOrganizationResourcesAsync(
        Guid organizationId,
        InventoryListOrganizationResourcesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationResourcesAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>inventory</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class InventoryApiWithRawResponse : IInventoryApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal InventoryApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<OrgHomeResponse>> RetrieveOrganizationOverviewAsync(
        Guid organizationId,
        InventoryRetrieveOrganizationOverviewOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/overview",
            "inventory.retrieve_organization_overview"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("environment_id", options?.EnvironmentId);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OrgHomeResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<OrgResourcesResponse>> ListOrganizationResourcesAsync(
        Guid organizationId,
        InventoryListOrganizationResourcesOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/resources",
            "inventory.list_organization_resources"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("mine", options?.Mine);
        request.AddQuery("q", options?.Q);
        request.AddQuery("page", options?.Page);
        request.AddQuery("per_page", options?.PerPage);
        request.AddQuery("sort", options?.Sort);
        request.AddQuery("dir", options?.Dir);
        request.AddQuery("kind", options?.Kind);
        request.AddQuery("environment_id", options?.EnvironmentId);
        request.AddQuery("status", options?.Status);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OrgResourcesResponse,
            requestOptions,
            cancellationToken
        );
    }
}
