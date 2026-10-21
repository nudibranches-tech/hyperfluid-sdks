// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateSupportMessageRequest;
import cloud.hyperfluid.models.SupportTicketMessageResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code support.tickets.messages} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SupportTicketsMessagesAsync {
    private final SupportTicketsMessages sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SupportTicketsMessagesAsync(SupportTicketsMessages sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<SupportTicketMessageResponse>> list(
            final UUID organizationId, final UUID ticketId) {
        return list(organizationId, ticketId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<SupportTicketMessageResponse>> list(
            final UUID organizationId, final UUID ticketId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, ticketId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param createSupportMessageRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SupportTicketMessageResponse> create(
            final UUID organizationId,
            final UUID ticketId,
            final CreateSupportMessageRequest createSupportMessageRequest) {
        return create(organizationId, ticketId, createSupportMessageRequest, RequestOptions.none());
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
    public CompletableFuture<SupportTicketMessageResponse> create(
            final UUID organizationId,
            final UUID ticketId,
            final CreateSupportMessageRequest createSupportMessageRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, ticketId, createSupportMessageRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SupportTicketMessageResponse>>> list(
                final UUID organizationId, final UUID ticketId) {
            return list(organizationId, ticketId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SupportTicketMessageResponse>>> list(
                final UUID organizationId,
                final UUID ticketId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, ticketId, requestOptions).sendRawAsync();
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
        public CompletableFuture<ApiResponse<SupportTicketMessageResponse>> create(
                final UUID organizationId,
                final UUID ticketId,
                final CreateSupportMessageRequest createSupportMessageRequest) {
            return create(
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
        public CompletableFuture<ApiResponse<SupportTicketMessageResponse>> create(
                final UUID organizationId,
                final UUID ticketId,
                final CreateSupportMessageRequest createSupportMessageRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, ticketId, createSupportMessageRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
