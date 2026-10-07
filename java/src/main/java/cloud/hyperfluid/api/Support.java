// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateSupportMessageRequest;
import cloud.hyperfluid.models.CreateSupportTicketRequest;
import cloud.hyperfluid.models.SupportTicketEventResponse;
import cloud.hyperfluid.models.SupportTicketMessageResponse;
import cloud.hyperfluid.models.SupportTicketResponse;
import cloud.hyperfluid.models.TicketStatus;
import cloud.hyperfluid.models.UpdateTicketStatusRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code support} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Support {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Support(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<SupportTicketResponse> listTickets(final UUID organizationId) {
        return listTickets(organizationId, SupportListTicketsOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<SupportTicketResponse> listTickets(
            final UUID organizationId, final SupportListTicketsOptions options) {
        return listTickets(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<SupportTicketResponse> listTickets(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listTickets(organizationId, SupportListTicketsOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<SupportTicketResponse> listTickets(
            final UUID organizationId,
            final SupportListTicketsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListTickets(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<SupportTicketResponse>> exchangeListTickets(
            final UUID organizationId,
            final SupportListTicketsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("support/tickets");
        TicketStatus value1 = options.status().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("status", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<SupportTicketResponse>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createSupportTicketRequest the request body
     * @return the response body
     */
    public SupportTicketResponse createTicket(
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
     * @return the response body
     */
    public SupportTicketResponse createTicket(
            final UUID organizationId,
            final CreateSupportTicketRequest createSupportTicketRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateTicket(organizationId, createSupportTicketRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SupportTicketResponse> exchangeCreateTicket(
            final UUID organizationId,
            final CreateSupportTicketRequest createSupportTicketRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createSupportTicketRequest, "body");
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
                        .build();
        return client.call("POST", url)
                .json(createSupportTicketRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(SupportTicketResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @return the response body
     */
    public SupportTicketResponse retrieveTicket(final UUID organizationId, final UUID ticketId) {
        return retrieveTicket(organizationId, ticketId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SupportTicketResponse retrieveTicket(
            final UUID organizationId, final UUID ticketId, final RequestOptions requestOptions) {
        return exchangeRetrieveTicket(organizationId, ticketId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SupportTicketResponse> exchangeRetrieveTicket(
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
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(SupportTicketResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @return the response body
     */
    public List<SupportTicketEventResponse> listTicketEvents(
            final UUID organizationId, final UUID ticketId) {
        return listTicketEvents(organizationId, ticketId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<SupportTicketEventResponse> listTicketEvents(
            final UUID organizationId, final UUID ticketId, final RequestOptions requestOptions) {
        return exchangeListTicketEvents(organizationId, ticketId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<SupportTicketEventResponse>> exchangeListTicketEvents(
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
                        .addPathSegments("events")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<SupportTicketEventResponse>>() {});
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @return the response body
     */
    public List<SupportTicketMessageResponse> listTicketMessages(
            final UUID organizationId, final UUID ticketId) {
        return listTicketMessages(organizationId, ticketId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<SupportTicketMessageResponse> listTicketMessages(
            final UUID organizationId, final UUID ticketId, final RequestOptions requestOptions) {
        return exchangeListTicketMessages(organizationId, ticketId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<SupportTicketMessageResponse>> exchangeListTicketMessages(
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
    public SupportTicketMessageResponse createTicketMessage(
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
     * @return the response body
     */
    public SupportTicketMessageResponse createTicketMessage(
            final UUID organizationId,
            final UUID ticketId,
            final CreateSupportMessageRequest createSupportMessageRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateTicketMessage(
                        organizationId, ticketId, createSupportMessageRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SupportTicketMessageResponse> exchangeCreateTicketMessage(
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

    /**
     * {@code POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/status}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param updateTicketStatusRequest the request body
     * @return the response body
     */
    public SupportTicketResponse statusTicket(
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
     * @return the response body
     */
    public SupportTicketResponse statusTicket(
            final UUID organizationId,
            final UUID ticketId,
            final UpdateTicketStatusRequest updateTicketStatusRequest,
            final RequestOptions requestOptions) {
        return exchangeStatusTicket(
                        organizationId, ticketId, updateTicketStatusRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SupportTicketResponse> exchangeStatusTicket(
            final UUID organizationId,
            final UUID ticketId,
            final UpdateTicketStatusRequest updateTicketStatusRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(ticketId, "ticket_id");
        Objects.requireNonNull(updateTicketStatusRequest, "body");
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
                        .addPathSegments("status")
                        .build();
        return client.call("POST", url)
                .json(updateTicketStatusRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(SupportTicketResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<SupportTicketResponse>> listTickets(final UUID organizationId) {
            return listTickets(
                    organizationId, SupportListTicketsOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<SupportTicketResponse>> listTickets(
                final UUID organizationId, final SupportListTicketsOptions options) {
            return listTickets(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<SupportTicketResponse>> listTickets(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listTickets(organizationId, SupportListTicketsOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<SupportTicketResponse>> listTickets(
                final UUID organizationId,
                final SupportListTicketsOptions options,
                final RequestOptions requestOptions) {
            return Support.this
                    .exchangeListTickets(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createSupportTicketRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SupportTicketResponse> createTicket(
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
         * @return the status, headers and body
         */
        public ApiResponse<SupportTicketResponse> createTicket(
                final UUID organizationId,
                final CreateSupportTicketRequest createSupportTicketRequest,
                final RequestOptions requestOptions) {
            return Support.this
                    .exchangeCreateTicket(
                            organizationId, createSupportTicketRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<SupportTicketResponse> retrieveTicket(
                final UUID organizationId, final UUID ticketId) {
            return retrieveTicket(organizationId, ticketId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SupportTicketResponse> retrieveTicket(
                final UUID organizationId,
                final UUID ticketId,
                final RequestOptions requestOptions) {
            return Support.this
                    .exchangeRetrieveTicket(organizationId, ticketId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<SupportTicketEventResponse>> listTicketEvents(
                final UUID organizationId, final UUID ticketId) {
            return listTicketEvents(organizationId, ticketId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<SupportTicketEventResponse>> listTicketEvents(
                final UUID organizationId,
                final UUID ticketId,
                final RequestOptions requestOptions) {
            return Support.this
                    .exchangeListTicketEvents(organizationId, ticketId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<SupportTicketMessageResponse>> listTicketMessages(
                final UUID organizationId, final UUID ticketId) {
            return listTicketMessages(organizationId, ticketId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<SupportTicketMessageResponse>> listTicketMessages(
                final UUID organizationId,
                final UUID ticketId,
                final RequestOptions requestOptions) {
            return Support.this
                    .exchangeListTicketMessages(organizationId, ticketId, requestOptions)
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
        public ApiResponse<SupportTicketMessageResponse> createTicketMessage(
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
         * @return the status, headers and body
         */
        public ApiResponse<SupportTicketMessageResponse> createTicketMessage(
                final UUID organizationId,
                final UUID ticketId,
                final CreateSupportMessageRequest createSupportMessageRequest,
                final RequestOptions requestOptions) {
            return Support.this
                    .exchangeCreateTicketMessage(
                            organizationId, ticketId, createSupportMessageRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/status}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @param updateTicketStatusRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SupportTicketResponse> statusTicket(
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
         * @return the status, headers and body
         */
        public ApiResponse<SupportTicketResponse> statusTicket(
                final UUID organizationId,
                final UUID ticketId,
                final UpdateTicketStatusRequest updateTicketStatusRequest,
                final RequestOptions requestOptions) {
            return Support.this
                    .exchangeStatusTicket(
                            organizationId, ticketId, updateTicketStatusRequest, requestOptions)
                    .sendRaw();
        }
    }
}
