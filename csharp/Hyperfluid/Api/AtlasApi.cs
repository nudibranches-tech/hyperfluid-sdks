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

/// <summary>The <c>atlas</c> operations, as <see cref="IHyperfluidClient.Atlas"/> exposes them; mock it in tests.</summary>
public interface IAtlasApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAtlasApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>entries</c> operations.</summary>
    IAtlasEntriesApi Entries { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/docs/articles/{doc_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="docId">The <c>doc_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AtlasArticle> RetrieveOrganizationDocArticleAsync(
        Guid organizationId,
        string docId,
        AtlasRetrieveOrganizationDocArticleOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/docs/assets/{asset_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="assetId">The <c>asset_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>The response once its headers arrive, its body streaming in: dispose of it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BinaryResponse> RetrieveOrganizationDocAssetAsync(
        Guid organizationId,
        string assetId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/docs/assistant</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="atlasAssistantRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AtlasAssistantResponse> DocsAssistantOrganizationAsync(
        Guid organizationId,
        AtlasAssistantRequest atlasAssistantRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/docs/manifest</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AtlasManifest> RetrieveOrganizationDocsManifestAsync(
        Guid organizationId,
        AtlasRetrieveOrganizationDocsManifestOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/docs/me</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AtlasWorkspace> ListOrganizationDocsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/docs/search</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="atlasSearchRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AtlasSearchResponse> DocsSearchOrganizationAsync(
        Guid organizationId,
        AtlasSearchRequest atlasSearchRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>atlas</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAtlasApiWithRawResponse
{
    /// <summary>The <c>entries</c> operations, returning the status and headers of the response with its body.</summary>
    IAtlasEntriesApiWithRawResponse Entries { get; }

    /// <summary><see cref="IAtlasApi.RetrieveOrganizationDocArticleAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="docId">The <c>doc_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AtlasArticle>> RetrieveOrganizationDocArticleAsync(
        Guid organizationId,
        string docId,
        AtlasRetrieveOrganizationDocArticleOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAtlasApi.RetrieveOrganizationDocAssetAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="assetId">The <c>asset_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BinaryResponse>> RetrieveOrganizationDocAssetAsync(
        Guid organizationId,
        string assetId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAtlasApi.DocsAssistantOrganizationAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="atlasAssistantRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AtlasAssistantResponse>> DocsAssistantOrganizationAsync(
        Guid organizationId,
        AtlasAssistantRequest atlasAssistantRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAtlasApi.RetrieveOrganizationDocsManifestAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AtlasManifest>> RetrieveOrganizationDocsManifestAsync(
        Guid organizationId,
        AtlasRetrieveOrganizationDocsManifestOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAtlasApi.ListOrganizationDocsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AtlasWorkspace>> ListOrganizationDocsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAtlasApi.DocsSearchOrganizationAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="atlasSearchRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AtlasSearchResponse>> DocsSearchOrganizationAsync(
        Guid organizationId,
        AtlasSearchRequest atlasSearchRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>atlas</c> operations. Get it from <see cref="HyperfluidClient.Atlas"/>.</summary>
public sealed partial class AtlasApi : IAtlasApi
{
    internal AtlasApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Entries = new(transport);
    }

    /// <inheritdoc cref="IAtlasApi.WithRawResponse"/>
    public AtlasApiWithRawResponse WithRawResponse { get; }

    IAtlasApiWithRawResponse IAtlasApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IAtlasApi.Entries"/>
    public AtlasEntriesApi Entries { get; }

    IAtlasEntriesApi IAtlasApi.Entries => Entries;

    /// <inheritdoc/>
    public async Task<AtlasArticle> RetrieveOrganizationDocArticleAsync(
        Guid organizationId,
        string docId,
        AtlasRetrieveOrganizationDocArticleOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationDocArticleAsync(organizationId, docId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<BinaryResponse> RetrieveOrganizationDocAssetAsync(
        Guid organizationId,
        string assetId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationDocAssetAsync(organizationId, assetId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AtlasAssistantResponse> DocsAssistantOrganizationAsync(
        Guid organizationId,
        AtlasAssistantRequest atlasAssistantRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .DocsAssistantOrganizationAsync(organizationId, atlasAssistantRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AtlasManifest> RetrieveOrganizationDocsManifestAsync(
        Guid organizationId,
        AtlasRetrieveOrganizationDocsManifestOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationDocsManifestAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AtlasWorkspace> ListOrganizationDocsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationDocsAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AtlasSearchResponse> DocsSearchOrganizationAsync(
        Guid organizationId,
        AtlasSearchRequest atlasSearchRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .DocsSearchOrganizationAsync(organizationId, atlasSearchRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>atlas</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AtlasApiWithRawResponse : IAtlasApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AtlasApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Entries = new(transport);
    }

    /// <inheritdoc cref="IAtlasApiWithRawResponse.Entries"/>
    public AtlasEntriesApiWithRawResponse Entries { get; }

    IAtlasEntriesApiWithRawResponse IAtlasApiWithRawResponse.Entries => Entries;

    /// <inheritdoc/>
    public Task<ApiResponse<AtlasArticle>> RetrieveOrganizationDocArticleAsync(
        Guid organizationId,
        string docId,
        AtlasRetrieveOrganizationDocArticleOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(docId);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/docs/articles/{Uri.EscapeDataString(docId)}",
            "atlas.retrieve_organization_doc_article"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("locale", options?.Locale);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AtlasArticle,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<BinaryResponse>> RetrieveOrganizationDocAssetAsync(
        Guid organizationId,
        string assetId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(assetId);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/docs/assets/{Uri.EscapeDataString(assetId)}",
            "atlas.retrieve_organization_doc_asset"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendBinaryAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AtlasAssistantResponse>> DocsAssistantOrganizationAsync(
        Guid organizationId,
        AtlasAssistantRequest atlasAssistantRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(atlasAssistantRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/docs/assistant",
            "atlas.docs_assistant_organization"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(atlasAssistantRequest, HyperfluidJsonContext.Default.AtlasAssistantRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AtlasAssistantResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AtlasManifest>> RetrieveOrganizationDocsManifestAsync(
        Guid organizationId,
        AtlasRetrieveOrganizationDocsManifestOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/docs/manifest",
            "atlas.retrieve_organization_docs_manifest"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("locale", options?.Locale);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AtlasManifest,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AtlasWorkspace>> ListOrganizationDocsAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/docs/me",
            "atlas.list_organization_docs"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AtlasWorkspace,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AtlasSearchResponse>> DocsSearchOrganizationAsync(
        Guid organizationId,
        AtlasSearchRequest atlasSearchRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(atlasSearchRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/docs/search",
            "atlas.docs_search_organization"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(atlasSearchRequest, HyperfluidJsonContext.Default.AtlasSearchRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AtlasSearchResponse,
            requestOptions,
            cancellationToken
        );
    }
}
