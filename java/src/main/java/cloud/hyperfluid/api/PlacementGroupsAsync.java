// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.PlacementGroupListing;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code placement_groups} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class PlacementGroupsAsync {
    private final PlacementGroups sync;
    private final WithRawResponse withRawResponse;

    private final PlacementGroupsDefaultsAsync defaults;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public PlacementGroupsAsync(PlacementGroups sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.defaults = new PlacementGroupsDefaultsAsync(sync.defaults());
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
     * The {@code defaults} operations.
     *
     * @return the operations
     */
    public PlacementGroupsDefaultsAsync defaults() {
        return defaults;
    }

    /**
     * The placements the organization may choose.
     *
     * <p>The shared pool is always first. Each option carries its machine and zone counts, never a
     * machine name. A create or an edit naming any other group is refused with 422 <code>
     * PLACEMENT_GROUP_NOT_USABLE</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PlacementGroupListing> list(final UUID organizationId) {
        return list(organizationId, PlacementGroupsListOptions.none(), RequestOptions.none());
    }

    /**
     * The placements the organization may choose.
     *
     * <p>The shared pool is always first. Each option carries its machine and zone counts, never a
     * machine name. A create or an edit naming any other group is refused with 422 <code>
     * PLACEMENT_GROUP_NOT_USABLE</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<PlacementGroupListing> list(
            final UUID organizationId, final PlacementGroupsListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * The placements the organization may choose.
     *
     * <p>The shared pool is always first. Each option carries its machine and zone counts, never a
     * machine name. A create or an edit naming any other group is refused with 422 <code>
     * PLACEMENT_GROUP_NOT_USABLE</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PlacementGroupListing> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, PlacementGroupsListOptions.none(), requestOptions);
    }

    /**
     * The placements the organization may choose.
     *
     * <p>The shared pool is always first. Each option carries its machine and zone counts, never a
     * machine name. A create or an edit naming any other group is refused with 422 <code>
     * PLACEMENT_GROUP_NOT_USABLE</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PlacementGroupListing> list(
            final UUID organizationId,
            final PlacementGroupsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code defaults} operations.
         *
         * @return the operations
         */
        public PlacementGroupsDefaultsAsync.WithRawResponse defaults() {
            return PlacementGroupsAsync.this.defaults.withRawResponse();
        }

        /**
         * The placements the organization may choose.
         *
         * <p>The shared pool is always first. Each option carries its machine and zone counts,
         * never a machine name. A create or an edit naming any other group is refused with 422
         * <code>PLACEMENT_GROUP_NOT_USABLE</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PlacementGroupListing>> list(
                final UUID organizationId) {
            return list(organizationId, PlacementGroupsListOptions.none(), RequestOptions.none());
        }

        /**
         * The placements the organization may choose.
         *
         * <p>The shared pool is always first. Each option carries its machine and zone counts,
         * never a machine name. A create or an edit naming any other group is refused with 422
         * <code>PLACEMENT_GROUP_NOT_USABLE</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PlacementGroupListing>> list(
                final UUID organizationId, final PlacementGroupsListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * The placements the organization may choose.
         *
         * <p>The shared pool is always first. Each option carries its machine and zone counts,
         * never a machine name. A create or an edit naming any other group is refused with 422
         * <code>PLACEMENT_GROUP_NOT_USABLE</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PlacementGroupListing>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, PlacementGroupsListOptions.none(), requestOptions);
        }

        /**
         * The placements the organization may choose.
         *
         * <p>The shared pool is always first. Each option carries its machine and zone counts,
         * never a machine name. A create or an edit naming any other group is refused with 422
         * <code>PLACEMENT_GROUP_NOT_USABLE</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PlacementGroupListing>> list(
                final UUID organizationId,
                final PlacementGroupsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, options, requestOptions).sendRawAsync();
        }
    }
}
