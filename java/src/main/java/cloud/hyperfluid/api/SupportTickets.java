// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateSupportTicketRequest;
import cloud.hyperfluid.models.SupportTicketEventResponse;
import cloud.hyperfluid.models.SupportTicketResponse;
import cloud.hyperfluid.models.TicketStatus;
import cloud.hyperfluid.models.UpdateTicketStatusRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code support.tickets} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class SupportTickets {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final SupportTicketsMessages messages;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SupportTickets(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.messages = new SupportTicketsMessages(client);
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
    public SupportTicketsMessages messages() {
        return messages;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<SupportTicketResponse> list(final UUID organizationId) {
        return list(organizationId, SupportTicketsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<SupportTicketResponse> list(
            final UUID organizationId, final SupportTicketsListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<SupportTicketResponse> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, SupportTicketsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<SupportTicketResponse> list(
            final UUID organizationId,
            final SupportTicketsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<SupportTicketResponse>> exchangeList(
            final UUID organizationId,
            final SupportTicketsListOptions options,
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
    public SupportTicketResponse create(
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
     * @return the response body
     */
    public SupportTicketResponse create(
            final UUID organizationId,
            final CreateSupportTicketRequest createSupportTicketRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, createSupportTicketRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SupportTicketResponse> exchangeCreate(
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
    public SupportTicketResponse retrieve(final UUID organizationId, final UUID ticketId) {
        return retrieve(organizationId, ticketId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SupportTicketResponse retrieve(
            final UUID organizationId, final UUID ticketId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, ticketId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SupportTicketResponse> exchangeRetrieve(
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
    public List<SupportTicketEventResponse> listEvents(
            final UUID organizationId, final UUID ticketId) {
        return listEvents(organizationId, ticketId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<SupportTicketEventResponse> listEvents(
            final UUID organizationId, final UUID ticketId, final RequestOptions requestOptions) {
        return exchangeListEvents(organizationId, ticketId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<SupportTicketEventResponse>> exchangeListEvents(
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
     * {@code POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/status}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ticketId the {@code ticket_id} path parameter
     * @param updateTicketStatusRequest the request body
     * @return the response body
     */
    public SupportTicketResponse status(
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
     * @return the response body
     */
    public SupportTicketResponse status(
            final UUID organizationId,
            final UUID ticketId,
            final UpdateTicketStatusRequest updateTicketStatusRequest,
            final RequestOptions requestOptions) {
        return exchangeStatus(organizationId, ticketId, updateTicketStatusRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SupportTicketResponse> exchangeStatus(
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
         * The {@code messages} operations.
         *
         * @return the operations
         */
        public SupportTicketsMessages.WithRawResponse messages() {
            return SupportTickets.this.messages.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<SupportTicketResponse>> list(final UUID organizationId) {
            return list(organizationId, SupportTicketsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<SupportTicketResponse>> list(
                final UUID organizationId, final SupportTicketsListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<SupportTicketResponse>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, SupportTicketsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<SupportTicketResponse>> list(
                final UUID organizationId,
                final SupportTicketsListOptions options,
                final RequestOptions requestOptions) {
            return SupportTickets.this
                    .exchangeList(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/support/tickets}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createSupportTicketRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SupportTicketResponse> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<SupportTicketResponse> create(
                final UUID organizationId,
                final CreateSupportTicketRequest createSupportTicketRequest,
                final RequestOptions requestOptions) {
            return SupportTickets.this
                    .exchangeCreate(organizationId, createSupportTicketRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<SupportTicketResponse> retrieve(
                final UUID organizationId, final UUID ticketId) {
            return retrieve(organizationId, ticketId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SupportTicketResponse> retrieve(
                final UUID organizationId,
                final UUID ticketId,
                final RequestOptions requestOptions) {
            return SupportTickets.this
                    .exchangeRetrieve(organizationId, ticketId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<SupportTicketEventResponse>> listEvents(
                final UUID organizationId, final UUID ticketId) {
            return listEvents(organizationId, ticketId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ticketId the {@code ticket_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<SupportTicketEventResponse>> listEvents(
                final UUID organizationId,
                final UUID ticketId,
                final RequestOptions requestOptions) {
            return SupportTickets.this
                    .exchangeListEvents(organizationId, ticketId, requestOptions)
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
        public ApiResponse<SupportTicketResponse> status(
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
         * @return the status, headers and body
         */
        public ApiResponse<SupportTicketResponse> status(
                final UUID organizationId,
                final UUID ticketId,
                final UpdateTicketStatusRequest updateTicketStatusRequest,
                final RequestOptions requestOptions) {
            return SupportTickets.this
                    .exchangeStatus(
                            organizationId, ticketId, updateTicketStatusRequest, requestOptions)
                    .sendRaw();
        }
    }
}
