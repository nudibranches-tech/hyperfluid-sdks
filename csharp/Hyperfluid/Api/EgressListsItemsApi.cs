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

/// <summary>The <c>egress.lists.items</c> operations, as <see cref="IEgressListsApi.Items"/> exposes them; mock it in tests.</summary>
public interface IEgressListsItemsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IEgressListsItemsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Add one item to a list ("Add to a list" from a dropped flow): one
    /// destination with exactly one port entry. Another port of a destination
    /// already in the list is another item; an item the list holds is left as is.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="listName">The <c>list_name</c> path parameter.</param>
    /// <param name="addEgressItemRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EgressItemDto> CreateAsync(
        Guid organizationId,
        Guid harborId,
        string listName,
        AddEgressItemRequest addEgressItemRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Remove one destination from a list.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="listName">The <c>list_name</c> path parameter.</param>
    /// <param name="itemKey">The <c>item_key</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string listName,
        string itemKey,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>egress.lists.items</c> operations, returning the status and headers of the response with its body.</summary>
public interface IEgressListsItemsApiWithRawResponse
{
    /// <summary><see cref="IEgressListsItemsApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="listName">The <c>list_name</c> path parameter.</param>
    /// <param name="addEgressItemRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EgressItemDto>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        string listName,
        AddEgressItemRequest addEgressItemRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IEgressListsItemsApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="listName">The <c>list_name</c> path parameter.</param>
    /// <param name="itemKey">The <c>item_key</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string listName,
        string itemKey,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>egress.lists.items</c> operations. Get it from <see cref="EgressListsApi.Items"/>.</summary>
public sealed partial class EgressListsItemsApi : IEgressListsItemsApi
{
    internal EgressListsItemsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IEgressListsItemsApi.WithRawResponse"/>
    public EgressListsItemsApiWithRawResponse WithRawResponse { get; }

    IEgressListsItemsApiWithRawResponse IEgressListsItemsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<EgressItemDto> CreateAsync(
        Guid organizationId,
        Guid harborId,
        string listName,
        AddEgressItemRequest addEgressItemRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(organizationId, harborId, listName, addEgressItemRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string listName,
        string itemKey,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(organizationId, harborId, listName, itemKey, requestOptions, cancellationToken);
}

/// <summary>The <c>egress.lists.items</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class EgressListsItemsApiWithRawResponse : IEgressListsItemsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal EgressListsItemsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EgressItemDto>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        string listName,
        AddEgressItemRequest addEgressItemRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(listName);
        ArgumentNullException.ThrowIfNull(addEgressItemRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/egress/lists/{Uri.EscapeDataString(listName)}/items",
            "egress_lists_items.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(addEgressItemRequest, HyperfluidJsonContext.Default.AddEgressItemRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.EgressItemDto,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string listName,
        string itemKey,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(listName);
        ArgumentException.ThrowIfNullOrEmpty(itemKey);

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
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/egress/lists/{Uri.EscapeDataString(listName)}/items/{Uri.EscapeDataString(itemKey)}",
            "egress_lists_items.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
