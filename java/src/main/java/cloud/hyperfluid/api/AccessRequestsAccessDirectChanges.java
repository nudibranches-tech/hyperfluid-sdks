// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AcknowledgeDirectAccessChangeBody;
import cloud.hyperfluid.models.DirectAccessChangePage;
import cloud.hyperfluid.models.DirectAccessChangeResponse;
import cloud.hyperfluid.models.DirectAccessChangeSort;
import cloud.hyperfluid.models.SortDir;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code access_requests.access.direct_changes} operations, blocking. {@link
 * #withRawResponse()} has the same methods returning the status and headers along with the body.
 */
public final class AccessRequestsAccessDirectChanges {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AccessRequestsAccessDirectChanges(HyperfluidHttpClient client) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public AccessRequestsAccessDirectChangesListPage list(final UUID organizationId) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public AccessRequestsAccessDirectChangesListPage list(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public AccessRequestsAccessDirectChangesListPage list(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public AccessRequestsAccessDirectChangesListPage list(
            final UUID organizationId,
            final AccessRequestsAccessDirectChangesListOptions options,
            final RequestOptions requestOptions) {
        return pageOfList(
                exchangeList(organizationId, options, requestOptions).send(),
                organizationId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<DirectAccessChangePage> exchangeList(
            final UUID organizationId,
            final AccessRequestsAccessDirectChangesListOptions options,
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
                        .addPathSegments("access/direct-changes");
        Boolean value1 = options.acknowledged().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("acknowledged", Utils.serializeQueryParam(value1));
        }
        String value2 = options.cursor().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("cursor", value2);
        }
        Integer value3 = options.limit().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value3));
        }
        DirectAccessChangeSort value4 = options.sort().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("sort", Utils.serializeQueryParam(value4));
        }
        SortDir value5 = options.dir().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("dir", Utils.serializeQueryParam(value5));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(DirectAccessChangePage.class);
    }

    private AccessRequestsAccessDirectChangesListPage pageOfList(
            DirectAccessChangePage response,
            final UUID organizationId,
            final AccessRequestsAccessDirectChangesListOptions options,
            final RequestOptions requestOptions) {
        List<DirectAccessChangeResponse> items = itemsOfList(response);
        String next = nextOfList(response, items, options.cursor().orElse(null));
        return new AccessRequestsAccessDirectChangesListPage(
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

    static List<DirectAccessChangeResponse> itemsOfList(DirectAccessChangePage response) {
        return Utils.optional(response.changes()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(
            DirectAccessChangePage response,
            List<DirectAccessChangeResponse> items,
            String current) {
        if (items.isEmpty()) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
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
     * @return the response body
     */
    public DirectAccessChangeResponse acknowledge(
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
     * @return the response body
     */
    public DirectAccessChangeResponse acknowledge(
            final UUID organizationId,
            final UUID changeId,
            final AcknowledgeDirectAccessChangeBody acknowledgeDirectAccessChangeBody,
            final RequestOptions requestOptions) {
        return exchangeAcknowledge(
                        organizationId, changeId, acknowledgeDirectAccessChangeBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<DirectAccessChangeResponse> exchangeAcknowledge(
            final UUID organizationId,
            final UUID changeId,
            final AcknowledgeDirectAccessChangeBody acknowledgeDirectAccessChangeBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(changeId, "change_id");
        Objects.requireNonNull(acknowledgeDirectAccessChangeBody, "body");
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
                        .addPathSegments("access/direct-changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("acknowledge")
                        .build();
        return client.call("POST", url)
                .json(acknowledgeDirectAccessChangeBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(DirectAccessChangeResponse.class);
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
         * @return the status, headers and page
         */
        public ApiResponse<AccessRequestsAccessDirectChangesListPage> list(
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
         * @return the status, headers and page
         */
        public ApiResponse<AccessRequestsAccessDirectChangesListPage> list(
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
         * @return the status, headers and page
         */
        public ApiResponse<AccessRequestsAccessDirectChangesListPage> list(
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
         * @return the status, headers and page
         */
        public ApiResponse<AccessRequestsAccessDirectChangesListPage> list(
                final UUID organizationId,
                final AccessRequestsAccessDirectChangesListOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<DirectAccessChangePage> response =
                    exchangeList(organizationId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), organizationId, options, requestOptions));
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
         * @return the status, headers and body
         */
        public ApiResponse<DirectAccessChangeResponse> acknowledge(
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
         * @return the status, headers and body
         */
        public ApiResponse<DirectAccessChangeResponse> acknowledge(
                final UUID organizationId,
                final UUID changeId,
                final AcknowledgeDirectAccessChangeBody acknowledgeDirectAccessChangeBody,
                final RequestOptions requestOptions) {
            return AccessRequestsAccessDirectChanges.this
                    .exchangeAcknowledge(
                            organizationId,
                            changeId,
                            acknowledgeDirectAccessChangeBody,
                            requestOptions)
                    .sendRaw();
        }
    }
}
