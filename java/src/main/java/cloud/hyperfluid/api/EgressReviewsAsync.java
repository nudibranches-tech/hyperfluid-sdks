// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AcceptEgressItemRequest;
import cloud.hyperfluid.models.EgressItemDto;
import cloud.hyperfluid.models.EgressReviewItemDto;
import cloud.hyperfluid.models.EscalateEgressItemRequest;
import cloud.hyperfluid.models.RefuseEgressItemRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code egress.reviews} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class EgressReviewsAsync {
    private final EgressReviews sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public EgressReviewsAsync(EgressReviews sync) {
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
     * The items of the organization's environments in a review state (<code>proposed</code> by
     * default: waiting for the organization's reviewers).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<EgressReviewItemDto>> list(final UUID organizationId) {
        return list(organizationId, EgressReviewsListOptions.none(), RequestOptions.none());
    }

    /**
     * The items of the organization's environments in a review state (<code>proposed</code> by
     * default: waiting for the organization's reviewers).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<EgressReviewItemDto>> list(
            final UUID organizationId, final EgressReviewsListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * The items of the organization's environments in a review state (<code>proposed</code> by
     * default: waiting for the organization's reviewers).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<EgressReviewItemDto>> list(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<EgressReviewItemDto>> list(
            final UUID organizationId,
            final EgressReviewsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, options, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<EgressItemDto> accept(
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
     * @return the response body, once received
     */
    public CompletableFuture<EgressItemDto> accept(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final String itemKey,
            final AcceptEgressItemRequest acceptEgressItemRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeAccept(
                        organizationId,
                        harborId,
                        listName,
                        itemKey,
                        acceptEgressItemRequest,
                        requestOptions)
                .sendAsync();
    }

    /**
     * Escalate an item the platform does not offer to the cockpit.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param itemKey the {@code item_key} path parameter
     * @param escalateEgressItemRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<EgressItemDto> escalate(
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
     * @return the response body, once received
     */
    public CompletableFuture<EgressItemDto> escalate(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final String itemKey,
            final EscalateEgressItemRequest escalateEgressItemRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeEscalate(
                        organizationId,
                        harborId,
                        listName,
                        itemKey,
                        escalateEgressItemRequest,
                        requestOptions)
                .sendAsync();
    }

    /**
     * Refuse an item, with a comment the list's managers read.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param listName the {@code list_name} path parameter
     * @param itemKey the {@code item_key} path parameter
     * @param refuseEgressItemRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<EgressItemDto> refuse(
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
     * @return the response body, once received
     */
    public CompletableFuture<EgressItemDto> refuse(
            final UUID organizationId,
            final UUID harborId,
            final String listName,
            final String itemKey,
            final RefuseEgressItemRequest refuseEgressItemRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeRefuse(
                        organizationId,
                        harborId,
                        listName,
                        itemKey,
                        refuseEgressItemRequest,
                        requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The items of the organization's environments in a review state (<code>proposed</code> by
         * default: waiting for the organization's reviewers).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<EgressReviewItemDto>>> list(
                final UUID organizationId) {
            return list(organizationId, EgressReviewsListOptions.none(), RequestOptions.none());
        }

        /**
         * The items of the organization's environments in a review state (<code>proposed</code> by
         * default: waiting for the organization's reviewers).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<EgressReviewItemDto>>> list(
                final UUID organizationId, final EgressReviewsListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * The items of the organization's environments in a review state (<code>proposed</code> by
         * default: waiting for the organization's reviewers).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<EgressReviewItemDto>>> list(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<EgressReviewItemDto>>> list(
                final UUID organizationId,
                final EgressReviewsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, options, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressItemDto>> accept(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressItemDto>> accept(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final String itemKey,
                final AcceptEgressItemRequest acceptEgressItemRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeAccept(
                            organizationId,
                            harborId,
                            listName,
                            itemKey,
                            acceptEgressItemRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * Escalate an item the platform does not offer to the cockpit.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param itemKey the {@code item_key} path parameter
         * @param escalateEgressItemRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressItemDto>> escalate(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressItemDto>> escalate(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final String itemKey,
                final EscalateEgressItemRequest escalateEgressItemRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeEscalate(
                            organizationId,
                            harborId,
                            listName,
                            itemKey,
                            escalateEgressItemRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * Refuse an item, with a comment the list's managers read.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param listName the {@code list_name} path parameter
         * @param itemKey the {@code item_key} path parameter
         * @param refuseEgressItemRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressItemDto>> refuse(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressItemDto>> refuse(
                final UUID organizationId,
                final UUID harborId,
                final String listName,
                final String itemKey,
                final RefuseEgressItemRequest refuseEgressItemRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeRefuse(
                            organizationId,
                            harborId,
                            listName,
                            itemKey,
                            refuseEgressItemRequest,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
