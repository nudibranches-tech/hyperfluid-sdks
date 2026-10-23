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

/// <summary>The <c>support.tickets.messages</c> operations, as <see cref="ISupportTicketsApi.Messages"/> exposes them; mock it in tests.</summary>
public interface ISupportTicketsMessagesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ISupportTicketsMessagesApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="ticketId">The <c>ticket_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<SupportTicketMessageResponse>> ListAsync(
        Guid organizationId,
        Guid ticketId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="ticketId">The <c>ticket_id</c> path parameter.</param>
    /// <param name="createSupportMessageRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SupportTicketMessageResponse> CreateAsync(
        Guid organizationId,
        Guid ticketId,
        CreateSupportMessageRequest createSupportMessageRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>support.tickets.messages</c> operations, returning the status and headers of the response with its body.</summary>
public interface ISupportTicketsMessagesApiWithRawResponse
{
    /// <summary><see cref="ISupportTicketsMessagesApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="ticketId">The <c>ticket_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<SupportTicketMessageResponse>>> ListAsync(
        Guid organizationId,
        Guid ticketId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISupportTicketsMessagesApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="ticketId">The <c>ticket_id</c> path parameter.</param>
    /// <param name="createSupportMessageRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SupportTicketMessageResponse>> CreateAsync(
        Guid organizationId,
        Guid ticketId,
        CreateSupportMessageRequest createSupportMessageRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>support.tickets.messages</c> operations. Get it from <see cref="SupportTicketsApi.Messages"/>.</summary>
public sealed partial class SupportTicketsMessagesApi : ISupportTicketsMessagesApi
{
    internal SupportTicketsMessagesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ISupportTicketsMessagesApi.WithRawResponse"/>
    public SupportTicketsMessagesApiWithRawResponse WithRawResponse { get; }

    ISupportTicketsMessagesApiWithRawResponse ISupportTicketsMessagesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<SupportTicketMessageResponse>> ListAsync(
        Guid organizationId,
        Guid ticketId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, ticketId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SupportTicketMessageResponse> CreateAsync(
        Guid organizationId,
        Guid ticketId,
        CreateSupportMessageRequest createSupportMessageRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(organizationId, ticketId, createSupportMessageRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>support.tickets.messages</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class SupportTicketsMessagesApiWithRawResponse : ISupportTicketsMessagesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal SupportTicketsMessagesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<SupportTicketMessageResponse>>> ListAsync(
        Guid organizationId,
        Guid ticketId,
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
        var ticketIdSegment = ApiRequest.EncodePathParam(
            "ticket_id",
            ticketId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/support/tickets/{ticketIdSegment}/messages",
            "support_tickets_messages.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListSupportTicketMessageResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SupportTicketMessageResponse>> CreateAsync(
        Guid organizationId,
        Guid ticketId,
        CreateSupportMessageRequest createSupportMessageRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createSupportMessageRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var ticketIdSegment = ApiRequest.EncodePathParam(
            "ticket_id",
            ticketId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/support/tickets/{ticketIdSegment}/messages",
            "support_tickets_messages.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createSupportMessageRequest, HyperfluidJsonContext.Default.CreateSupportMessageRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SupportTicketMessageResponse,
            requestOptions,
            cancellationToken
        );
    }
}
