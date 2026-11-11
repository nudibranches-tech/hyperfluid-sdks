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

/// <summary>The <c>decisions</c> operations, as <see cref="IHyperfluidClient.Decisions"/> exposes them; mock it in tests.</summary>
public interface IDecisionsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDecisionsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Ask an organization's own decision <c>ModelServing</c> one or more closed
    /// questions about a state.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="systemOneRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ApiException">402: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SystemOneResponse> DecideModelServingAsync(
        Guid organizationId,
        string name,
        SystemOneRequest systemOneRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Ask a platform shared decision model (e.g. <c>decide-s</c>) one or more closed
    /// questions about a state. Metered and, when priced, debited per decision
    /// to the calling organization by the gateway (§7).
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="systemOneRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ApiException">402: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502, 503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SystemOneResponse> DecideSharedModelAsync(
        Guid organizationId,
        string name,
        SystemOneRequest systemOneRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>decisions</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDecisionsApiWithRawResponse
{
    /// <summary><see cref="IDecisionsApi.DecideModelServingAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="systemOneRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SystemOneResponse>> DecideModelServingAsync(
        Guid organizationId,
        string name,
        SystemOneRequest systemOneRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDecisionsApi.DecideSharedModelAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="systemOneRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SystemOneResponse>> DecideSharedModelAsync(
        Guid organizationId,
        string name,
        SystemOneRequest systemOneRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>decisions</c> operations. Get it from <see cref="HyperfluidClient.Decisions"/>.</summary>
public sealed partial class DecisionsApi : IDecisionsApi
{
    internal DecisionsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDecisionsApi.WithRawResponse"/>
    public DecisionsApiWithRawResponse WithRawResponse { get; }

    IDecisionsApiWithRawResponse IDecisionsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<SystemOneResponse> DecideModelServingAsync(
        Guid organizationId,
        string name,
        SystemOneRequest systemOneRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .DecideModelServingAsync(organizationId, name, systemOneRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SystemOneResponse> DecideSharedModelAsync(
        Guid organizationId,
        string name,
        SystemOneRequest systemOneRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .DecideSharedModelAsync(organizationId, name, systemOneRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>decisions</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DecisionsApiWithRawResponse : IDecisionsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DecisionsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SystemOneResponse>> DecideModelServingAsync(
        Guid organizationId,
        string name,
        SystemOneRequest systemOneRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);
        ArgumentNullException.ThrowIfNull(systemOneRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/model-servings/{Uri.EscapeDataString(name)}/decisions",
            "decisions.decide_model_serving"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("402", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
            new("504", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(systemOneRequest, HyperfluidJsonContext.Default.SystemOneRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SystemOneResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SystemOneResponse>> DecideSharedModelAsync(
        Guid organizationId,
        string name,
        SystemOneRequest systemOneRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);
        ArgumentNullException.ThrowIfNull(systemOneRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/shared-models/{Uri.EscapeDataString(name)}/decisions",
            "decisions.decide_shared_model"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("402", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
            new("504", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(systemOneRequest, HyperfluidJsonContext.Default.SystemOneRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SystemOneResponse,
            requestOptions,
            cancellationToken
        );
    }
}
