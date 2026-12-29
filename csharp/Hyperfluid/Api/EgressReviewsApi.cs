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

/// <summary>The <c>egress.reviews</c> operations, as <see cref="IEgressApi.Reviews"/> exposes them; mock it in tests.</summary>
public interface IEgressReviewsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IEgressReviewsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// The items of the organization's environments in a review state
    /// (<c>proposed</c> by default: waiting for the organization's reviewers).
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<EgressReviewItemDto>> ListAsync(
        Guid organizationId,
        EgressReviewsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Accept an item the platform offers: an entry is appended to the
    /// organization's list (the item's rule, or with <c>as_reference</c> the
    /// platform rule that covers it), and the decision recorded.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="listName">The <c>list_name</c> path parameter.</param>
    /// <param name="itemKey">The <c>item_key</c> path parameter.</param>
    /// <param name="acceptEgressItemRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EgressItemDto> AcceptAsync(
        Guid organizationId,
        Guid harborId,
        string listName,
        string itemKey,
        AcceptEgressItemRequest acceptEgressItemRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Escalate an item the platform does not offer to the cockpit.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="listName">The <c>list_name</c> path parameter.</param>
    /// <param name="itemKey">The <c>item_key</c> path parameter.</param>
    /// <param name="escalateEgressItemRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EgressItemDto> EscalateAsync(
        Guid organizationId,
        Guid harborId,
        string listName,
        string itemKey,
        EscalateEgressItemRequest escalateEgressItemRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Refuse an item, with a comment the list's managers read.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="listName">The <c>list_name</c> path parameter.</param>
    /// <param name="itemKey">The <c>item_key</c> path parameter.</param>
    /// <param name="refuseEgressItemRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EgressItemDto> RefuseAsync(
        Guid organizationId,
        Guid harborId,
        string listName,
        string itemKey,
        RefuseEgressItemRequest refuseEgressItemRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>egress.reviews</c> operations, returning the status and headers of the response with its body.</summary>
public interface IEgressReviewsApiWithRawResponse
{
    /// <summary><see cref="IEgressReviewsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<EgressReviewItemDto>>> ListAsync(
        Guid organizationId,
        EgressReviewsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IEgressReviewsApi.AcceptAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="listName">The <c>list_name</c> path parameter.</param>
    /// <param name="itemKey">The <c>item_key</c> path parameter.</param>
    /// <param name="acceptEgressItemRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EgressItemDto>> AcceptAsync(
        Guid organizationId,
        Guid harborId,
        string listName,
        string itemKey,
        AcceptEgressItemRequest acceptEgressItemRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IEgressReviewsApi.EscalateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="listName">The <c>list_name</c> path parameter.</param>
    /// <param name="itemKey">The <c>item_key</c> path parameter.</param>
    /// <param name="escalateEgressItemRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EgressItemDto>> EscalateAsync(
        Guid organizationId,
        Guid harborId,
        string listName,
        string itemKey,
        EscalateEgressItemRequest escalateEgressItemRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IEgressReviewsApi.RefuseAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="listName">The <c>list_name</c> path parameter.</param>
    /// <param name="itemKey">The <c>item_key</c> path parameter.</param>
    /// <param name="refuseEgressItemRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EgressItemDto>> RefuseAsync(
        Guid organizationId,
        Guid harborId,
        string listName,
        string itemKey,
        RefuseEgressItemRequest refuseEgressItemRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>egress.reviews</c> operations. Get it from <see cref="EgressApi.Reviews"/>.</summary>
public sealed partial class EgressReviewsApi : IEgressReviewsApi
{
    internal EgressReviewsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IEgressReviewsApi.WithRawResponse"/>
    public EgressReviewsApiWithRawResponse WithRawResponse { get; }

    IEgressReviewsApiWithRawResponse IEgressReviewsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<EgressReviewItemDto>> ListAsync(
        Guid organizationId,
        EgressReviewsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<EgressItemDto> AcceptAsync(
        Guid organizationId,
        Guid harborId,
        string listName,
        string itemKey,
        AcceptEgressItemRequest acceptEgressItemRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .AcceptAsync(
                organizationId,
                harborId,
                listName,
                itemKey,
                acceptEgressItemRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<EgressItemDto> EscalateAsync(
        Guid organizationId,
        Guid harborId,
        string listName,
        string itemKey,
        EscalateEgressItemRequest escalateEgressItemRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .EscalateAsync(
                organizationId,
                harborId,
                listName,
                itemKey,
                escalateEgressItemRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<EgressItemDto> RefuseAsync(
        Guid organizationId,
        Guid harborId,
        string listName,
        string itemKey,
        RefuseEgressItemRequest refuseEgressItemRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RefuseAsync(
                organizationId,
                harborId,
                listName,
                itemKey,
                refuseEgressItemRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>egress.reviews</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class EgressReviewsApiWithRawResponse : IEgressReviewsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal EgressReviewsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<EgressReviewItemDto>>> ListAsync(
        Guid organizationId,
        EgressReviewsListOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/egress/reviews",
            "egress_reviews.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("status", options?.Status);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListEgressReviewItemDto,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EgressItemDto>> AcceptAsync(
        Guid organizationId,
        Guid harborId,
        string listName,
        string itemKey,
        AcceptEgressItemRequest acceptEgressItemRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(listName);
        ArgumentException.ThrowIfNullOrEmpty(itemKey);
        ArgumentNullException.ThrowIfNull(acceptEgressItemRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/egress/reviews/{harborIdSegment}/{Uri.EscapeDataString(listName)}/{Uri.EscapeDataString(itemKey)}/accept",
            "egress_reviews.accept"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(acceptEgressItemRequest, HyperfluidJsonContext.Default.AcceptEgressItemRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.EgressItemDto,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EgressItemDto>> EscalateAsync(
        Guid organizationId,
        Guid harborId,
        string listName,
        string itemKey,
        EscalateEgressItemRequest escalateEgressItemRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(listName);
        ArgumentException.ThrowIfNullOrEmpty(itemKey);
        ArgumentNullException.ThrowIfNull(escalateEgressItemRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/egress/reviews/{harborIdSegment}/{Uri.EscapeDataString(listName)}/{Uri.EscapeDataString(itemKey)}/escalate",
            "egress_reviews.escalate"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(escalateEgressItemRequest, HyperfluidJsonContext.Default.EscalateEgressItemRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.EgressItemDto,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EgressItemDto>> RefuseAsync(
        Guid organizationId,
        Guid harborId,
        string listName,
        string itemKey,
        RefuseEgressItemRequest refuseEgressItemRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(listName);
        ArgumentException.ThrowIfNullOrEmpty(itemKey);
        ArgumentNullException.ThrowIfNull(refuseEgressItemRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/egress/reviews/{harborIdSegment}/{Uri.EscapeDataString(listName)}/{Uri.EscapeDataString(itemKey)}/refuse",
            "egress_reviews.refuse"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(refuseEgressItemRequest, HyperfluidJsonContext.Default.RefuseEgressItemRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.EgressItemDto,
            requestOptions,
            cancellationToken
        );
    }
}
