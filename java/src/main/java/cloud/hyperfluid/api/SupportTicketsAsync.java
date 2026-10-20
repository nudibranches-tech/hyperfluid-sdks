// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateSupportTicketRequest;
import cloud.hyperfluid.models.SupportTicketEventResponse;
import cloud.hyperfluid.models.SupportTicketResponse;
import cloud.hyperfluid.models.UpdateTicketStatusRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code support.tickets} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SupportTicketsAsync {
    private final SupportTickets sync;
    private final WithRawResponse withRawResponse;

    private final SupportTicketsMessagesAsync messages;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SupportTicketsAsync(SupportTickets sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.messages = new SupportTicketsMessagesAsync(sync.messages());
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * The {@code messages} operations.
     *
     * @return the operations
     */
    public SupportTicketsMessagesAsync messages() {
        return messages;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<SupportTicketResponse>> list(final UUID organizationId) {
        return list(organizationId, SupportTicketsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<SupportTicketResponse>> list(
            final UUID organizationId, final SupportTicketsListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<SupportTicketResponse>> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, SupportTicketsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<SupportTicketResponse>> list(
            final UUID organizationId,
            final SupportTicketsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createSupportTicketRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SupportTicketResponse> create(
            final UUID organizationId,
            final CreateSupportTicketRequest createSupportTicketRequest) {
        return create(organizationId, createSupportTicketRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createSupportTicketRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SupportTicketResponse> create(
            final UUID organizationId,
            final CreateSupportTicketRequest createSupportTicketRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, createSupportTicketRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SupportTicketResponse> retrieve(
            final UUID organizationId, final UUID ticketId) {
        return retrieve(organizationId, ticketId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SupportTicketResponse> retrieve(
            final UUID organizationId, final UUID ticketId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, ticketId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<SupportTicketEventResponse>> listEvents(
            final UUID organizationId, final UUID ticketId) {
        return listEvents(organizationId, ticketId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<SupportTicketEventResponse>> listEvents(
            final UUID organizationId, final UUID ticketId, final RequestOptions requestOptions) {
        return sync.exchangeListEvents(organizationId, ticketId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/status}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param updateTicketStatusRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SupportTicketResponse> status(
            final UUID organizationId,
            final UUID ticketId,
            final UpdateTicketStatusRequest updateTicketStatusRequest) {
        return status(organizationId, ticketId, updateTicketStatusRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/status}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param updateTicketStatusRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SupportTicketResponse> status(
            final UUID organizationId,
            final UUID ticketId,
            final UpdateTicketStatusRequest updateTicketStatusRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeStatus(
                        organizationId, ticketId, updateTicketStatusRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code messages} operations.
         *
         * @return the operations
         */
        public SupportTicketsMessagesAsync.WithRawResponse messages() {
            return SupportTicketsAsync.this.messages.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SupportTicketResponse>>> list(
                final UUID organizationId) {
            return list(organizationId, SupportTicketsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SupportTicketResponse>>> list(
                final UUID organizationId, final SupportTicketsListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SupportTicketResponse>>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, SupportTicketsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SupportTicketResponse>>> list(
                final UUID organizationId,
                final SupportTicketsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createSupportTicketRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SupportTicketResponse>> create(
                final UUID organizationId,
                final CreateSupportTicketRequest createSupportTicketRequest) {
            return create(organizationId, createSupportTicketRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createSupportTicketRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SupportTicketResponse>> create(
                final UUID organizationId,
                final CreateSupportTicketRequest createSupportTicketRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(organizationId, createSupportTicketRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SupportTicketResponse>> retrieve(
                final UUID organizationId, final UUID ticketId) {
            return retrieve(organizationId, ticketId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SupportTicketResponse>> retrieve(
                final UUID organizationId,
                final UUID ticketId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, ticketId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SupportTicketEventResponse>>> listEvents(
                final UUID organizationId, final UUID ticketId) {
            return listEvents(organizationId, ticketId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SupportTicketEventResponse>>> listEvents(
                final UUID organizationId,
                final UUID ticketId,
                final RequestOptions requestOptions) {
            return sync.exchangeListEvents(organizationId, ticketId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/status}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @param updateTicketStatusRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SupportTicketResponse>> status(
                final UUID organizationId,
                final UUID ticketId,
                final UpdateTicketStatusRequest updateTicketStatusRequest) {
            return status(
                    organizationId, ticketId, updateTicketStatusRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/status}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @param updateTicketStatusRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SupportTicketResponse>> status(
                final UUID organizationId,
                final UUID ticketId,
                final UpdateTicketStatusRequest updateTicketStatusRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeStatus(
                            organizationId, ticketId, updateTicketStatusRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
