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

/// <summary>The <c>support.tickets</c> operations, as <see cref="ISupportApi.Tickets"/> exposes them; mock it in tests.</summary>
public interface ISupportTicketsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ISupportTicketsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>messages</c> operations.</summary>
    ISupportTicketsMessagesApi Messages { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/support/tickets</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<SupportTicketResponse>> ListAsync(
        Guid organizationId,
        SupportTicketsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/support/tickets</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="createSupportTicketRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SupportTicketResponse> CreateAsync(
        Guid organizationId,
        CreateSupportTicketRequest createSupportTicketRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="ticketId">The <c>ticket_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SupportTicketResponse> RetrieveAsync(
        Guid organizationId,
        Guid ticketId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="ticketId">The <c>ticket_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<SupportTicketEventResponse>> ListEventsAsync(
        Guid organizationId,
        Guid ticketId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/status</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="ticketId">The <c>ticket_id</c> path parameter.</param>
    /// <param name="updateTicketStatusRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SupportTicketResponse> StatusAsync(
        Guid organizationId,
        Guid ticketId,
        UpdateTicketStatusRequest updateTicketStatusRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>support.tickets</c> operations, returning the status and headers of the response with its body.</summary>
public interface ISupportTicketsApiWithRawResponse
{
    /// <summary>The <c>messages</c> operations, returning the status and headers of the response with its body.</summary>
    ISupportTicketsMessagesApiWithRawResponse Messages { get; }

    /// <summary><see cref="ISupportTicketsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<SupportTicketResponse>>> ListAsync(
        Guid organizationId,
        SupportTicketsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISupportTicketsApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="createSupportTicketRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SupportTicketResponse>> CreateAsync(
        Guid organizationId,
        CreateSupportTicketRequest createSupportTicketRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISupportTicketsApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="ticketId">The <c>ticket_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SupportTicketResponse>> RetrieveAsync(
        Guid organizationId,
        Guid ticketId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISupportTicketsApi.ListEventsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="ticketId">The <c>ticket_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<SupportTicketEventResponse>>> ListEventsAsync(
        Guid organizationId,
        Guid ticketId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISupportTicketsApi.StatusAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="ticketId">The <c>ticket_id</c> path parameter.</param>
    /// <param name="updateTicketStatusRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SupportTicketResponse>> StatusAsync(
        Guid organizationId,
        Guid ticketId,
        UpdateTicketStatusRequest updateTicketStatusRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>support.tickets</c> operations. Get it from <see cref="SupportApi.Tickets"/>.</summary>
public sealed partial class SupportTicketsApi : ISupportTicketsApi
{
    internal SupportTicketsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Messages = new(transport);
    }

    /// <inheritdoc cref="ISupportTicketsApi.WithRawResponse"/>
    public SupportTicketsApiWithRawResponse WithRawResponse { get; }

    ISupportTicketsApiWithRawResponse ISupportTicketsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="ISupportTicketsApi.Messages"/>
    public SupportTicketsMessagesApi Messages { get; }

    ISupportTicketsMessagesApi ISupportTicketsApi.Messages => Messages;

    /// <inheritdoc/>
    public async Task<List<SupportTicketResponse>> ListAsync(
        Guid organizationId,
        SupportTicketsListOptions? options = null,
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
    public async Task<SupportTicketResponse> CreateAsync(
        Guid organizationId,
        CreateSupportTicketRequest createSupportTicketRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(organizationId, createSupportTicketRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SupportTicketResponse> RetrieveAsync(
        Guid organizationId,
        Guid ticketId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, ticketId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<SupportTicketEventResponse>> ListEventsAsync(
        Guid organizationId,
        Guid ticketId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListEventsAsync(organizationId, ticketId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SupportTicketResponse> StatusAsync(
        Guid organizationId,
        Guid ticketId,
        UpdateTicketStatusRequest updateTicketStatusRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .StatusAsync(organizationId, ticketId, updateTicketStatusRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>support.tickets</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class SupportTicketsApiWithRawResponse : ISupportTicketsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal SupportTicketsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Messages = new(transport);
    }

    /// <inheritdoc cref="ISupportTicketsApiWithRawResponse.Messages"/>
    public SupportTicketsMessagesApiWithRawResponse Messages { get; }

    ISupportTicketsMessagesApiWithRawResponse ISupportTicketsApiWithRawResponse.Messages => Messages;

    /// <inheritdoc/>
    public Task<ApiResponse<List<SupportTicketResponse>>> ListAsync(
        Guid organizationId,
        SupportTicketsListOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/support/tickets",
            "support_tickets.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("status", options?.Status);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListSupportTicketResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SupportTicketResponse>> CreateAsync(
        Guid organizationId,
        CreateSupportTicketRequest createSupportTicketRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createSupportTicketRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/support/tickets",
            "support_tickets.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createSupportTicketRequest, HyperfluidJsonContext.Default.CreateSupportTicketRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SupportTicketResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SupportTicketResponse>> RetrieveAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/support/tickets/{ticketIdSegment}",
            "support_tickets.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SupportTicketResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<SupportTicketEventResponse>>> ListEventsAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/support/tickets/{ticketIdSegment}/events",
            "support_tickets.list_events"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListSupportTicketEventResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SupportTicketResponse>> StatusAsync(
        Guid organizationId,
        Guid ticketId,
        UpdateTicketStatusRequest updateTicketStatusRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateTicketStatusRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/support/tickets/{ticketIdSegment}/status",
            "support_tickets.status"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateTicketStatusRequest, HyperfluidJsonContext.Default.UpdateTicketStatusRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SupportTicketResponse,
            requestOptions,
            cancellationToken
        );
    }
}
