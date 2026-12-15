// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AccessInventoryPage;
import cloud.hyperfluid.models.AccessInventorySort;
import cloud.hyperfluid.models.AccessLine;
import cloud.hyperfluid.models.InventoryFilter;
import cloud.hyperfluid.models.SortDir;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code access_requests.access} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class AccessRequestsAccess {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final AccessRequestsAccessDirectChanges directChanges;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AccessRequestsAccess(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.directChanges = new AccessRequestsAccessDirectChanges(client);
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
     * The {@code direct_changes} operations.
     *
     * @return the operations
     */
    public AccessRequestsAccessDirectChanges directChanges() {
        return directChanges;
    }

    /**
     * The access of the whole organization, by person, with who wrote it.
     *
     * <p>For a holder of <code>grant:read</code>: one line per source of access of each member and
     * service account (the lines of <code>me/access</code>, for everyone), sorted by principal (or
     * by <code>sort</code> and <code>dir</code>) and paged by <code>cursor</code>, an offset: a new
     * order starts again from the first page. <code>filter</code> keeps the lines that answer one
     * question; <code>harbor_id</code> keeps the access that reaches an environment; <code>
     * principal_type</code> and <code>principal_id</code> keep one principal. <code>counts</code>
     * says how many lines answer each question over the lines the environment and principal keep,
     * so a screen can show its tiles without asking five times. A deny is not access and is not
     * listed. Addresses are never returned.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public AccessRequestsAccessListInventoryPage listInventory(final UUID organizationId) {
        return listInventory(
                organizationId,
                AccessRequestsAccessListInventoryOptions.none(),
                RequestOptions.none());
    }

    /**
     * The access of the whole organization, by person, with who wrote it.
     *
     * <p>For a holder of <code>grant:read</code>: one line per source of access of each member and
     * service account (the lines of <code>me/access</code>, for everyone), sorted by principal (or
     * by <code>sort</code> and <code>dir</code>) and paged by <code>cursor</code>, an offset: a new
     * order starts again from the first page. <code>filter</code> keeps the lines that answer one
     * question; <code>harbor_id</code> keeps the access that reaches an environment; <code>
     * principal_type</code> and <code>principal_id</code> keep one principal. <code>counts</code>
     * says how many lines answer each question over the lines the environment and principal keep,
     * so a screen can show its tiles without asking five times. A deny is not access and is not
     * listed. Addresses are never returned.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public AccessRequestsAccessListInventoryPage listInventory(
            final UUID organizationId, final AccessRequestsAccessListInventoryOptions options) {
        return listInventory(organizationId, options, RequestOptions.none());
    }

    /**
     * The access of the whole organization, by person, with who wrote it.
     *
     * <p>For a holder of <code>grant:read</code>: one line per source of access of each member and
     * service account (the lines of <code>me/access</code>, for everyone), sorted by principal (or
     * by <code>sort</code> and <code>dir</code>) and paged by <code>cursor</code>, an offset: a new
     * order starts again from the first page. <code>filter</code> keeps the lines that answer one
     * question; <code>harbor_id</code> keeps the access that reaches an environment; <code>
     * principal_type</code> and <code>principal_id</code> keep one principal. <code>counts</code>
     * says how many lines answer each question over the lines the environment and principal keep,
     * so a screen can show its tiles without asking five times. A deny is not access and is not
     * listed. Addresses are never returned.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public AccessRequestsAccessListInventoryPage listInventory(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listInventory(
                organizationId, AccessRequestsAccessListInventoryOptions.none(), requestOptions);
    }

    /**
     * The access of the whole organization, by person, with who wrote it.
     *
     * <p>For a holder of <code>grant:read</code>: one line per source of access of each member and
     * service account (the lines of <code>me/access</code>, for everyone), sorted by principal (or
     * by <code>sort</code> and <code>dir</code>) and paged by <code>cursor</code>, an offset: a new
     * order starts again from the first page. <code>filter</code> keeps the lines that answer one
     * question; <code>harbor_id</code> keeps the access that reaches an environment; <code>
     * principal_type</code> and <code>principal_id</code> keep one principal. <code>counts</code>
     * says how many lines answer each question over the lines the environment and principal keep,
     * so a screen can show its tiles without asking five times. A deny is not access and is not
     * listed. Addresses are never returned.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public AccessRequestsAccessListInventoryPage listInventory(
            final UUID organizationId,
            final AccessRequestsAccessListInventoryOptions options,
            final RequestOptions requestOptions) {
        return pageOfListInventory(
                exchangeListInventory(organizationId, options, requestOptions).send(),
                organizationId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<AccessInventoryPage> exchangeListInventory(
            final UUID organizationId,
            final AccessRequestsAccessListInventoryOptions options,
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
                        .addPathSegments("access/inventory");
        InventoryFilter value1 = options.filter().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("filter", Utils.serializeQueryParam(value1));
        }
        UUID value2 = options.harborId().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("harbor_id", Utils.serializeQueryParam(value2));
        }
        String value3 = options.principalType().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("principal_type", value3);
        }
        UUID value4 = options.principalId().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("principal_id", Utils.serializeQueryParam(value4));
        }
        String value5 = options.cursor().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("cursor", value5);
        }
        Integer value6 = options.limit().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value6));
        }
        AccessInventorySort value7 = options.sort().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("sort", Utils.serializeQueryParam(value7));
        }
        SortDir value8 = options.dir().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("dir", Utils.serializeQueryParam(value8));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(AccessInventoryPage.class);
    }

    private AccessRequestsAccessListInventoryPage pageOfListInventory(
            AccessInventoryPage response,
            final UUID organizationId,
            final AccessRequestsAccessListInventoryOptions options,
            final RequestOptions requestOptions) {
        List<AccessLine> items = itemsOfListInventory(response);
        String next = nextOfListInventory(response, items, options.cursor().orElse(null));
        return new AccessRequestsAccessListInventoryPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listInventory(
                                        organizationId,
                                        options.toBuilder().cursor(next).build(),
                                        requestOptions));
    }

    static List<AccessLine> itemsOfListInventory(AccessInventoryPage response) {
        return Utils.optional(response.lines()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfListInventory(
            AccessInventoryPage response, List<AccessLine> items, String current) {
        if (items.isEmpty()) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Every source of your own access, with who wrote it.
     *
     * <p>One line per source: an organization role, a role bound on a scope, a permission granted
     * to you, and what you hold through a group. Each line names the request that wrote it (and,
     * where the organization allows, who decided it), or the member or service account that wrote
     * it without a request, with the approval rule that write stepped around. <code>can_relinquish
     * </code> and <code>can_renew</code> are true only on access a request wrote. A deny is not
     * access and is not listed. Addresses are never returned.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<AccessLine> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * Every source of your own access, with who wrote it.
     *
     * <p>One line per source: an organization role, a role bound on a scope, a permission granted
     * to you, and what you hold through a group. Each line names the request that wrote it (and,
     * where the organization allows, who decided it), or the member or service account that wrote
     * it without a request, with the approval rule that write stepped around. <code>can_relinquish
     * </code> and <code>can_renew</code> are true only on access a request wrote. A deny is not
     * access and is not listed. Addresses are never returned.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AccessLine> list(final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<AccessLine>> exchangeList(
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
                        .addPathSegments("me/access")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<AccessLine>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code direct_changes} operations.
         *
         * @return the operations
         */
        public AccessRequestsAccessDirectChanges.WithRawResponse directChanges() {
            return AccessRequestsAccess.this.directChanges.withRawResponse();
        }

        /**
         * The access of the whole organization, by person, with who wrote it.
         *
         * <p>For a holder of <code>grant:read</code>: one line per source of access of each member
         * and service account (the lines of <code>me/access</code>, for everyone), sorted by
         * principal (or by <code>sort</code> and <code>dir</code>) and paged by <code>cursor</code>
         * , an offset: a new order starts again from the first page. <code>filter</code> keeps the
         * lines that answer one question; <code>harbor_id</code> keeps the access that reaches an
         * environment; <code>principal_type</code> and <code>principal_id</code> keep one
         * principal. <code>counts</code> says how many lines answer each question over the lines
         * the environment and principal keep, so a screen can show its tiles without asking five
         * times. A deny is not access and is not listed. Addresses are never returned.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<AccessRequestsAccessListInventoryPage> listInventory(
                final UUID organizationId) {
            return listInventory(
                    organizationId,
                    AccessRequestsAccessListInventoryOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The access of the whole organization, by person, with who wrote it.
         *
         * <p>For a holder of <code>grant:read</code>: one line per source of access of each member
         * and service account (the lines of <code>me/access</code>, for everyone), sorted by
         * principal (or by <code>sort</code> and <code>dir</code>) and paged by <code>cursor</code>
         * , an offset: a new order starts again from the first page. <code>filter</code> keeps the
         * lines that answer one question; <code>harbor_id</code> keeps the access that reaches an
         * environment; <code>principal_type</code> and <code>principal_id</code> keep one
         * principal. <code>counts</code> says how many lines answer each question over the lines
         * the environment and principal keep, so a screen can show its tiles without asking five
         * times. A deny is not access and is not listed. Addresses are never returned.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<AccessRequestsAccessListInventoryPage> listInventory(
                final UUID organizationId, final AccessRequestsAccessListInventoryOptions options) {
            return listInventory(organizationId, options, RequestOptions.none());
        }

        /**
         * The access of the whole organization, by person, with who wrote it.
         *
         * <p>For a holder of <code>grant:read</code>: one line per source of access of each member
         * and service account (the lines of <code>me/access</code>, for everyone), sorted by
         * principal (or by <code>sort</code> and <code>dir</code>) and paged by <code>cursor</code>
         * , an offset: a new order starts again from the first page. <code>filter</code> keeps the
         * lines that answer one question; <code>harbor_id</code> keeps the access that reaches an
         * environment; <code>principal_type</code> and <code>principal_id</code> keep one
         * principal. <code>counts</code> says how many lines answer each question over the lines
         * the environment and principal keep, so a screen can show its tiles without asking five
         * times. A deny is not access and is not listed. Addresses are never returned.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<AccessRequestsAccessListInventoryPage> listInventory(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listInventory(
                    organizationId,
                    AccessRequestsAccessListInventoryOptions.none(),
                    requestOptions);
        }

        /**
         * The access of the whole organization, by person, with who wrote it.
         *
         * <p>For a holder of <code>grant:read</code>: one line per source of access of each member
         * and service account (the lines of <code>me/access</code>, for everyone), sorted by
         * principal (or by <code>sort</code> and <code>dir</code>) and paged by <code>cursor</code>
         * , an offset: a new order starts again from the first page. <code>filter</code> keeps the
         * lines that answer one question; <code>harbor_id</code> keeps the access that reaches an
         * environment; <code>principal_type</code> and <code>principal_id</code> keep one
         * principal. <code>counts</code> says how many lines answer each question over the lines
         * the environment and principal keep, so a screen can show its tiles without asking five
         * times. A deny is not access and is not listed. Addresses are never returned.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<AccessRequestsAccessListInventoryPage> listInventory(
                final UUID organizationId,
                final AccessRequestsAccessListInventoryOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<AccessInventoryPage> response =
                    exchangeListInventory(organizationId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListInventory(response.body(), organizationId, options, requestOptions));
        }

        /**
         * Every source of your own access, with who wrote it.
         *
         * <p>One line per source: an organization role, a role bound on a scope, a permission
         * granted to you, and what you hold through a group. Each line names the request that wrote
         * it (and, where the organization allows, who decided it), or the member or service account
         * that wrote it without a request, with the approval rule that write stepped around. <code>
         * can_relinquish</code> and <code>can_renew</code> are true only on access a request wrote.
         * A deny is not access and is not listed. Addresses are never returned.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<AccessLine>> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * Every source of your own access, with who wrote it.
         *
         * <p>One line per source: an organization role, a role bound on a scope, a permission
         * granted to you, and what you hold through a group. Each line names the request that wrote
         * it (and, where the organization allows, who decided it), or the member or service account
         * that wrote it without a request, with the approval rule that write stepped around. <code>
         * can_relinquish</code> and <code>can_renew</code> are true only on access a request wrote.
         * A deny is not access and is not listed. Addresses are never returned.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AccessLine>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return AccessRequestsAccess.this.exchangeList(organizationId, requestOptions).sendRaw();
        }
    }
}
