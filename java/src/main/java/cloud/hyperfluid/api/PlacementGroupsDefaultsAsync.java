// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.PlacementDefaults;
import cloud.hyperfluid.models.SetPlacementDefaultRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code placement_groups.defaults} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class PlacementGroupsDefaultsAsync {
    private final PlacementGroupsDefaults sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public PlacementGroupsDefaultsAsync(PlacementGroupsDefaults sync) {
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
     * The defaults the organization has set itself, per product, at organization level and per
     * harbor.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PlacementDefaults> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * The defaults the organization has set itself, per product, at organization level and per
     * harbor.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PlacementDefaults> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * Set, or clear, the organization's default placement for one product at organization level or
     * in one harbor.
     *
     * <p>The group must already be usable by the organization: a default never gives access. The
     * default applies to the next workload created without a choice; nothing running moves or
     * restarts.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setPlacementDefaultRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> update(
            final UUID organizationId,
            final SetPlacementDefaultRequest setPlacementDefaultRequest) {
        return update(organizationId, setPlacementDefaultRequest, RequestOptions.none());
    }

    /**
     * Set, or clear, the organization's default placement for one product at organization level or
     * in one harbor.
     *
     * <p>The group must already be usable by the organization: a default never gives access. The
     * default applies to the next workload created without a choice; nothing running moves or
     * restarts.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setPlacementDefaultRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> update(
            final UUID organizationId,
            final SetPlacementDefaultRequest setPlacementDefaultRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, setPlacementDefaultRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The defaults the organization has set itself, per product, at organization level and per
         * harbor.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PlacementDefaults>> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * The defaults the organization has set itself, per product, at organization level and per
         * harbor.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PlacementDefaults>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * Set, or clear, the organization's default placement for one product at organization level
         * or in one harbor.
         *
         * <p>The group must already be usable by the organization: a default never gives access.
         * The default applies to the next workload created without a choice; nothing running moves
         * or restarts.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setPlacementDefaultRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> update(
                final UUID organizationId,
                final SetPlacementDefaultRequest setPlacementDefaultRequest) {
            return update(organizationId, setPlacementDefaultRequest, RequestOptions.none());
        }

        /**
         * Set, or clear, the organization's default placement for one product at organization level
         * or in one harbor.
         *
         * <p>The group must already be usable by the organization: a default never gives access.
         * The default applies to the next workload created without a choice; nothing running moves
         * or restarts.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setPlacementDefaultRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> update(
                final UUID organizationId,
                final SetPlacementDefaultRequest setPlacementDefaultRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(organizationId, setPlacementDefaultRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
