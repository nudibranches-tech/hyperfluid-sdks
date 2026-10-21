// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateSupportMessageRequest;
import cloud.hyperfluid.models.SupportTicketMessageResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code support.tickets.messages} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class SupportTicketsMessages {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SupportTicketsMessages(HyperfluidHttpClient client) {
        this.client = client;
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
     * @return the response body
     */
    public List<SupportTicketMessageResponse> list(final UUID organizationId, final UUID ticketId) {
        return list(organizationId, ticketId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<SupportTicketMessageResponse> list(
            final UUID organizationId, final UUID ticketId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, ticketId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<SupportTicketMessageResponse>> exchangeList(
            final UUID organizationId, final UUID ticketId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(ticketId, "ticket_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("support/tickets")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "ticket_id",
                                        Utils.encodePathParam(
                                                "ticket_id", ticketId, "simple", false)))
                        .addPathSegments("messages")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<SupportTicketMessageResponse>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param createSupportMessageRequest the request body
     * @return the response body
     */
    public SupportTicketMessageResponse create(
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
     * @return the response body
     */
    public SupportTicketMessageResponse create(
            final UUID organizationId,
            final UUID ticketId,
            final CreateSupportMessageRequest createSupportMessageRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, ticketId, createSupportMessageRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SupportTicketMessageResponse> exchangeCreate(
            final UUID organizationId,
            final UUID ticketId,
            final CreateSupportMessageRequest createSupportMessageRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(ticketId, "ticket_id");
        Objects.requireNonNull(createSupportMessageRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("support/tickets")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "ticket_id",
                                        Utils.encodePathParam(
                                                "ticket_id", ticketId, "simple", false)))
                        .addPathSegments("messages")
                        .build();
        return client.call("POST", url)
                .json(createSupportMessageRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(SupportTicketMessageResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<SupportTicketMessageResponse>> list(
                final UUID organizationId, final UUID ticketId) {
            return list(organizationId, ticketId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<SupportTicketMessageResponse>> list(
                final UUID organizationId,
                final UUID ticketId,
                final RequestOptions requestOptions) {
            return SupportTicketsMessages.this
                    .exchangeList(organizationId, ticketId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @param createSupportMessageRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SupportTicketMessageResponse> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<SupportTicketMessageResponse> create(
                final UUID organizationId,
                final UUID ticketId,
                final CreateSupportMessageRequest createSupportMessageRequest,
                final RequestOptions requestOptions) {
            return SupportTicketsMessages.this
                    .exchangeCreate(
                            organizationId, ticketId, createSupportMessageRequest, requestOptions)
                    .sendRaw();
        }
    }
}
