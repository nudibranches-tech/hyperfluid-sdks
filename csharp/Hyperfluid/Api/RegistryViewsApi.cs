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

/// <summary>The <c>registry_views</c> operations, as <see cref="IHyperfluidClient.RegistryViews"/> exposes them; mock it in tests.</summary>
public interface IRegistryViewsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IRegistryViewsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>projects</c> operations.</summary>
    IRegistryViewsProjectsApi Projects { get; }

    /// <summary>The <c>proxies</c> operations.</summary>
    IRegistryViewsProxiesApi Proxies { get; }

    /// <summary>
    /// List the repositories of the harbor's registry, every project included.
    /// Requires <c>registry:read</c> on the harbor.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CatalogResponse> RetrieveOrganizationHarborRegistryCatalogAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get the GC schedule and last-run status for the harbor's registry. Requires <c>registry:read</c> on the harbor.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<GcStatusResponse> RetrieveOrganizationHarborRegistryAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Trigger a manual GC run on the harbor's registry.
    /// Requires <c>registry:manage</c> on the harbor.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task RegistryOrganizationHarborAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The usage / quota read view for the harbor's registry.
    /// </summary>
    /// <remarks>
    /// Covers every project. Requires <c>registry:read</c> on the harbor.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<RegistryUsageResponse> RetrieveOrganizationHarborRegistryUsageAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>registry_views</c> operations, returning the status and headers of the response with its body.</summary>
public interface IRegistryViewsApiWithRawResponse
{
    /// <summary>The <c>projects</c> operations, returning the status and headers of the response with its body.</summary>
    IRegistryViewsProjectsApiWithRawResponse Projects { get; }

    /// <summary>The <c>proxies</c> operations, returning the status and headers of the response with its body.</summary>
    IRegistryViewsProxiesApiWithRawResponse Proxies { get; }

    /// <summary><see cref="IRegistryViewsApi.RetrieveOrganizationHarborRegistryCatalogAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CatalogResponse>> RetrieveOrganizationHarborRegistryCatalogAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IRegistryViewsApi.RetrieveOrganizationHarborRegistryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<GcStatusResponse>> RetrieveOrganizationHarborRegistryAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IRegistryViewsApi.RegistryOrganizationHarborAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> RegistryOrganizationHarborAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IRegistryViewsApi.RetrieveOrganizationHarborRegistryUsageAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<RegistryUsageResponse>> RetrieveOrganizationHarborRegistryUsageAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>registry_views</c> operations. Get it from <see cref="HyperfluidClient.RegistryViews"/>.</summary>
public sealed partial class RegistryViewsApi : IRegistryViewsApi
{
    internal RegistryViewsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Projects = new(transport);
        Proxies = new(transport);
    }

    /// <inheritdoc cref="IRegistryViewsApi.WithRawResponse"/>
    public RegistryViewsApiWithRawResponse WithRawResponse { get; }

    IRegistryViewsApiWithRawResponse IRegistryViewsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IRegistryViewsApi.Projects"/>
    public RegistryViewsProjectsApi Projects { get; }

    IRegistryViewsProjectsApi IRegistryViewsApi.Projects => Projects;

    /// <inheritdoc cref="IRegistryViewsApi.Proxies"/>
    public RegistryViewsProxiesApi Proxies { get; }

    IRegistryViewsProxiesApi IRegistryViewsApi.Proxies => Proxies;

    /// <inheritdoc/>
    public async Task<CatalogResponse> RetrieveOrganizationHarborRegistryCatalogAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationHarborRegistryCatalogAsync(organizationId, harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<GcStatusResponse> RetrieveOrganizationHarborRegistryAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationHarborRegistryAsync(organizationId, harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task RegistryOrganizationHarborAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.RegistryOrganizationHarborAsync(organizationId, harborId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<RegistryUsageResponse> RetrieveOrganizationHarborRegistryUsageAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationHarborRegistryUsageAsync(organizationId, harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>registry_views</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class RegistryViewsApiWithRawResponse : IRegistryViewsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal RegistryViewsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Projects = new(transport);
        Proxies = new(transport);
    }

    /// <inheritdoc cref="IRegistryViewsApiWithRawResponse.Projects"/>
    public RegistryViewsProjectsApiWithRawResponse Projects { get; }

    IRegistryViewsProjectsApiWithRawResponse IRegistryViewsApiWithRawResponse.Projects => Projects;

    /// <inheritdoc cref="IRegistryViewsApiWithRawResponse.Proxies"/>
    public RegistryViewsProxiesApiWithRawResponse Proxies { get; }

    IRegistryViewsProxiesApiWithRawResponse IRegistryViewsApiWithRawResponse.Proxies => Proxies;

    /// <inheritdoc/>
    public Task<ApiResponse<CatalogResponse>> RetrieveOrganizationHarborRegistryCatalogAsync(
        Guid organizationId,
        Guid harborId,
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/registry/catalog",
            "registry_views.retrieve_organization_harbor_registry_catalog"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CatalogResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<GcStatusResponse>> RetrieveOrganizationHarborRegistryAsync(
        Guid organizationId,
        Guid harborId,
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/registry/gc",
            "registry_views.retrieve_organization_harbor_registry"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.GcStatusResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> RegistryOrganizationHarborAsync(
        Guid organizationId,
        Guid harborId,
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
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/registry/gc",
            "registry_views.registry_organization_harbor"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<RegistryUsageResponse>> RetrieveOrganizationHarborRegistryUsageAsync(
        Guid organizationId,
        Guid harborId,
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/registry/usage",
            "registry_views.retrieve_organization_harbor_registry_usage"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.RegistryUsageResponse,
            requestOptions,
            cancellationToken
        );
    }
}
