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

/// <summary>The <c>yggdrasil.products.releases</c> operations, as <see cref="IYggdrasilProductsApi.Releases"/> exposes them; mock it in tests.</summary>
public interface IYggdrasilProductsReleasesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilProductsReleasesApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// The releases of a product, the newest first, each with its stage.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<ReleaseSummary>> ListAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Cut a release of <c>main</c> up to a commit of it (default: its head): every applied Change not yet
    /// released, the Build of that commit (reused when one stands for it), its notes drafted from the
    /// Spec deltas. It supersedes a release not yet in Production, and lists the commits no Change
    /// carried. The job finishes it once its Build is green and tags the commit <c>&lt;slug&gt;/r&lt;N&gt;</c>.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="createReleaseRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ReleaseView> CreateAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        CreateReleaseRequest createReleaseRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>yggdrasil.products.releases</c> operations, returning the status and headers of the response with its body.</summary>
public interface IYggdrasilProductsReleasesApiWithRawResponse
{
    /// <summary><see cref="IYggdrasilProductsReleasesApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<ReleaseSummary>>> ListAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsReleasesApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="createReleaseRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ReleaseView>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        CreateReleaseRequest createReleaseRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>yggdrasil.products.releases</c> operations. Get it from <see cref="YggdrasilProductsApi.Releases"/>.</summary>
public sealed partial class YggdrasilProductsReleasesApi : IYggdrasilProductsReleasesApi
{
    internal YggdrasilProductsReleasesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IYggdrasilProductsReleasesApi.WithRawResponse"/>
    public YggdrasilProductsReleasesApiWithRawResponse WithRawResponse { get; }

    IYggdrasilProductsReleasesApiWithRawResponse IYggdrasilProductsReleasesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<ReleaseSummary>> ListAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, harborId, productId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ReleaseView> CreateAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        CreateReleaseRequest createReleaseRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(organizationId, harborId, productId, createReleaseRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>yggdrasil.products.releases</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class YggdrasilProductsReleasesApiWithRawResponse : IYggdrasilProductsReleasesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal YggdrasilProductsReleasesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<ReleaseSummary>>> ListAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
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
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/releases",
            "yggdrasil_products_releases.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListReleaseSummary,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ReleaseView>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        CreateReleaseRequest createReleaseRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createReleaseRequest);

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
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/releases",
            "yggdrasil_products_releases.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createReleaseRequest, HyperfluidJsonContext.Default.CreateReleaseRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ReleaseView,
            requestOptions,
            cancellationToken
        );
    }
}
