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

/// <summary>The <c>manifests</c> operations, as <see cref="IHyperfluidClient.Manifests"/> exposes them; mock it in tests.</summary>
public interface IManifestsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IManifestsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="applyManifestsRequest">The request body.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ApiException">413: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ApplyManifestsResponse> ApplyAsync(
        Guid organizationId,
        Guid harborId,
        ApplyManifestsRequest applyManifestsRequest,
        ManifestsApplyOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>manifests</c> operations, returning the status and headers of the response with its body.</summary>
public interface IManifestsApiWithRawResponse
{
    /// <summary><see cref="IManifestsApi.ApplyAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="applyManifestsRequest">The request body.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ApplyManifestsResponse>> ApplyAsync(
        Guid organizationId,
        Guid harborId,
        ApplyManifestsRequest applyManifestsRequest,
        ManifestsApplyOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>manifests</c> operations. Get it from <see cref="HyperfluidClient.Manifests"/>.</summary>
public sealed partial class ManifestsApi : IManifestsApi
{
    internal ManifestsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IManifestsApi.WithRawResponse"/>
    public ManifestsApiWithRawResponse WithRawResponse { get; }

    IManifestsApiWithRawResponse IManifestsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<ApplyManifestsResponse> ApplyAsync(
        Guid organizationId,
        Guid harborId,
        ApplyManifestsRequest applyManifestsRequest,
        ManifestsApplyOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ApplyAsync(organizationId, harborId, applyManifestsRequest, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>manifests</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ManifestsApiWithRawResponse : IManifestsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ManifestsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ApplyManifestsResponse>> ApplyAsync(
        Guid organizationId,
        Guid harborId,
        ApplyManifestsRequest applyManifestsRequest,
        ManifestsApplyOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(applyManifestsRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/manifests/apply",
            "manifests.apply"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("413", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("dry_run", options?.DryRun);
        request.SetJsonBody(applyManifestsRequest, HyperfluidJsonContext.Default.ApplyManifestsRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ApplyManifestsResponse,
            requestOptions,
            cancellationToken
        );
    }
}
