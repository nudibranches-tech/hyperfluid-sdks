// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.NetworkMapResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code network_map} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class NetworkMapAsync {
    private final NetworkMap sync;
    private final WithRawResponse withRawResponse;

    private final NetworkMapEdgesAsync edges;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public NetworkMapAsync(NetworkMap sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.edges = new NetworkMapEdgesAsync(sync.edges());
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
     * The {@code edges} operations.
     *
     * @return the operations
     */
    public NetworkMapEdgesAsync edges() {
        return edges;
    }

    /**
     * The network map of an environment: what talks to what, in both directions, forwarded and
     * dropped, with the external network at the edge of it.
     *
     * <p>With <code>resource_kind</code> and <code>resource_name</code>, only the edges of that
     * resource. <code>collector</code> says whether the map can be trusted to be complete: an empty
     * map with an <code>unavailable</code> or <code>disabled</code> collector is an unobserved
     * network, not a quiet one.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<NetworkMapResponse> retrieve(
            final UUID organizationId, final UUID harborId) {
        return retrieve(
                organizationId, harborId, NetworkMapRetrieveOptions.none(), RequestOptions.none());
    }

    /**
     * The network map of an environment: what talks to what, in both directions, forwarded and
     * dropped, with the external network at the edge of it.
     *
     * <p>With <code>resource_kind</code> and <code>resource_name</code>, only the edges of that
     * resource. <code>collector</code> says whether the map can be trusted to be complete: an empty
     * map with an <code>unavailable</code> or <code>disabled</code> collector is an unobserved
     * network, not a quiet one.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<NetworkMapResponse> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final NetworkMapRetrieveOptions options) {
        return retrieve(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * The network map of an environment: what talks to what, in both directions, forwarded and
     * dropped, with the external network at the edge of it.
     *
     * <p>With <code>resource_kind</code> and <code>resource_name</code>, only the edges of that
     * resource. <code>collector</code> says whether the map can be trusted to be complete: an empty
     * map with an <code>unavailable</code> or <code>disabled</code> collector is an unobserved
     * network, not a quiet one.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<NetworkMapResponse> retrieve(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return retrieve(organizationId, harborId, NetworkMapRetrieveOptions.none(), requestOptions);
    }

    /**
     * The network map of an environment: what talks to what, in both directions, forwarded and
     * dropped, with the external network at the edge of it.
     *
     * <p>With <code>resource_kind</code> and <code>resource_name</code>, only the edges of that
     * resource. <code>collector</code> says whether the map can be trusted to be complete: an empty
     * map with an <code>unavailable</code> or <code>disabled</code> collector is an unobserved
     * network, not a quiet one.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<NetworkMapResponse> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final NetworkMapRetrieveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code edges} operations.
         *
         * @return the operations
         */
        public NetworkMapEdgesAsync.WithRawResponse edges() {
            return NetworkMapAsync.this.edges.withRawResponse();
        }

        /**
         * The network map of an environment: what talks to what, in both directions, forwarded and
         * dropped, with the external network at the edge of it.
         *
         * <p>With <code>resource_kind</code> and <code>resource_name</code>, only the edges of that
         * resource. <code>collector</code> says whether the map can be trusted to be complete: an
         * empty map with an <code>unavailable</code> or <code>disabled</code> collector is an
         * unobserved network, not a quiet one.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NetworkMapResponse>> retrieve(
                final UUID organizationId, final UUID harborId) {
            return retrieve(
                    organizationId,
                    harborId,
                    NetworkMapRetrieveOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The network map of an environment: what talks to what, in both directions, forwarded and
         * dropped, with the external network at the edge of it.
         *
         * <p>With <code>resource_kind</code> and <code>resource_name</code>, only the edges of that
         * resource. <code>collector</code> says whether the map can be trusted to be complete: an
         * empty map with an <code>unavailable</code> or <code>disabled</code> collector is an
         * unobserved network, not a quiet one.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NetworkMapResponse>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final NetworkMapRetrieveOptions options) {
            return retrieve(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * The network map of an environment: what talks to what, in both directions, forwarded and
         * dropped, with the external network at the edge of it.
         *
         * <p>With <code>resource_kind</code> and <code>resource_name</code>, only the edges of that
         * resource. <code>collector</code> says whether the map can be trusted to be complete: an
         * empty map with an <code>unavailable</code> or <code>disabled</code> collector is an
         * unobserved network, not a quiet one.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NetworkMapResponse>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return retrieve(
                    organizationId, harborId, NetworkMapRetrieveOptions.none(), requestOptions);
        }

        /**
         * The network map of an environment: what talks to what, in both directions, forwarded and
         * dropped, with the external network at the edge of it.
         *
         * <p>With <code>resource_kind</code> and <code>resource_name</code>, only the edges of that
         * resource. <code>collector</code> says whether the map can be trusted to be complete: an
         * empty map with an <code>unavailable</code> or <code>disabled</code> collector is an
         * unobserved network, not a quiet one.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NetworkMapResponse>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final NetworkMapRetrieveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
