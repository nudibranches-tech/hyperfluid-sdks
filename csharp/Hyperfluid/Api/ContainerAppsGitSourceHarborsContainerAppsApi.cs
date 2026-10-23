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

/// <summary>The <c>container_apps_git_source.harbors.container_apps</c> operations, as <see cref="IContainerAppsGitSourceHarborsApi.ContainerApps"/> exposes them; mock it in tests.</summary>
public interface IContainerAppsGitSourceHarborsContainerAppsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IContainerAppsGitSourceHarborsContainerAppsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/forgejo-credential</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="linkForgejoCredentialRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<LinkForgejoCredentialResponse> ImageSourceForgejoCredentialAsync(
        Guid organizationId,
        Guid harborId,
        LinkForgejoCredentialRequest linkForgejoCredentialRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/preview</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="previewImageSourceRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PreviewImageSourceResponse> PreviewImageSourceAsync(
        Guid organizationId,
        Guid harborId,
        PreviewImageSourceRequest previewImageSourceRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/test-credential</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="testGitCredentialRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<TestGitCredentialResponse> TestGitCredentialAsync(
        Guid organizationId,
        Guid harborId,
        TestGitCredentialRequest testGitCredentialRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>container_apps_git_source.harbors.container_apps</c> operations, returning the status and headers of the response with its body.</summary>
public interface IContainerAppsGitSourceHarborsContainerAppsApiWithRawResponse
{
    /// <summary><see cref="IContainerAppsGitSourceHarborsContainerAppsApi.ImageSourceForgejoCredentialAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="linkForgejoCredentialRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<LinkForgejoCredentialResponse>> ImageSourceForgejoCredentialAsync(
        Guid organizationId,
        Guid harborId,
        LinkForgejoCredentialRequest linkForgejoCredentialRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IContainerAppsGitSourceHarborsContainerAppsApi.PreviewImageSourceAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="previewImageSourceRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PreviewImageSourceResponse>> PreviewImageSourceAsync(
        Guid organizationId,
        Guid harborId,
        PreviewImageSourceRequest previewImageSourceRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IContainerAppsGitSourceHarborsContainerAppsApi.TestGitCredentialAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="testGitCredentialRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<TestGitCredentialResponse>> TestGitCredentialAsync(
        Guid organizationId,
        Guid harborId,
        TestGitCredentialRequest testGitCredentialRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>container_apps_git_source.harbors.container_apps</c> operations. Get it from <see cref="ContainerAppsGitSourceHarborsApi.ContainerApps"/>.</summary>
public sealed partial class ContainerAppsGitSourceHarborsContainerAppsApi
    : IContainerAppsGitSourceHarborsContainerAppsApi
{
    internal ContainerAppsGitSourceHarborsContainerAppsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IContainerAppsGitSourceHarborsContainerAppsApi.WithRawResponse"/>
    public ContainerAppsGitSourceHarborsContainerAppsApiWithRawResponse WithRawResponse { get; }

    IContainerAppsGitSourceHarborsContainerAppsApiWithRawResponse IContainerAppsGitSourceHarborsContainerAppsApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<LinkForgejoCredentialResponse> ImageSourceForgejoCredentialAsync(
        Guid organizationId,
        Guid harborId,
        LinkForgejoCredentialRequest linkForgejoCredentialRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ImageSourceForgejoCredentialAsync(
                organizationId,
                harborId,
                linkForgejoCredentialRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<PreviewImageSourceResponse> PreviewImageSourceAsync(
        Guid organizationId,
        Guid harborId,
        PreviewImageSourceRequest previewImageSourceRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .PreviewImageSourceAsync(
                organizationId,
                harborId,
                previewImageSourceRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<TestGitCredentialResponse> TestGitCredentialAsync(
        Guid organizationId,
        Guid harborId,
        TestGitCredentialRequest testGitCredentialRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .TestGitCredentialAsync(
                organizationId,
                harborId,
                testGitCredentialRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>container_apps_git_source.harbors.container_apps</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ContainerAppsGitSourceHarborsContainerAppsApiWithRawResponse
    : IContainerAppsGitSourceHarborsContainerAppsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ContainerAppsGitSourceHarborsContainerAppsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<LinkForgejoCredentialResponse>> ImageSourceForgejoCredentialAsync(
        Guid organizationId,
        Guid harborId,
        LinkForgejoCredentialRequest linkForgejoCredentialRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(linkForgejoCredentialRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/container-apps/image-source/forgejo-credential",
            "container_apps_git_source_harbors_container_apps.image_source_forgejo_credential"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(linkForgejoCredentialRequest, HyperfluidJsonContext.Default.LinkForgejoCredentialRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.LinkForgejoCredentialResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PreviewImageSourceResponse>> PreviewImageSourceAsync(
        Guid organizationId,
        Guid harborId,
        PreviewImageSourceRequest previewImageSourceRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(previewImageSourceRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/container-apps/image-source/preview",
            "container_apps_git_source_harbors_container_apps.preview_image_source"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(previewImageSourceRequest, HyperfluidJsonContext.Default.PreviewImageSourceRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PreviewImageSourceResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<TestGitCredentialResponse>> TestGitCredentialAsync(
        Guid organizationId,
        Guid harborId,
        TestGitCredentialRequest testGitCredentialRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(testGitCredentialRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/container-apps/image-source/test-credential",
            "container_apps_git_source_harbors_container_apps.test_git_credential"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(testGitCredentialRequest, HyperfluidJsonContext.Default.TestGitCredentialRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.TestGitCredentialResponse,
            requestOptions,
            cancellationToken
        );
    }
}
