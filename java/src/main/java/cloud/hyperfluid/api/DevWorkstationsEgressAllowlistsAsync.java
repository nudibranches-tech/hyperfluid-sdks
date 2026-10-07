// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateOrUpdateEgressAllowlistRequest;
import cloud.hyperfluid.models.EgressAllowlistResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_egress_allowlists} operations, without blocking: each method returns
 * a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsEgressAllowlistsAsync {
    private final DevWorkstationsEgressAllowlists sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsEgressAllowlistsAsync(DevWorkstationsEgressAllowlists sync) {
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
     * List every <code>EgressAllowlist</code> in a harbor's workstation namespace.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<EgressAllowlistResponse>> listDevHarborEgressAllowlists(
            final UUID harborId) {
        return listDevHarborEgressAllowlists(harborId, RequestOptions.none());
    }

    /**
     * List every <code>EgressAllowlist</code> in a harbor's workstation namespace.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<EgressAllowlistResponse>> listDevHarborEgressAllowlists(
            final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeListDevHarborEgressAllowlists(harborId, requestOptions).sendAsync();
    }

    /**
     * Create a new <code>EgressAllowlist</code> in a harbor's workstation namespace.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param createOrUpdateEgressAllowlistRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<EgressAllowlistResponse> createDevHarborEgressAllowlist(
            final UUID harborId,
            final CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest) {
        return createDevHarborEgressAllowlist(
                harborId, createOrUpdateEgressAllowlistRequest, RequestOptions.none());
    }

    /**
     * Create a new <code>EgressAllowlist</code> in a harbor's workstation namespace.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param createOrUpdateEgressAllowlistRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EgressAllowlistResponse> createDevHarborEgressAllowlist(
            final UUID harborId,
            final CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateDevHarborEgressAllowlist(
                        harborId, createOrUpdateEgressAllowlistRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Get a single <code>EgressAllowlist</code> by name.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<EgressAllowlistResponse> retrieveDevHarborEgressAllowlist(
            final UUID harborId, final String name) {
        return retrieveDevHarborEgressAllowlist(harborId, name, RequestOptions.none());
    }

    /**
     * Get a single <code>EgressAllowlist</code> by name.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EgressAllowlistResponse> retrieveDevHarborEgressAllowlist(
            final UUID harborId, final String name, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDevHarborEgressAllowlist(harborId, name, requestOptions)
                .sendAsync();
    }

    /**
     * Replace an existing <code>EgressAllowlist</code>'s <code>display_name</code>/<code>
     * description</code>/<code>fqdns</code>. The name (<code>{name}</code> path segment) is
     * immutable.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param createOrUpdateEgressAllowlistRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<EgressAllowlistResponse> updateDevHarborEgressAllowlist(
            final UUID harborId,
            final String name,
            final CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest) {
        return updateDevHarborEgressAllowlist(
                harborId, name, createOrUpdateEgressAllowlistRequest, RequestOptions.none());
    }

    /**
     * Replace an existing <code>EgressAllowlist</code>'s <code>display_name</code>/<code>
     * description</code>/<code>fqdns</code>. The name (<code>{name}</code> path segment) is
     * immutable.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param createOrUpdateEgressAllowlistRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EgressAllowlistResponse> updateDevHarborEgressAllowlist(
            final UUID harborId,
            final String name,
            final CreateOrUpdateEgressAllowlistRequest createOrUpdateEgressAllowlistRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateDevHarborEgressAllowlist(
                        harborId, name, createOrUpdateEgressAllowlistRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Delete an <code>EgressAllowlist</code> by name. Not idempotent: 404 if it does not exist
     * (unlike most CRD deletes in this module) so a caller removing a workstation's reference can
     * distinguish "already gone" from a typo.
     *
     * <p>Refuses (409) when a <code>DevWorkstation</code> or <code>ForgejoRunner</code> still
     * references this name: deleting it out from under them used to be silent — the CR kept the
     * dangling name, the operator narrowed the egress policy without telling anyone, and PATCHing
     * the workload to fix it hit the very existence check this delete should have applied. The 409
     * body's <code>fields</code> names every still-referencing resource as <code>
     * "workstation:&lt;name&gt;"</code> / <code>"runner:&lt;name&gt;"</code>.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDevHarborEgressAllowlist(
            final UUID harborId, final String name) {
        return deleteDevHarborEgressAllowlist(harborId, name, RequestOptions.none());
    }

    /**
     * Delete an <code>EgressAllowlist</code> by name. Not idempotent: 404 if it does not exist
     * (unlike most CRD deletes in this module) so a caller removing a workstation's reference can
     * distinguish "already gone" from a typo.
     *
     * <p>Refuses (409) when a <code>DevWorkstation</code> or <code>ForgejoRunner</code> still
     * references this name: deleting it out from under them used to be silent — the CR kept the
     * dangling name, the operator narrowed the egress policy without telling anyone, and PATCHing
     * the workload to fix it hit the very existence check this delete should have applied. The 409
     * body's <code>fields</code> names every still-referencing resource as <code>
     * "workstation:&lt;name&gt;"</code> / <code>"runner:&lt;name&gt;"</code>.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDevHarborEgressAllowlist(
            final UUID harborId, final String name, final RequestOptions requestOptions) {
        return sync.exchangeDeleteDevHarborEgressAllowlist(harborId, name, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List every <code>EgressAllowlist</code> in a harbor's workstation namespace.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<EgressAllowlistResponse>>>
                listDevHarborEgressAllowlists(final UUID harborId) {
            return listDevHarborEgressAllowlists(harborId, RequestOptions.none());
        }

        /**
         * List every <code>EgressAllowlist</code> in a harbor's workstation namespace.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<EgressAllowlistResponse>>>
                listDevHarborEgressAllowlists(
                        final UUID harborId, final RequestOptions requestOptions) {
            return sync.exchangeListDevHarborEgressAllowlists(harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Create a new <code>EgressAllowlist</code> in a harbor's workstation namespace.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param createOrUpdateEgressAllowlistRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressAllowlistResponse>>
                createDevHarborEgressAllowlist(
                        final UUID harborId,
                        final CreateOrUpdateEgressAllowlistRequest
                                createOrUpdateEgressAllowlistRequest) {
            return createDevHarborEgressAllowlist(
                    harborId, createOrUpdateEgressAllowlistRequest, RequestOptions.none());
        }

        /**
         * Create a new <code>EgressAllowlist</code> in a harbor's workstation namespace.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param createOrUpdateEgressAllowlistRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressAllowlistResponse>>
                createDevHarborEgressAllowlist(
                        final UUID harborId,
                        final CreateOrUpdateEgressAllowlistRequest
                                createOrUpdateEgressAllowlistRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeCreateDevHarborEgressAllowlist(
                            harborId, createOrUpdateEgressAllowlistRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get a single <code>EgressAllowlist</code> by name.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressAllowlistResponse>>
                retrieveDevHarborEgressAllowlist(final UUID harborId, final String name) {
            return retrieveDevHarborEgressAllowlist(harborId, name, RequestOptions.none());
        }

        /**
         * Get a single <code>EgressAllowlist</code> by name.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressAllowlistResponse>>
                retrieveDevHarborEgressAllowlist(
                        final UUID harborId,
                        final String name,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDevHarborEgressAllowlist(harborId, name, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Replace an existing <code>EgressAllowlist</code>'s <code>display_name</code>/<code>
         * description</code>/<code>fqdns</code>. The name (<code>{name}</code> path segment) is
         * immutable.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param createOrUpdateEgressAllowlistRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressAllowlistResponse>>
                updateDevHarborEgressAllowlist(
                        final UUID harborId,
                        final String name,
                        final CreateOrUpdateEgressAllowlistRequest
                                createOrUpdateEgressAllowlistRequest) {
            return updateDevHarborEgressAllowlist(
                    harborId, name, createOrUpdateEgressAllowlistRequest, RequestOptions.none());
        }

        /**
         * Replace an existing <code>EgressAllowlist</code>'s <code>display_name</code>/<code>
         * description</code>/<code>fqdns</code>. The name (<code>{name}</code> path segment) is
         * immutable.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param createOrUpdateEgressAllowlistRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EgressAllowlistResponse>>
                updateDevHarborEgressAllowlist(
                        final UUID harborId,
                        final String name,
                        final CreateOrUpdateEgressAllowlistRequest
                                createOrUpdateEgressAllowlistRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateDevHarborEgressAllowlist(
                            harborId, name, createOrUpdateEgressAllowlistRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Delete an <code>EgressAllowlist</code> by name. Not idempotent: 404 if it does not exist
         * (unlike most CRD deletes in this module) so a caller removing a workstation's reference
         * can distinguish "already gone" from a typo.
         *
         * <p>Refuses (409) when a <code>DevWorkstation</code> or <code>ForgejoRunner</code> still
         * references this name: deleting it out from under them used to be silent — the CR kept the
         * dangling name, the operator narrowed the egress policy without telling anyone, and
         * PATCHing the workload to fix it hit the very existence check this delete should have
         * applied. The 409 body's <code>fields</code> names every still-referencing resource as
         * <code>"workstation:&lt;name&gt;"</code> / <code>"runner:&lt;name&gt;"</code>.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDevHarborEgressAllowlist(
                final UUID harborId, final String name) {
            return deleteDevHarborEgressAllowlist(harborId, name, RequestOptions.none());
        }

        /**
         * Delete an <code>EgressAllowlist</code> by name. Not idempotent: 404 if it does not exist
         * (unlike most CRD deletes in this module) so a caller removing a workstation's reference
         * can distinguish "already gone" from a typo.
         *
         * <p>Refuses (409) when a <code>DevWorkstation</code> or <code>ForgejoRunner</code> still
         * references this name: deleting it out from under them used to be silent — the CR kept the
         * dangling name, the operator narrowed the egress policy without telling anyone, and
         * PATCHing the workload to fix it hit the very existence check this delete should have
         * applied. The 409 body's <code>fields</code> names every still-referencing resource as
         * <code>"workstation:&lt;name&gt;"</code> / <code>"runner:&lt;name&gt;"</code>.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDevHarborEgressAllowlist(
                final UUID harborId, final String name, final RequestOptions requestOptions) {
            return sync.exchangeDeleteDevHarborEgressAllowlist(harborId, name, requestOptions)
                    .sendRawAsync();
        }
    }
}
