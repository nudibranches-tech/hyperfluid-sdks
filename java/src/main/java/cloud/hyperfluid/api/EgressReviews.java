// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AcceptEgressItemRequest;
import cloud.hyperfluid.models.EgressItemDto;
import cloud.hyperfluid.models.EgressReviewItemDto;
import cloud.hyperfluid.models.EscalateEgressItemRequest;
import cloud.hyperfluid.models.RefuseEgressItemRequest;
import cloud.hyperfluid.models.ReviewStatusFilterDto;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code egress.reviews} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class EgressReviews {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public EgressReviews(HyperfluidHttpClient client) {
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
     * The items of the organization's environments in a review state (<code>proposed</code> by
     * default: waiting for the organization's reviewers).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<EgressReviewItemDto> list(final UUID organizationId) {
        return list(organizationId, EgressReviewsListOptions.none(), RequestOptions.none());
    }

    /**
     * The items of the organization's environments in a review state (<code>proposed</code> by
     * default: waiting for the organization's reviewers).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<EgressReviewItemDto> list(
            final UUID organizationId, final EgressReviewsListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * The items of the organization's environments in a review state (<code>proposed</code> by
     * default: waiting for the organization's reviewers).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<EgressReviewItemDto> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, EgressReviewsListOptions.none(), requestOptions);
    }

    /**
     * The items of the organization's environments in a review state (<code>proposed</code> by
     * default: waiting for the organization's reviewers).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<EgressReviewItemDto> list(
            final UUID organizationId,
            final EgressReviewsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<EgressReviewItemDto>> exchangeList(
            final UUID organizationId,
            final EgressReviewsListOptions options,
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
                        .addPathSegments("egress/reviews");
        ReviewStatusFilterDto value1 = options.status().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("status", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<EgressReviewItemDto>>() {});
    }

    /**
     * Accept an item the platform offers: an entry is appended to the organization's list (the
     * item's rule, or with <code>as_reference</code> the platform rule that covers it), and the
     * decision recorded.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param itemKey the {@code item_key} path parameter
     * @param acceptEgressItemRequest the request body
     * @return the response body
     */
    public EgressItemDto accept(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final String itemKey,
            final AcceptEgressItemRequest acceptEgressItemRequest) {
        return accept(
                organizationId,
                harborId,
                listName,
                itemKey,
                acceptEgressItemRequest,
                RequestOptions.none());
    }

    /**
     * Accept an item the platform offers: an entry is appended to the organization's list (the
     * item's rule, or with <code>as_reference</code> the platform rule that covers it), and the
     * decision recorded.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param itemKey the {@code item_key} path parameter
     * @param acceptEgressItemRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EgressItemDto accept(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final String itemKey,
            final AcceptEgressItemRequest acceptEgressItemRequest,
            final RequestOptions requestOptions) {
        return exchangeAccept(
                        organizationId,
                        harborId,
                        listName,
                        itemKey,
                        acceptEgressItemRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<EgressItemDto> exchangeAccept(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final String itemKey,
            final AcceptEgressItemRequest acceptEgressItemRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(listName, "list_name");
        Objects.requireNonNull(itemKey, "item_key");
        Objects.requireNonNull(acceptEgressItemRequest, "body");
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
                        .addPathSegments("egress/reviews")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegment(Utils.pathSegment("list_name", listName))
                        .addPathSegment(Utils.pathSegment("item_key", itemKey))
                        .addPathSegments("accept")
                        .build();
        return client.call("POST", url)
                .json(acceptEgressItemRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(EgressItemDto.class);
    }

    /**
     * Escalate an item the platform does not offer to the cockpit.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param itemKey the {@code item_key} path parameter
     * @param escalateEgressItemRequest the request body
     * @return the response body
     */
    public EgressItemDto escalate(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final String itemKey,
            final EscalateEgressItemRequest escalateEgressItemRequest) {
        return escalate(
                organizationId,
                harborId,
                listName,
                itemKey,
                escalateEgressItemRequest,
                RequestOptions.none());
    }

    /**
     * Escalate an item the platform does not offer to the cockpit.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param itemKey the {@code item_key} path parameter
     * @param escalateEgressItemRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EgressItemDto escalate(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final String itemKey,
            final EscalateEgressItemRequest escalateEgressItemRequest,
            final RequestOptions requestOptions) {
        return exchangeEscalate(
                        organizationId,
                        harborId,
                        listName,
                        itemKey,
                        escalateEgressItemRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<EgressItemDto> exchangeEscalate(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final String itemKey,
            final EscalateEgressItemRequest escalateEgressItemRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(listName, "list_name");
        Objects.requireNonNull(itemKey, "item_key");
        Objects.requireNonNull(escalateEgressItemRequest, "body");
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
                        .addPathSegments("egress/reviews")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegment(Utils.pathSegment("list_name", listName))
                        .addPathSegment(Utils.pathSegment("item_key", itemKey))
                        .addPathSegments("escalate")
                        .build();
        return client.call("POST", url)
                .json(escalateEgressItemRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(EgressItemDto.class);
    }

    /**
     * Refuse an item, with a comment the list's managers read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param itemKey the {@code item_key} path parameter
     * @param refuseEgressItemRequest the request body
     * @return the response body
     */
    public EgressItemDto refuse(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final String itemKey,
            final RefuseEgressItemRequest refuseEgressItemRequest) {
        return refuse(
                organizationId,
                harborId,
                listName,
                itemKey,
                refuseEgressItemRequest,
                RequestOptions.none());
    }

    /**
     * Refuse an item, with a comment the list's managers read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param itemKey the {@code item_key} path parameter
     * @param refuseEgressItemRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EgressItemDto refuse(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final String itemKey,
            final RefuseEgressItemRequest refuseEgressItemRequest,
            final RequestOptions requestOptions) {
        return exchangeRefuse(
                        organizationId,
                        harborId,
                        listName,
                        itemKey,
                        refuseEgressItemRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<EgressItemDto> exchangeRefuse(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final String itemKey,
            final RefuseEgressItemRequest refuseEgressItemRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(listName, "list_name");
        Objects.requireNonNull(itemKey, "item_key");
        Objects.requireNonNull(refuseEgressItemRequest, "body");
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
                        .addPathSegments("egress/reviews")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegment(Utils.pathSegment("list_name", listName))
                        .addPathSegment(Utils.pathSegment("item_key", itemKey))
                        .addPathSegments("refuse")
                        .build();
        return client.call("POST", url)
                .json(refuseEgressItemRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(EgressItemDto.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The items of the organization's environments in a review state (<code>proposed</code> by
         * default: waiting for the organization's reviewers).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<EgressReviewItemDto>> list(final UUID organizationId) {
            return list(organizationId, EgressReviewsListOptions.none(), RequestOptions.none());
        }

        /**
         * The items of the organization's environments in a review state (<code>proposed</code> by
         * default: waiting for the organization's reviewers).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<EgressReviewItemDto>> list(
                final UUID organizationId, final EgressReviewsListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * The items of the organization's environments in a review state (<code>proposed</code> by
         * default: waiting for the organization's reviewers).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<EgressReviewItemDto>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, EgressReviewsListOptions.none(), requestOptions);
        }

        /**
         * The items of the organization's environments in a review state (<code>proposed</code> by
         * default: waiting for the organization's reviewers).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<EgressReviewItemDto>> list(
                final UUID organizationId,
                final EgressReviewsListOptions options,
                final RequestOptions requestOptions) {
            return EgressReviews.this
                    .exchangeList(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Accept an item the platform offers: an entry is appended to the organization's list (the
         * item's rule, or with <code>as_reference</code> the platform rule that covers it), and the
         * decision recorded.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param itemKey the {@code item_key} path parameter
         * @param acceptEgressItemRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<EgressItemDto> accept(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final String itemKey,
                final AcceptEgressItemRequest acceptEgressItemRequest) {
            return accept(
                    organizationId,
                    harborId,
                    listName,
                    itemKey,
                    acceptEgressItemRequest,
                    RequestOptions.none());
        }

        /**
         * Accept an item the platform offers: an entry is appended to the organization's list (the
         * item's rule, or with <code>as_reference</code> the platform rule that covers it), and the
         * decision recorded.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param itemKey the {@code item_key} path parameter
         * @param acceptEgressItemRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EgressItemDto> accept(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final String itemKey,
                final AcceptEgressItemRequest acceptEgressItemRequest,
                final RequestOptions requestOptions) {
            return EgressReviews.this
                    .exchangeAccept(
                            organizationId,
                            harborId,
                            listName,
                            itemKey,
                            acceptEgressItemRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * Escalate an item the platform does not offer to the cockpit.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param itemKey the {@code item_key} path parameter
         * @param escalateEgressItemRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<EgressItemDto> escalate(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final String itemKey,
                final EscalateEgressItemRequest escalateEgressItemRequest) {
            return escalate(
                    organizationId,
                    harborId,
                    listName,
                    itemKey,
                    escalateEgressItemRequest,
                    RequestOptions.none());
        }

        /**
         * Escalate an item the platform does not offer to the cockpit.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param itemKey the {@code item_key} path parameter
         * @param escalateEgressItemRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EgressItemDto> escalate(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final String itemKey,
                final EscalateEgressItemRequest escalateEgressItemRequest,
                final RequestOptions requestOptions) {
            return EgressReviews.this
                    .exchangeEscalate(
                            organizationId,
                            harborId,
                            listName,
                            itemKey,
                            escalateEgressItemRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * Refuse an item, with a comment the list's managers read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param itemKey the {@code item_key} path parameter
         * @param refuseEgressItemRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<EgressItemDto> refuse(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final String itemKey,
                final RefuseEgressItemRequest refuseEgressItemRequest) {
            return refuse(
                    organizationId,
                    harborId,
                    listName,
                    itemKey,
                    refuseEgressItemRequest,
                    RequestOptions.none());
        }

        /**
         * Refuse an item, with a comment the list's managers read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param itemKey the {@code item_key} path parameter
         * @param refuseEgressItemRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EgressItemDto> refuse(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final String itemKey,
                final RefuseEgressItemRequest refuseEgressItemRequest,
                final RequestOptions requestOptions) {
            return EgressReviews.this
                    .exchangeRefuse(
                            organizationId,
                            harborId,
                            listName,
                            itemKey,
                            refuseEgressItemRequest,
                            requestOptions)
                    .sendRaw();
        }
    }
}
