// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AcknowledgeDirectAccessChangeBody;
import cloud.hyperfluid.models.DirectAccessChangePage;
import cloud.hyperfluid.models.DirectAccessChangeResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code access_requests.access.direct_changes} operations, without blocking: each method
 * returns a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AccessRequestsAccessDirectChangesAsync {
    private final AccessRequestsAccessDirectChanges sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AccessRequestsAccessDirectChangesAsync(AccessRequestsAccessDirectChanges sync) {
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
     * The changes of access made outside a request, newest first.
     *
     * <p>Every grant, removal, role binding, group member, role edit, invitation role, lifted deny,
     * attribute write and guardrail removal an organization member or service account made without
     * a request, with the approval rule it stepped around when it handed out access a rule asks two
     * approvers for. What the member wrote (<code>reason</code>, the acknowledgement note) is under
     * <code>untrusted_text</code>. Addresses are never returned. <code>sort</code> and <code>dir
     * </code> order the changes otherwise; <code>cursor</code> is an offset, so a new order starts
     * again from the first page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<AccessRequestsAccessDirectChangesListAsyncPage> list(
            final UUID organizationId) {
        return list(
                organizationId,
                AccessRequestsAccessDirectChangesListOptions.none(),
                RequestOptions.none());
    }

    /**
     * The changes of access made outside a request, newest first.
     *
     * <p>Every grant, removal, role binding, group member, role edit, invitation role, lifted deny,
     * attribute write and guardrail removal an organization member or service account made without
     * a request, with the approval rule it stepped around when it handed out access a rule asks two
     * approvers for. What the member wrote (<code>reason</code>, the acknowledgement note) is under
     * <code>untrusted_text</code>. Addresses are never returned. <code>sort</code> and <code>dir
     * </code> order the changes otherwise; <code>cursor</code> is an offset, so a new order starts
     * again from the first page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<AccessRequestsAccessDirectChangesListAsyncPage> list(
            final UUID organizationId, final AccessRequestsAccessDirectChangesListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * The changes of access made outside a request, newest first.
     *
     * <p>Every grant, removal, role binding, group member, role edit, invitation role, lifted deny,
     * attribute write and guardrail removal an organization member or service account made without
     * a request, with the approval rule it stepped around when it handed out access a rule asks two
     * approvers for. What the member wrote (<code>reason</code>, the acknowledgement note) is under
     * <code>untrusted_text</code>. Addresses are never returned. <code>sort</code> and <code>dir
     * </code> order the changes otherwise; <code>cursor</code> is an offset, so a new order starts
     * again from the first page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<AccessRequestsAccessDirectChangesListAsyncPage> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(
                organizationId,
                AccessRequestsAccessDirectChangesListOptions.none(),
                requestOptions);
    }

    /**
     * The changes of access made outside a request, newest first.
     *
     * <p>Every grant, removal, role binding, group member, role edit, invitation role, lifted deny,
     * attribute write and guardrail removal an organization member or service account made without
     * a request, with the approval rule it stepped around when it handed out access a rule asks two
     * approvers for. What the member wrote (<code>reason</code>, the acknowledgement note) is under
     * <code>untrusted_text</code>. Addresses are never returned. <code>sort</code> and <code>dir
     * </code> order the changes otherwise; <code>cursor</code> is an offset, so a new order starts
     * again from the first page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<AccessRequestsAccessDirectChangesListAsyncPage> list(
            final UUID organizationId,
            final AccessRequestsAccessDirectChangesListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response -> pageOfList(response, organizationId, options, requestOptions));
    }

    private AccessRequestsAccessDirectChangesListAsyncPage pageOfList(
            DirectAccessChangePage response,
            final UUID organizationId,
            final AccessRequestsAccessDirectChangesListOptions options,
            final RequestOptions requestOptions) {
        List<DirectAccessChangeResponse> items =
                AccessRequestsAccessDirectChanges.itemsOfList(response);
        String next =
                AccessRequestsAccessDirectChanges.nextOfList(
                        response, items, options.cursor().orElse(null));
        return new AccessRequestsAccessDirectChangesListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                list(
                                        organizationId,
                                        options.toBuilder().cursor(next).build(),
                                        requestOptions));
    }

    /**
     * Acknowledges a change of access made outside a request.
     *
     * <p>For a member who holds <code>grant:read</code> and <code>organization:update</code>. The
     * note says why the change stands; the member's name and the time are kept with it and the
     * acknowledgement is audited. The member who made the change cannot acknowledge it (403 <code>
     * SELF_ACKNOWLEDGE_REFUSED</code>), and a change acknowledged already answers 409 <code>
     * REQUEST_STATE_CHANGED</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param acknowledgeDirectAccessChangeBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<DirectAccessChangeResponse> acknowledge(
            final UUID organizationId,
            final UUID changeId,
            final AcknowledgeDirectAccessChangeBody acknowledgeDirectAccessChangeBody) {
        return acknowledge(
                organizationId, changeId, acknowledgeDirectAccessChangeBody, RequestOptions.none());
    }

    /**
     * Acknowledges a change of access made outside a request.
     *
     * <p>For a member who holds <code>grant:read</code> and <code>organization:update</code>. The
     * note says why the change stands; the member's name and the time are kept with it and the
     * acknowledgement is audited. The member who made the change cannot acknowledge it (403 <code>
     * SELF_ACKNOWLEDGE_REFUSED</code>), and a change acknowledged already answers 409 <code>
     * REQUEST_STATE_CHANGED</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param acknowledgeDirectAccessChangeBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DirectAccessChangeResponse> acknowledge(
            final UUID organizationId,
            final UUID changeId,
            final AcknowledgeDirectAccessChangeBody acknowledgeDirectAccessChangeBody,
            final RequestOptions requestOptions) {
        return sync.exchangeAcknowledge(
                        organizationId, changeId, acknowledgeDirectAccessChangeBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The changes of access made outside a request, newest first.
         *
         * <p>Every grant, removal, role binding, group member, role edit, invitation role, lifted
         * deny, attribute write and guardrail removal an organization member or service account
         * made without a request, with the approval rule it stepped around when it handed out
         * access a rule asks two approvers for. What the member wrote (<code>reason</code>, the
         * acknowledgement note) is under <code>untrusted_text</code>. Addresses are never returned.
         * <code>sort</code> and <code>dir</code> order the changes otherwise; <code>cursor</code>
         * is an offset, so a new order starts again from the first page.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestsAccessDirectChangesListAsyncPage>> list(
                final UUID organizationId) {
            return list(
                    organizationId,
                    AccessRequestsAccessDirectChangesListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The changes of access made outside a request, newest first.
         *
         * <p>Every grant, removal, role binding, group member, role edit, invitation role, lifted
         * deny, attribute write and guardrail removal an organization member or service account
         * made without a request, with the approval rule it stepped around when it handed out
         * access a rule asks two approvers for. What the member wrote (<code>reason</code>, the
         * acknowledgement note) is under <code>untrusted_text</code>. Addresses are never returned.
         * <code>sort</code> and <code>dir</code> order the changes otherwise; <code>cursor</code>
         * is an offset, so a new order starts again from the first page.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestsAccessDirectChangesListAsyncPage>> list(
                final UUID organizationId,
                final AccessRequestsAccessDirectChangesListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * The changes of access made outside a request, newest first.
         *
         * <p>Every grant, removal, role binding, group member, role edit, invitation role, lifted
         * deny, attribute write and guardrail removal an organization member or service account
         * made without a request, with the approval rule it stepped around when it handed out
         * access a rule asks two approvers for. What the member wrote (<code>reason</code>, the
         * acknowledgement note) is under <code>untrusted_text</code>. Addresses are never returned.
         * <code>sort</code> and <code>dir</code> order the changes otherwise; <code>cursor</code>
         * is an offset, so a new order starts again from the first page.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestsAccessDirectChangesListAsyncPage>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(
                    organizationId,
                    AccessRequestsAccessDirectChangesListOptions.none(),
                    requestOptions);
        }

        /**
         * The changes of access made outside a request, newest first.
         *
         * <p>Every grant, removal, role binding, group member, role edit, invitation role, lifted
         * deny, attribute write and guardrail removal an organization member or service account
         * made without a request, with the approval rule it stepped around when it handed out
         * access a rule asks two approvers for. What the member wrote (<code>reason</code>, the
         * acknowledgement note) is under <code>untrusted_text</code>. Addresses are never returned.
         * <code>sort</code> and <code>dir</code> order the changes otherwise; <code>cursor</code>
         * is an offset, so a new order starts again from the first page.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestsAccessDirectChangesListAsyncPage>> list(
                final UUID organizationId,
                final AccessRequestsAccessDirectChangesListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfList(
                                                    response.body(),
                                                    organizationId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * Acknowledges a change of access made outside a request.
         *
         * <p>For a member who holds <code>grant:read</code> and <code>organization:update</code>.
         * The note says why the change stands; the member's name and the time are kept with it and
         * the acknowledgement is audited. The member who made the change cannot acknowledge it (403
         * <code>SELF_ACKNOWLEDGE_REFUSED</code>), and a change acknowledged already answers 409
         * <code>REQUEST_STATE_CHANGED</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param acknowledgeDirectAccessChangeBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DirectAccessChangeResponse>> acknowledge(
                final UUID organizationId,
                final UUID changeId,
                final AcknowledgeDirectAccessChangeBody acknowledgeDirectAccessChangeBody) {
            return acknowledge(
                    organizationId,
                    changeId,
                    acknowledgeDirectAccessChangeBody,
                    RequestOptions.none());
        }

        /**
         * Acknowledges a change of access made outside a request.
         *
         * <p>For a member who holds <code>grant:read</code> and <code>organization:update</code>.
         * The note says why the change stands; the member's name and the time are kept with it and
         * the acknowledgement is audited. The member who made the change cannot acknowledge it (403
         * <code>SELF_ACKNOWLEDGE_REFUSED</code>), and a change acknowledged already answers 409
         * <code>REQUEST_STATE_CHANGED</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param acknowledgeDirectAccessChangeBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DirectAccessChangeResponse>> acknowledge(
                final UUID organizationId,
                final UUID changeId,
                final AcknowledgeDirectAccessChangeBody acknowledgeDirectAccessChangeBody,
                final RequestOptions requestOptions) {
            return sync.exchangeAcknowledge(
                            organizationId,
                            changeId,
                            acknowledgeDirectAccessChangeBody,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
