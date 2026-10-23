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

/// <summary>The <c>registry_views.projects.images</c> operations, as <see cref="IRegistryViewsProjectsApi.Images"/> exposes them; mock it in tests.</summary>
public interface IRegistryViewsProjectsImagesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IRegistryViewsProjectsImagesApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Delete a whole image: resolve every tag's digest and delete each manifest.
    /// Editor role. Idempotent in spirit — an image with no tags is a no-op <c>204</c>.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="projectId">The <c>project_id</c> path parameter.</param>
    /// <param name="image">The <c>image</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        Guid projectId,
        string image,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Delete a single manifest by digest. Every tag pointing at this digest is
    /// removed with it (registry v2 deletes by digest). Editor role.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="projectId">The <c>project_id</c> path parameter.</param>
    /// <param name="image">The <c>image</c> path parameter.</param>
    /// <param name="digest">The <c>digest</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteManifestAsync(
        Guid organizationId,
        Guid harborId,
        Guid projectId,
        string image,
        string digest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Fetch the stored scan report for an image reference's digest. <c>404</c> when the
    /// caller has no org role or the digest has no recorded scan.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="projectId">The <c>project_id</c> path parameter.</param>
    /// <param name="image">The <c>image</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ImageScan> RetrieveScanAsync(
        Guid organizationId,
        Guid harborId,
        Guid projectId,
        string image,
        RegistryViewsProjectsImagesRetrieveScanOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Request a manual scan of an image reference. Records a <c>pending</c> row and
    /// creates a <c>RegistryScan</c> CR (operator → Trivy Job → report). Editor role.
    /// Idempotent: re-requesting the same digest resets the row to <c>pending</c> and the
    /// CR create is a no-op on the deterministic name.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="projectId">The <c>project_id</c> path parameter.</param>
    /// <param name="image">The <c>image</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ImageScan> ScanAsync(
        Guid organizationId,
        Guid harborId,
        Guid projectId,
        string image,
        RegistryViewsProjectsImagesScanOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// List tags for <c>&lt;harbor&gt;/&lt;project&gt;/&lt;image&gt;</c>, with each tag's manifest digest and
    /// best-effort size, **gated on the caller's Hyperfluid org role**.
    /// </summary>
    /// <remarks>
    /// Any org member (viewer / editor / owner) can read tags for any project in
    /// the harbor's registry. A caller with no org role gets <c>404</c> (indistinguishable
    /// from "no such project" — no existence leak). This mirrors how caas / dbaas /
    /// buckets are gated — a single org-level role, no per-project membership table.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="projectId">The <c>project_id</c> path parameter.</param>
    /// <param name="image">The <c>image</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<TagsResponse> ListTagsAsync(
        Guid organizationId,
        Guid harborId,
        Guid projectId,
        string image,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>registry_views.projects.images</c> operations, returning the status and headers of the response with its body.</summary>
public interface IRegistryViewsProjectsImagesApiWithRawResponse
{
    /// <summary><see cref="IRegistryViewsProjectsImagesApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="projectId">The <c>project_id</c> path parameter.</param>
    /// <param name="image">The <c>image</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        Guid projectId,
        string image,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IRegistryViewsProjectsImagesApi.DeleteManifestAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="projectId">The <c>project_id</c> path parameter.</param>
    /// <param name="image">The <c>image</c> path parameter.</param>
    /// <param name="digest">The <c>digest</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteManifestAsync(
        Guid organizationId,
        Guid harborId,
        Guid projectId,
        string image,
        string digest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IRegistryViewsProjectsImagesApi.RetrieveScanAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="projectId">The <c>project_id</c> path parameter.</param>
    /// <param name="image">The <c>image</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ImageScan>> RetrieveScanAsync(
        Guid organizationId,
        Guid harborId,
        Guid projectId,
        string image,
        RegistryViewsProjectsImagesRetrieveScanOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IRegistryViewsProjectsImagesApi.ScanAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="projectId">The <c>project_id</c> path parameter.</param>
    /// <param name="image">The <c>image</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ImageScan>> ScanAsync(
        Guid organizationId,
        Guid harborId,
        Guid projectId,
        string image,
        RegistryViewsProjectsImagesScanOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IRegistryViewsProjectsImagesApi.ListTagsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="projectId">The <c>project_id</c> path parameter.</param>
    /// <param name="image">The <c>image</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<TagsResponse>> ListTagsAsync(
        Guid organizationId,
        Guid harborId,
        Guid projectId,
        string image,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>registry_views.projects.images</c> operations. Get it from <see cref="RegistryViewsProjectsApi.Images"/>.</summary>
public sealed partial class RegistryViewsProjectsImagesApi : IRegistryViewsProjectsImagesApi
{
    internal RegistryViewsProjectsImagesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IRegistryViewsProjectsImagesApi.WithRawResponse"/>
    public RegistryViewsProjectsImagesApiWithRawResponse WithRawResponse { get; }

    IRegistryViewsProjectsImagesApiWithRawResponse IRegistryViewsProjectsImagesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        Guid projectId,
        string image,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(organizationId, harborId, projectId, image, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public Task DeleteManifestAsync(
        Guid organizationId,
        Guid harborId,
        Guid projectId,
        string image,
        string digest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.DeleteManifestAsync(
            organizationId,
            harborId,
            projectId,
            image,
            digest,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public async Task<ImageScan> RetrieveScanAsync(
        Guid organizationId,
        Guid harborId,
        Guid projectId,
        string image,
        RegistryViewsProjectsImagesRetrieveScanOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveScanAsync(organizationId, harborId, projectId, image, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ImageScan> ScanAsync(
        Guid organizationId,
        Guid harborId,
        Guid projectId,
        string image,
        RegistryViewsProjectsImagesScanOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ScanAsync(organizationId, harborId, projectId, image, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<TagsResponse> ListTagsAsync(
        Guid organizationId,
        Guid harborId,
        Guid projectId,
        string image,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListTagsAsync(organizationId, harborId, projectId, image, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>registry_views.projects.images</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class RegistryViewsProjectsImagesApiWithRawResponse : IRegistryViewsProjectsImagesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal RegistryViewsProjectsImagesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        Guid projectId,
        string image,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(image);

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
        var projectIdSegment = ApiRequest.EncodePathParam(
            "project_id",
            projectId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/registry/projects/{projectIdSegment}/images/{Uri.EscapeDataString(image)}",
            "registry_views_projects_images.delete"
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
    public Task<ApiResponse> DeleteManifestAsync(
        Guid organizationId,
        Guid harborId,
        Guid projectId,
        string image,
        string digest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(image);
        ArgumentException.ThrowIfNullOrEmpty(digest);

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
        var projectIdSegment = ApiRequest.EncodePathParam(
            "project_id",
            projectId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/registry/projects/{projectIdSegment}/images/{Uri.EscapeDataString(image)}/manifests/{Uri.EscapeDataString(digest)}",
            "registry_views_projects_images.delete_manifest"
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
    public Task<ApiResponse<ImageScan>> RetrieveScanAsync(
        Guid organizationId,
        Guid harborId,
        Guid projectId,
        string image,
        RegistryViewsProjectsImagesRetrieveScanOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(image);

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
        var projectIdSegment = ApiRequest.EncodePathParam(
            "project_id",
            projectId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/registry/projects/{projectIdSegment}/images/{Uri.EscapeDataString(image)}/scan",
            "registry_views_projects_images.retrieve_scan"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("reference", options?.Reference);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ImageScan,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ImageScan>> ScanAsync(
        Guid organizationId,
        Guid harborId,
        Guid projectId,
        string image,
        RegistryViewsProjectsImagesScanOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(image);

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
        var projectIdSegment = ApiRequest.EncodePathParam(
            "project_id",
            projectId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/registry/projects/{projectIdSegment}/images/{Uri.EscapeDataString(image)}/scan",
            "registry_views_projects_images.scan"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("reference", options?.Reference);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ImageScan,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<TagsResponse>> ListTagsAsync(
        Guid organizationId,
        Guid harborId,
        Guid projectId,
        string image,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(image);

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
        var projectIdSegment = ApiRequest.EncodePathParam(
            "project_id",
            projectId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/registry/projects/{projectIdSegment}/images/{Uri.EscapeDataString(image)}/tags",
            "registry_views_projects_images.list_tags"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.TagsResponse,
            requestOptions,
            cancellationToken
        );
    }
}
