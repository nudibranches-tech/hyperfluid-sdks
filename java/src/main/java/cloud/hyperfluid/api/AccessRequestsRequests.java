// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AccessRequestListResponse;
import cloud.hyperfluid.models.AccessRequestResponse;
import cloud.hyperfluid.models.CreateAccessRequestBody;
import cloud.hyperfluid.models.DecideAccessRequestBody;
import cloud.hyperfluid.models.RejectAccessRequestBody;
import cloud.hyperfluid.models.RequestState;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code access_requests.requests} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class AccessRequestsRequests {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AccessRequestsRequests(HyperfluidHttpClient client) {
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
     * @return the response body
     */
    public AccessRequestResponse create(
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
     * @return the response body
     */
    public AccessRequestResponse create(
            final UUID organizationId,
            final CreateAccessRequestBody createAccessRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, createAccessRequestBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AccessRequestResponse> exchangeCreate(
            final UUID organizationId,
            final CreateAccessRequestBody createAccessRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createAccessRequestBody, "body");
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
                        .addPathSegments("requests")
                        .build();
        return client.call("POST", url)
                .json(createAccessRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "409",
                        "422",
                        "429")
                .options(requestOptions)
                .returning(AccessRequestResponse.class);
    }

    /**
     * The requests the caller opened.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public AccessRequestListResponse listMine(final UUID organizationId) {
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
     * @return the response body
     */
    public AccessRequestListResponse listMine(
            final UUID organizationId, final AccessRequestsRequestsListMineOptions options) {
        return listMine(organizationId, options, RequestOptions.none());
    }

    /**
     * The requests the caller opened.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AccessRequestListResponse listMine(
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
     * @return the response body
     */
    public AccessRequestListResponse listMine(
            final UUID organizationId,
            final AccessRequestsRequestsListMineOptions options,
            final RequestOptions requestOptions) {
        return exchangeListMine(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AccessRequestListResponse> exchangeListMine(
            final UUID organizationId,
            final AccessRequestsRequestsListMineOptions options,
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
                        .addPathSegments("requests/mine");
        RequestState value1 = options.state().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("state", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(AccessRequestListResponse.class);
    }

    /**
     * The open requests the caller could decide.
     *
     * <p>Filtered by eligibility: only the requests whose grant the caller holds themselves, and
     * never their own.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public AccessRequestListResponse listToReview(final UUID organizationId) {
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
     * @return the response body
     */
    public AccessRequestListResponse listToReview(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListToReview(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AccessRequestListResponse> exchangeListToReview(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("requests/to-review")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(AccessRequestListResponse.class);
    }

    /**
     * One request, with its approvals.
     *
     * <p>Visible to its requester, to a member who could decide it and to a member who approved it;
     * anyone else gets 404.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @return the response body
     */
    public AccessRequestResponse retrieve(final UUID organizationId, final UUID requestId) {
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
     * @return the response body
     */
    public AccessRequestResponse retrieve(
            final UUID organizationId, final UUID requestId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, requestId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AccessRequestResponse> exchangeRetrieve(
            final UUID organizationId, final UUID requestId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(requestId, "request_id");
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
                        .addPathSegments("requests")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "request_id",
                                        Utils.encodePathParam(
                                                "request_id", requestId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(AccessRequestResponse.class);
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
     * @return the response body
     */
    public AccessRequestResponse approve(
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
     * @return the response body
     */
    public AccessRequestResponse approve(
            final UUID organizationId,
            final UUID requestId,
            final DecideAccessRequestBody decideAccessRequestBody,
            final RequestOptions requestOptions) {
        return exchangeApprove(organizationId, requestId, decideAccessRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AccessRequestResponse> exchangeApprove(
            final UUID organizationId,
            final UUID requestId,
            final DecideAccessRequestBody decideAccessRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(requestId, "request_id");
        Objects.requireNonNull(decideAccessRequestBody, "body");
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
                        .addPathSegments("requests")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "request_id",
                                        Utils.encodePathParam(
                                                "request_id", requestId, "simple", false)))
                        .addPathSegments("approve")
                        .build();
        return client.call("POST", url)
                .json(decideAccessRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(AccessRequestResponse.class);
    }

    /**
     * Withdraws a request. Only its requester can, and only before it is approved.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @return the response body
     */
    public AccessRequestResponse cancel(final UUID organizationId, final UUID requestId) {
        return cancel(organizationId, requestId, RequestOptions.none());
    }

    /**
     * Withdraws a request. Only its requester can, and only before it is approved.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AccessRequestResponse cancel(
            final UUID organizationId, final UUID requestId, final RequestOptions requestOptions) {
        return exchangeCancel(organizationId, requestId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AccessRequestResponse> exchangeCancel(
            final UUID organizationId, final UUID requestId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(requestId, "request_id");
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
                        .addPathSegments("requests")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "request_id",
                                        Utils.encodePathParam(
                                                "request_id", requestId, "simple", false)))
                        .addPathSegments("cancel")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(AccessRequestResponse.class);
    }

    /**
     * Rejects a request, or an approved one whose application failed.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param rejectAccessRequestBody the request body
     * @return the response body
     */
    public AccessRequestResponse reject(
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
     * @return the response body
     */
    public AccessRequestResponse reject(
            final UUID organizationId,
            final UUID requestId,
            final RejectAccessRequestBody rejectAccessRequestBody,
            final RequestOptions requestOptions) {
        return exchangeReject(organizationId, requestId, rejectAccessRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AccessRequestResponse> exchangeReject(
            final UUID organizationId,
            final UUID requestId,
            final RejectAccessRequestBody rejectAccessRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(requestId, "request_id");
        Objects.requireNonNull(rejectAccessRequestBody, "body");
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
                        .addPathSegments("requests")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "request_id",
                                        Utils.encodePathParam(
                                                "request_id", requestId, "simple", false)))
                        .addPathSegments("reject")
                        .build();
        return client.call("POST", url)
                .json(rejectAccessRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(AccessRequestResponse.class);
    }

    /**
     * Queues an approved request whose application failed to be applied again.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @return the response body
     */
    public AccessRequestResponse retry(final UUID organizationId, final UUID requestId) {
        return retry(organizationId, requestId, RequestOptions.none());
    }

    /**
     * Queues an approved request whose application failed to be applied again.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestId the {@code request_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AccessRequestResponse retry(
            final UUID organizationId, final UUID requestId, final RequestOptions requestOptions) {
        return exchangeRetry(organizationId, requestId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AccessRequestResponse> exchangeRetry(
            final UUID organizationId, final UUID requestId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(requestId, "request_id");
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
                        .addPathSegments("requests")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "request_id",
                                        Utils.encodePathParam(
                                                "request_id", requestId, "simple", false)))
                        .addPathSegments("retry")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(AccessRequestResponse.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<AccessRequestResponse> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<AccessRequestResponse> create(
                final UUID organizationId,
                final CreateAccessRequestBody createAccessRequestBody,
                final RequestOptions requestOptions) {
            return AccessRequestsRequests.this
                    .exchangeCreate(organizationId, createAccessRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * The requests the caller opened.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AccessRequestListResponse> listMine(final UUID organizationId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<AccessRequestListResponse> listMine(
                final UUID organizationId, final AccessRequestsRequestsListMineOptions options) {
            return listMine(organizationId, options, RequestOptions.none());
        }

        /**
         * The requests the caller opened.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AccessRequestListResponse> listMine(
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
         * @return the status, headers and body
         */
        public ApiResponse<AccessRequestListResponse> listMine(
                final UUID organizationId,
                final AccessRequestsRequestsListMineOptions options,
                final RequestOptions requestOptions) {
            return AccessRequestsRequests.this
                    .exchangeListMine(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * The open requests the caller could decide.
         *
         * <p>Filtered by eligibility: only the requests whose grant the caller holds themselves,
         * and never their own.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AccessRequestListResponse> listToReview(final UUID organizationId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<AccessRequestListResponse> listToReview(
                final UUID organizationId, final RequestOptions requestOptions) {
            return AccessRequestsRequests.this
                    .exchangeListToReview(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * One request, with its approvals.
         *
         * <p>Visible to its requester, to a member who could decide it and to a member who approved
         * it; anyone else gets 404.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AccessRequestResponse> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<AccessRequestResponse> retrieve(
                final UUID organizationId,
                final UUID requestId,
                final RequestOptions requestOptions) {
            return AccessRequestsRequests.this
                    .exchangeRetrieve(organizationId, requestId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<AccessRequestResponse> approve(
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
         * @return the status, headers and body
         */
        public ApiResponse<AccessRequestResponse> approve(
                final UUID organizationId,
                final UUID requestId,
                final DecideAccessRequestBody decideAccessRequestBody,
                final RequestOptions requestOptions) {
            return AccessRequestsRequests.this
                    .exchangeApprove(
                            organizationId, requestId, decideAccessRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * Withdraws a request. Only its requester can, and only before it is approved.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AccessRequestResponse> cancel(
                final UUID organizationId, final UUID requestId) {
            return cancel(organizationId, requestId, RequestOptions.none());
        }

        /**
         * Withdraws a request. Only its requester can, and only before it is approved.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AccessRequestResponse> cancel(
                final UUID organizationId,
                final UUID requestId,
                final RequestOptions requestOptions) {
            return AccessRequestsRequests.this
                    .exchangeCancel(organizationId, requestId, requestOptions)
                    .sendRaw();
        }

        /**
         * Rejects a request, or an approved one whose application failed.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param rejectAccessRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<AccessRequestResponse> reject(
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
         * @return the status, headers and body
         */
        public ApiResponse<AccessRequestResponse> reject(
                final UUID organizationId,
                final UUID requestId,
                final RejectAccessRequestBody rejectAccessRequestBody,
                final RequestOptions requestOptions) {
            return AccessRequestsRequests.this
                    .exchangeReject(
                            organizationId, requestId, rejectAccessRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * Queues an approved request whose application failed to be applied again.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AccessRequestResponse> retry(
                final UUID organizationId, final UUID requestId) {
            return retry(organizationId, requestId, RequestOptions.none());
        }

        /**
         * Queues an approved request whose application failed to be applied again.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestId the {@code request_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AccessRequestResponse> retry(
                final UUID organizationId,
                final UUID requestId,
                final RequestOptions requestOptions) {
            return AccessRequestsRequests.this
                    .exchangeRetry(organizationId, requestId, requestOptions)
                    .sendRaw();
        }
    }
}
