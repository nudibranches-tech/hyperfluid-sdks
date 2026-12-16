// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.OrgHomeResponse;
import cloud.hyperfluid.models.OrgResourcesResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code inventory} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class InventoryAsync {
    private final Inventory sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public InventoryAsync(Inventory sync) {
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
     * What the caller has deployed in the organization: counts per kind and environment, what needs
     * attention and what was created lately. Read from the database only, and limited to what the
     * caller's own list pages would show.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OrgHomeResponse> retrieveOrganizationOverview(
            final UUID organizationId) {
        return retrieveOrganizationOverview(
                organizationId,
                InventoryRetrieveOrganizationOverviewOptions.none(),
                RequestOptions.none());
    }

    /**
     * What the caller has deployed in the organization: counts per kind and environment, what needs
     * attention and what was created lately. Read from the database only, and limited to what the
     * caller's own list pages would show.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<OrgHomeResponse> retrieveOrganizationOverview(
            final UUID organizationId, final InventoryRetrieveOrganizationOverviewOptions options) {
        return retrieveOrganizationOverview(organizationId, options, RequestOptions.none());
    }

    /**
     * What the caller has deployed in the organization: counts per kind and environment, what needs
     * attention and what was created lately. Read from the database only, and limited to what the
     * caller's own list pages would show.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrgHomeResponse> retrieveOrganizationOverview(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieveOrganizationOverview(
                organizationId,
                InventoryRetrieveOrganizationOverviewOptions.none(),
                requestOptions);
    }

    /**
     * What the caller has deployed in the organization: counts per kind and environment, what needs
     * attention and what was created lately. Read from the database only, and limited to what the
     * caller's own list pages would show.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrgHomeResponse> retrieveOrganizationOverview(
            final UUID organizationId,
            final InventoryRetrieveOrganizationOverviewOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationOverview(organizationId, options, requestOptions)
                .sendAsync();
    }

    /**
     * The resources the caller may see, with the filters of the home page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OrgResourcesResponse> listOrganizationResources(
            final UUID organizationId) {
        return listOrganizationResources(
                organizationId,
                InventoryListOrganizationResourcesOptions.none(),
                RequestOptions.none());
    }

    /**
     * The resources the caller may see, with the filters of the home page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<OrgResourcesResponse> listOrganizationResources(
            final UUID organizationId, final InventoryListOrganizationResourcesOptions options) {
        return listOrganizationResources(organizationId, options, RequestOptions.none());
    }

    /**
     * The resources the caller may see, with the filters of the home page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrgResourcesResponse> listOrganizationResources(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listOrganizationResources(
                organizationId, InventoryListOrganizationResourcesOptions.none(), requestOptions);
    }

    /**
     * The resources the caller may see, with the filters of the home page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OrgResourcesResponse> listOrganizationResources(
            final UUID organizationId,
            final InventoryListOrganizationResourcesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationResources(organizationId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * What the caller has deployed in the organization: counts per kind and environment, what
         * needs attention and what was created lately. Read from the database only, and limited to
         * what the caller's own list pages would show.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgHomeResponse>> retrieveOrganizationOverview(
                final UUID organizationId) {
            return retrieveOrganizationOverview(
                    organizationId,
                    InventoryRetrieveOrganizationOverviewOptions.none(),
                    RequestOptions.none());
        }

        /**
         * What the caller has deployed in the organization: counts per kind and environment, what
         * needs attention and what was created lately. Read from the database only, and limited to
         * what the caller's own list pages would show.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgHomeResponse>> retrieveOrganizationOverview(
                final UUID organizationId,
                final InventoryRetrieveOrganizationOverviewOptions options) {
            return retrieveOrganizationOverview(organizationId, options, RequestOptions.none());
        }

        /**
         * What the caller has deployed in the organization: counts per kind and environment, what
         * needs attention and what was created lately. Read from the database only, and limited to
         * what the caller's own list pages would show.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgHomeResponse>> retrieveOrganizationOverview(
                final UUID organizationId, final RequestOptions requestOptions) {
            return retrieveOrganizationOverview(
                    organizationId,
                    InventoryRetrieveOrganizationOverviewOptions.none(),
                    requestOptions);
        }

        /**
         * What the caller has deployed in the organization: counts per kind and environment, what
         * needs attention and what was created lately. Read from the database only, and limited to
         * what the caller's own list pages would show.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgHomeResponse>> retrieveOrganizationOverview(
                final UUID organizationId,
                final InventoryRetrieveOrganizationOverviewOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationOverview(
                            organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The resources the caller may see, with the filters of the home page.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgResourcesResponse>> listOrganizationResources(
                final UUID organizationId) {
            return listOrganizationResources(
                    organizationId,
                    InventoryListOrganizationResourcesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The resources the caller may see, with the filters of the home page.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgResourcesResponse>> listOrganizationResources(
                final UUID organizationId,
                final InventoryListOrganizationResourcesOptions options) {
            return listOrganizationResources(organizationId, options, RequestOptions.none());
        }

        /**
         * The resources the caller may see, with the filters of the home page.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgResourcesResponse>> listOrganizationResources(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listOrganizationResources(
                    organizationId,
                    InventoryListOrganizationResourcesOptions.none(),
                    requestOptions);
        }

        /**
         * The resources the caller may see, with the filters of the home page.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OrgResourcesResponse>> listOrganizationResources(
                final UUID organizationId,
                final InventoryListOrganizationResourcesOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationResources(organizationId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
