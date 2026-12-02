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

/// <summary>The <c>argo_cd.applications.revisions</c> operations, as <see cref="IArgoCdApplicationsApi.Revisions"/> exposes them; mock it in tests.</summary>
public interface IArgoCdApplicationsRevisionsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IArgoCdApplicationsRevisionsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revision</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="app">The <c>app</c> path parameter.</param>
    /// <param name="argocdChangeRevisionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ArgocdApplicationDetail> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string app,
        ArgocdChangeRevisionRequest argocdChangeRevisionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revisions</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="app">The <c>app</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ArgocdRevisionOptionsResponse> ListAsync(
        Guid organizationId,
        Guid harborId,
        string app,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>argo_cd.applications.revisions</c> operations, returning the status and headers of the response with its body.</summary>
public interface IArgoCdApplicationsRevisionsApiWithRawResponse
{
    /// <summary><see cref="IArgoCdApplicationsRevisionsApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="app">The <c>app</c> path parameter.</param>
    /// <param name="argocdChangeRevisionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ArgocdApplicationDetail>> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string app,
        ArgocdChangeRevisionRequest argocdChangeRevisionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IArgoCdApplicationsRevisionsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="app">The <c>app</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ArgocdRevisionOptionsResponse>> ListAsync(
        Guid organizationId,
        Guid harborId,
        string app,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>argo_cd.applications.revisions</c> operations. Get it from <see cref="ArgoCdApplicationsApi.Revisions"/>.</summary>
public sealed partial class ArgoCdApplicationsRevisionsApi : IArgoCdApplicationsRevisionsApi
{
    internal ArgoCdApplicationsRevisionsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IArgoCdApplicationsRevisionsApi.WithRawResponse"/>
    public ArgoCdApplicationsRevisionsApiWithRawResponse WithRawResponse { get; }

    IArgoCdApplicationsRevisionsApiWithRawResponse IArgoCdApplicationsRevisionsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<ArgocdApplicationDetail> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string app,
        ArgocdChangeRevisionRequest argocdChangeRevisionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(organizationId, harborId, app, argocdChangeRevisionRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ArgocdRevisionOptionsResponse> ListAsync(
        Guid organizationId,
        Guid harborId,
        string app,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, harborId, app, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>argo_cd.applications.revisions</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ArgoCdApplicationsRevisionsApiWithRawResponse : IArgoCdApplicationsRevisionsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ArgoCdApplicationsRevisionsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ArgocdApplicationDetail>> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string app,
        ArgocdChangeRevisionRequest argocdChangeRevisionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(app);
        ArgumentNullException.ThrowIfNull(argocdChangeRevisionRequest);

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
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/argocd/applications/{Uri.EscapeDataString(app)}/revision",
            "argo_cd_applications_revisions.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(argocdChangeRevisionRequest, HyperfluidJsonContext.Default.ArgocdChangeRevisionRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ArgocdApplicationDetail,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ArgocdRevisionOptionsResponse>> ListAsync(
        Guid organizationId,
        Guid harborId,
        string app,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(app);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/argocd/applications/{Uri.EscapeDataString(app)}/revisions",
            "argo_cd_applications_revisions.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ArgocdRevisionOptionsResponse,
            requestOptions,
            cancellationToken
        );
    }
}
