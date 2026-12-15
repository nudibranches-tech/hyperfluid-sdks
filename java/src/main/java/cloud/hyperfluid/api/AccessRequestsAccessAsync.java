// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AccessInventoryPage;
import cloud.hyperfluid.models.AccessLine;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code access_requests.access} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AccessRequestsAccessAsync {
    private final AccessRequestsAccess sync;
    private final WithRawResponse withRawResponse;

    private final AccessRequestsAccessDirectChangesAsync directChanges;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AccessRequestsAccessAsync(AccessRequestsAccess sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.directChanges = new AccessRequestsAccessDirectChangesAsync(sync.directChanges());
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
    public AccessRequestsAccessDirectChangesAsync directChanges() {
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
     * @return the page, once received
     */
    public CompletableFuture<AccessRequestsAccessListInventoryAsyncPage> listInventory(
            final UUID organizationId) {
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
     * @return the page, once received
     */
    public CompletableFuture<AccessRequestsAccessListInventoryAsyncPage> listInventory(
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
     * @return the page, once received
     */
    public CompletableFuture<AccessRequestsAccessListInventoryAsyncPage> listInventory(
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
     * @return the page, once received
     */
    public CompletableFuture<AccessRequestsAccessListInventoryAsyncPage> listInventory(
            final UUID organizationId,
            final AccessRequestsAccessListInventoryOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListInventory(organizationId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfListInventory(
                                        response, organizationId, options, requestOptions));
    }

    private AccessRequestsAccessListInventoryAsyncPage pageOfListInventory(
            AccessInventoryPage response,
            final UUID organizationId,
            final AccessRequestsAccessListInventoryOptions options,
            final RequestOptions requestOptions) {
        List<AccessLine> items = AccessRequestsAccess.itemsOfListInventory(response);
        String next =
                AccessRequestsAccess.nextOfListInventory(
                        response, items, options.cursor().orElse(null));
        return new AccessRequestsAccessListInventoryAsyncPage(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<AccessLine>> list(final UUID organizationId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<List<AccessLine>> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code direct_changes} operations.
         *
         * @return the operations
         */
        public AccessRequestsAccessDirectChangesAsync.WithRawResponse directChanges() {
            return AccessRequestsAccessAsync.this.directChanges.withRawResponse();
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestsAccessListInventoryAsyncPage>>
                listInventory(final UUID organizationId) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestsAccessListInventoryAsyncPage>>
                listInventory(
                        final UUID organizationId,
                        final AccessRequestsAccessListInventoryOptions options) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestsAccessListInventoryAsyncPage>>
                listInventory(final UUID organizationId, final RequestOptions requestOptions) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AccessRequestsAccessListInventoryAsyncPage>>
                listInventory(
                        final UUID organizationId,
                        final AccessRequestsAccessListInventoryOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListInventory(organizationId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListInventory(
                                                    response.body(),
                                                    organizationId,
                                                    options,
                                                    requestOptions)));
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AccessLine>>> list(final UUID organizationId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AccessLine>>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }
    }
}
