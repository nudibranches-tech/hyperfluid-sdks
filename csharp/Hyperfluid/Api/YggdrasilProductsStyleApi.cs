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

/// <summary>The <c>yggdrasil.products.style</c> operations, as <see cref="IYggdrasilProductsApi.Style"/> exposes them; mock it in tests.</summary>
public interface IYggdrasilProductsStyleApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilProductsStyleApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Where a product stands against the catalog Style: the version on its <c>main</c> (byte for byte),
    /// whether <c>theme.css</c> was edited by hand, the newest version, its design system and the open Apply
    /// Change.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ProductStyle> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Apply a published version of the catalog Style to a product: one Change that writes
    /// <c>web/app/static/ui/theme.css</c> (and moves a product on Yggdrasil UI 1.0 to 1.1), with its Build
    /// queued. A person only, with no model needed. 201 for a new Change, 200 for the open one of that
    /// version.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="applyStyle">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<StyleApplied> ApplyAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        ApplyStyle applyStyle,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>yggdrasil.products.style</c> operations, returning the status and headers of the response with its body.</summary>
public interface IYggdrasilProductsStyleApiWithRawResponse
{
    /// <summary><see cref="IYggdrasilProductsStyleApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ProductStyle>> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsStyleApi.ApplyAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="applyStyle">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<StyleApplied>> ApplyAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        ApplyStyle applyStyle,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>yggdrasil.products.style</c> operations. Get it from <see cref="YggdrasilProductsApi.Style"/>.</summary>
public sealed partial class YggdrasilProductsStyleApi : IYggdrasilProductsStyleApi
{
    internal YggdrasilProductsStyleApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IYggdrasilProductsStyleApi.WithRawResponse"/>
    public YggdrasilProductsStyleApiWithRawResponse WithRawResponse { get; }

    IYggdrasilProductsStyleApiWithRawResponse IYggdrasilProductsStyleApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<ProductStyle> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, harborId, productId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<StyleApplied> ApplyAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        ApplyStyle applyStyle,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ApplyAsync(organizationId, harborId, productId, applyStyle, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>yggdrasil.products.style</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class YggdrasilProductsStyleApiWithRawResponse : IYggdrasilProductsStyleApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal YggdrasilProductsStyleApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ProductStyle>> RetrieveAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/style",
            "yggdrasil_products_style.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ProductStyle,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<StyleApplied>> ApplyAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        ApplyStyle applyStyle,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(applyStyle);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/style/apply",
            "yggdrasil_products_style.apply"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(applyStyle, HyperfluidJsonContext.Default.ApplyStyle);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.StyleApplied,
            requestOptions,
            cancellationToken
        );
    }
}
