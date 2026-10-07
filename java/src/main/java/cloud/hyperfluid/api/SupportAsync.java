// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateSupportMessageRequest;
import cloud.hyperfluid.models.CreateSupportTicketRequest;
import cloud.hyperfluid.models.SupportTicketEventResponse;
import cloud.hyperfluid.models.SupportTicketMessageResponse;
import cloud.hyperfluid.models.SupportTicketResponse;
import cloud.hyperfluid.models.UpdateTicketStatusRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code support} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SupportAsync {
    private final Support sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SupportAsync(Support sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();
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
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<SupportTicketResponse>> listTickets(final UUID organizationId) {
        return listTickets(organizationId, SupportListTicketsOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<SupportTicketResponse>> listTickets(
            final UUID organizationId, final SupportListTicketsOptions options) {
        return listTickets(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<SupportTicketResponse>> listTickets(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listTickets(organizationId, SupportListTicketsOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<SupportTicketResponse>> listTickets(
            final UUID organizationId,
            final SupportListTicketsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListTickets(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createSupportTicketRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SupportTicketResponse> createTicket(
            final UUID organizationId,
            final CreateSupportTicketRequest createSupportTicketRequest) {
        return createTicket(organizationId, createSupportTicketRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createSupportTicketRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SupportTicketResponse> createTicket(
            final UUID organizationId,
            final CreateSupportTicketRequest createSupportTicketRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateTicket(organizationId, createSupportTicketRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SupportTicketResponse> retrieveTicket(
            final UUID organizationId, final UUID ticketId) {
        return retrieveTicket(organizationId, ticketId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SupportTicketResponse> retrieveTicket(
            final UUID organizationId, final UUID ticketId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveTicket(organizationId, ticketId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<SupportTicketEventResponse>> listTicketEvents(
            final UUID organizationId, final UUID ticketId) {
        return listTicketEvents(organizationId, ticketId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<SupportTicketEventResponse>> listTicketEvents(
            final UUID organizationId, final UUID ticketId, final RequestOptions requestOptions) {
        return sync.exchangeListTicketEvents(organizationId, ticketId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<SupportTicketMessageResponse>> listTicketMessages(
            final UUID organizationId, final UUID ticketId) {
        return listTicketMessages(organizationId, ticketId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<SupportTicketMessageResponse>> listTicketMessages(
            final UUID organizationId, final UUID ticketId, final RequestOptions requestOptions) {
        return sync.exchangeListTicketMessages(organizationId, ticketId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param createSupportMessageRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SupportTicketMessageResponse> createTicketMessage(
            final UUID organizationId,
            final UUID ticketId,
            final CreateSupportMessageRequest createSupportMessageRequest) {
        return createTicketMessage(
                organizationId, ticketId, createSupportMessageRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param createSupportMessageRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SupportTicketMessageResponse> createTicketMessage(
            final UUID organizationId,
            final UUID ticketId,
            final CreateSupportMessageRequest createSupportMessageRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateTicketMessage(
                        organizationId, ticketId, createSupportMessageRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/status}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param updateTicketStatusRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SupportTicketResponse> statusTicket(
            final UUID organizationId,
            final UUID ticketId,
            final UpdateTicketStatusRequest updateTicketStatusRequest) {
        return statusTicket(
                organizationId, ticketId, updateTicketStatusRequest, RequestOptions.none());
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
    public CompletableFuture<SupportTicketResponse> statusTicket(
            final UUID organizationId,
            final UUID ticketId,
            final UpdateTicketStatusRequest updateTicketStatusRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeStatusTicket(
                        organizationId, ticketId, updateTicketStatusRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SupportTicketResponse>>> listTickets(
                final UUID organizationId) {
            return listTickets(
                    organizationId, SupportListTicketsOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SupportTicketResponse>>> listTickets(
                final UUID organizationId, final SupportListTicketsOptions options) {
            return listTickets(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SupportTicketResponse>>> listTickets(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listTickets(organizationId, SupportListTicketsOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SupportTicketResponse>>> listTickets(
                final UUID organizationId,
                final SupportListTicketsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListTickets(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createSupportTicketRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SupportTicketResponse>> createTicket(
                final UUID organizationId,
                final CreateSupportTicketRequest createSupportTicketRequest) {
            return createTicket(organizationId, createSupportTicketRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createSupportTicketRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SupportTicketResponse>> createTicket(
                final UUID organizationId,
                final CreateSupportTicketRequest createSupportTicketRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateTicket(
                            organizationId, createSupportTicketRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SupportTicketResponse>> retrieveTicket(
                final UUID organizationId, final UUID ticketId) {
            return retrieveTicket(organizationId, ticketId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SupportTicketResponse>> retrieveTicket(
                final UUID organizationId,
                final UUID ticketId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveTicket(organizationId, ticketId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SupportTicketEventResponse>>> listTicketEvents(
                final UUID organizationId, final UUID ticketId) {
            return listTicketEvents(organizationId, ticketId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SupportTicketEventResponse>>> listTicketEvents(
                final UUID organizationId,
                final UUID ticketId,
                final RequestOptions requestOptions) {
            return sync.exchangeListTicketEvents(organizationId, ticketId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SupportTicketMessageResponse>>>
                listTicketMessages(final UUID organizationId, final UUID ticketId) {
            return listTicketMessages(organizationId, ticketId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SupportTicketMessageResponse>>>
                listTicketMessages(
                        final UUID organizationId,
                        final UUID ticketId,
                        final RequestOptions requestOptions) {
            return sync.exchangeListTicketMessages(organizationId, ticketId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @param createSupportMessageRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SupportTicketMessageResponse>> createTicketMessage(
                final UUID organizationId,
                final UUID ticketId,
                final CreateSupportMessageRequest createSupportMessageRequest) {
            return createTicketMessage(
                    organizationId, ticketId, createSupportMessageRequest, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @param createSupportMessageRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SupportTicketMessageResponse>> createTicketMessage(
                final UUID organizationId,
                final UUID ticketId,
                final CreateSupportMessageRequest createSupportMessageRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateTicketMessage(
                            organizationId, ticketId, createSupportMessageRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/status}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @param updateTicketStatusRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SupportTicketResponse>> statusTicket(
                final UUID organizationId,
                final UUID ticketId,
                final UpdateTicketStatusRequest updateTicketStatusRequest) {
            return statusTicket(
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
        public CompletableFuture<ApiResponse<SupportTicketResponse>> statusTicket(
                final UUID organizationId,
                final UUID ticketId,
                final UpdateTicketStatusRequest updateTicketStatusRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeStatusTicket(
                            organizationId, ticketId, updateTicketStatusRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
