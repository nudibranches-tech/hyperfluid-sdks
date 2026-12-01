// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AccessRequestListResponse;
import cloud.hyperfluid.models.AccessRequestResponse;
import cloud.hyperfluid.models.CreateAccessRequestBody;
import cloud.hyperfluid.models.DecideAccessRequestBody;
import cloud.hyperfluid.models.RejectAccessRequestBody;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code access_requests.requests} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AccessRequestsRequestsAsync {
    private final AccessRequestsRequests sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AccessRequestsRequestsAsync(AccessRequestsRequests sync) {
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
     * Opens an access request.
     *
     * <p>A request for a permission or a role, optionally limited in scope and in time, for a
     * product, for a higher limit, or for a change of an approval rule. A product or a limit is
     * endorsed by the organization's admins, then decided by the platform team. The caller can only
     * ask for themselves. When an equal request is already open it is returned instead, with <code>
     * folded</code> set and status 200. A request nobody could approve is refused at once (<code>
     * NOT_ENOUGH_APPROVERS</code>) instead of being left to expire.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createAccessRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> create(
            final UUID organizationId, final CreateAccessRequestBody createAccessRequestBody) {
        return create(organizationId, createAccessRequestBody, RequestOptions.none());
    }

    /**
     * Opens an access request.
     *
     * <p>A request for a permission or a role, optionally limited in scope and in time, for a
     * product, for a higher limit, or for a change of an approval rule. A product or a limit is
     * endorsed by the organization's admins, then decided by the platform team. The caller can only
     * ask for themselves. When an equal request is already open it is returned instead, with <code>
     * folded</code> set and status 200. A request nobody could approve is refused at once (<code>
     * NOT_ENOUGH_APPROVERS</code>) instead of being left to expire.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createAccessRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> create(
            final UUID organizationId,
            final CreateAccessRequestBody createAccessRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, createAccessRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * The requests the caller opened.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestListResponse> listMine(final UUID organizationId) {
        return listMine(
                organizationId,
                AccessRequestsRequestsListMineOptions.none(),
                RequestOptions.none());
    }

    /**
     * The requests the caller opened.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestListResponse> listMine(
            final UUID organizationId, final AccessRequestsRequestsListMineOptions options) {
        return listMine(organizationId, options, RequestOptions.none());
    }

    /**
     * The requests the caller opened.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestListResponse> listMine(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listMine(
                organizationId, AccessRequestsRequestsListMineOptions.none(), requestOptions);
    }

    /**
     * The requests the caller opened.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestListResponse> listMine(
            final UUID organizationId,
            final AccessRequestsRequestsListMineOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListMine(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * The open requests the caller could decide.
     *
     * <p>Filtered by eligibility: only the requests whose grant the caller holds themselves, and
     * never their own.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestListResponse> listToReview(final UUID organizationId) {
        return listToReview(organizationId, RequestOptions.none());
    }

    /**
     * The open requests the caller could decide.
     *
     * <p>Filtered by eligibility: only the requests whose grant the caller holds themselves, and
     * never their own.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestListResponse> listToReview(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListToReview(organizationId, requestOptions).sendAsync();
    }

    /**
     * One request, with its approvals.
     *
     * <p>Visible to its requester, to a member who could decide it and to a member who approved it;
     * anyone else gets 404.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> retrieve(
            final UUID organizationId, final UUID requestId) {
        return retrieve(organizationId, requestId, RequestOptions.none());
    }

    /**
     * One request, with its approvals.
     *
     * <p>Visible to its requester, to a member who could decide it and to a member who approved it;
     * anyone else gets 404.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> retrieve(
            final UUID organizationId, final UUID requestId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, requestId, requestOptions).sendAsync();
    }

    /**
     * Approves a request.
     *
     * <p>The caller must hold everything the request would grant (<code>NOT_ELIGIBLE_APPROVER
     * </code> otherwise) and cannot be the requester (<code>SELF_APPROVAL</code>). Each approver
     * counts once (<code>ALREADY_APPROVED</code>). Once the number of approvers the rule asks for
     * is reached, the request is applied within seconds.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param decideAccessRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> approve(
            final UUID organizationId,
            final UUID requestId,
            final DecideAccessRequestBody decideAccessRequestBody) {
        return approve(organizationId, requestId, decideAccessRequestBody, RequestOptions.none());
    }

    /**
     * Approves a request.
     *
     * <p>The caller must hold everything the request would grant (<code>NOT_ELIGIBLE_APPROVER
     * </code> otherwise) and cannot be the requester (<code>SELF_APPROVAL</code>). Each approver
     * counts once (<code>ALREADY_APPROVED</code>). Once the number of approvers the rule asks for
     * is reached, the request is applied within seconds.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param decideAccessRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> approve(
            final UUID organizationId,
            final UUID requestId,
            final DecideAccessRequestBody decideAccessRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeApprove(
                        organizationId, requestId, decideAccessRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * Withdraws a request. Only its requester can, and only before it is approved.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> cancel(
            final UUID organizationId, final UUID requestId) {
        return cancel(organizationId, requestId, RequestOptions.none());
    }

    /**
     * Withdraws a request. Only its requester can, and only before it is approved.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> cancel(
            final UUID organizationId, final UUID requestId, final RequestOptions requestOptions) {
        return sync.exchangeCancel(organizationId, requestId, requestOptions).sendAsync();
    }

    /**
     * Rejects a request, or an approved one whose application failed.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param rejectAccessRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> reject(
            final UUID organizationId,
            final UUID requestId,
            final RejectAccessRequestBody rejectAccessRequestBody) {
        return reject(organizationId, requestId, rejectAccessRequestBody, RequestOptions.none());
    }

    /**
     * Rejects a request, or an approved one whose application failed.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param rejectAccessRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> reject(
            final UUID organizationId,
            final UUID requestId,
            final RejectAccessRequestBody rejectAccessRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeReject(
                        organizationId, requestId, rejectAccessRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * Queues an approved request whose application failed to be applied again.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> retry(
            final UUID organizationId, final UUID requestId) {
        return retry(organizationId, requestId, RequestOptions.none());
    }

    /**
     * Queues an approved request whose application failed to be applied again.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AccessRequestResponse> retry(
            final UUID organizationId, final UUID requestId, final RequestOptions requestOptions) {
        return sync.exchangeRetry(organizationId, requestId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Opens an access request.
         *
         * <p>A request for a permission or a role, optionally limited in scope and in time, for a
         * product, for a higher limit, or for a change of an approval rule. A product or a limit is
         * endorsed by the organization's admins, then decided by the platform team. The caller can
         * only ask for themselves. When an equal request is already open it is returned instead,
         * with <code>folded</code> set and status 200. A request nobody could approve is refused at
         * once (<code>NOT_ENOUGH_APPROVERS</code>) instead of being left to expire.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createAccessRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> create(
                final UUID organizationId, final CreateAccessRequestBody createAccessRequestBody) {
            return create(organizationId, createAccessRequestBody, RequestOptions.none());
        }

        /**
         * Opens an access request.
         *
         * <p>A request for a permission or a role, optionally limited in scope and in time, for a
         * product, for a higher limit, or for a change of an approval rule. A product or a limit is
         * endorsed by the organization's admins, then decided by the platform team. The caller can
         * only ask for themselves. When an equal request is already open it is returned instead,
         * with <code>folded</code> set and status 200. A request nobody could approve is refused at
         * once (<code>NOT_ENOUGH_APPROVERS</code>) instead of being left to expire.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createAccessRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> create(
                final UUID organizationId,
                final CreateAccessRequestBody createAccessRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(organizationId, createAccessRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The requests the caller opened.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestListResponse>> listMine(
                final UUID organizationId) {
            return listMine(
                    organizationId,
                    AccessRequestsRequestsListMineOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The requests the caller opened.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestListResponse>> listMine(
                final UUID organizationId, final AccessRequestsRequestsListMineOptions options) {
            return listMine(organizationId, options, RequestOptions.none());
        }

        /**
         * The requests the caller opened.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestListResponse>> listMine(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listMine(
                    organizationId, AccessRequestsRequestsListMineOptions.none(), requestOptions);
        }

        /**
         * The requests the caller opened.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestListResponse>> listMine(
                final UUID organizationId,
                final AccessRequestsRequestsListMineOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListMine(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * The open requests the caller could decide.
         *
         * <p>Filtered by eligibility: only the requests whose grant the caller holds themselves,
         * and never their own.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestListResponse>> listToReview(
                final UUID organizationId) {
            return listToReview(organizationId, RequestOptions.none());
        }

        /**
         * The open requests the caller could decide.
         *
         * <p>Filtered by eligibility: only the requests whose grant the caller holds themselves,
         * and never their own.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestListResponse>> listToReview(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListToReview(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * One request, with its approvals.
         *
         * <p>Visible to its requester, to a member who could decide it and to a member who approved
         * it; anyone else gets 404.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> retrieve(
                final UUID organizationId, final UUID requestId) {
            return retrieve(organizationId, requestId, RequestOptions.none());
        }

        /**
         * One request, with its approvals.
         *
         * <p>Visible to its requester, to a member who could decide it and to a member who approved
         * it; anyone else gets 404.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> retrieve(
                final UUID organizationId,
                final UUID requestId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, requestId, requestOptions).sendRawAsync();
        }

        /**
         * Approves a request.
         *
         * <p>The caller must hold everything the request would grant (<code>NOT_ELIGIBLE_APPROVER
         * </code> otherwise) and cannot be the requester (<code>SELF_APPROVAL</code>). Each
         * approver counts once (<code>ALREADY_APPROVED</code>). Once the number of approvers the
         * rule asks for is reached, the request is applied within seconds.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param decideAccessRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> approve(
                final UUID organizationId,
                final UUID requestId,
                final DecideAccessRequestBody decideAccessRequestBody) {
            return approve(
                    organizationId, requestId, decideAccessRequestBody, RequestOptions.none());
        }

        /**
         * Approves a request.
         *
         * <p>The caller must hold everything the request would grant (<code>NOT_ELIGIBLE_APPROVER
         * </code> otherwise) and cannot be the requester (<code>SELF_APPROVAL</code>). Each
         * approver counts once (<code>ALREADY_APPROVED</code>). Once the number of approvers the
         * rule asks for is reached, the request is applied within seconds.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param decideAccessRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> approve(
                final UUID organizationId,
                final UUID requestId,
                final DecideAccessRequestBody decideAccessRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeApprove(
                            organizationId, requestId, decideAccessRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Withdraws a request. Only its requester can, and only before it is approved.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> cancel(
                final UUID organizationId, final UUID requestId) {
            return cancel(organizationId, requestId, RequestOptions.none());
        }

        /**
         * Withdraws a request. Only its requester can, and only before it is approved.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> cancel(
                final UUID organizationId,
                final UUID requestId,
                final RequestOptions requestOptions) {
            return sync.exchangeCancel(organizationId, requestId, requestOptions).sendRawAsync();
        }

        /**
         * Rejects a request, or an approved one whose application failed.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param rejectAccessRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> reject(
                final UUID organizationId,
                final UUID requestId,
                final RejectAccessRequestBody rejectAccessRequestBody) {
            return reject(
                    organizationId, requestId, rejectAccessRequestBody, RequestOptions.none());
        }

        /**
         * Rejects a request, or an approved one whose application failed.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param rejectAccessRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> reject(
                final UUID organizationId,
                final UUID requestId,
                final RejectAccessRequestBody rejectAccessRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeReject(
                            organizationId, requestId, rejectAccessRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Queues an approved request whose application failed to be applied again.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> retry(
                final UUID organizationId, final UUID requestId) {
            return retry(organizationId, requestId, RequestOptions.none());
        }

        /**
         * Queues an approved request whose application failed to be applied again.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestResponse>> retry(
                final UUID organizationId,
                final UUID requestId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetry(organizationId, requestId, requestOptions).sendRawAsync();
        }
    }
}
