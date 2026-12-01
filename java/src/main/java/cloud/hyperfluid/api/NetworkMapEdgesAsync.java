// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.EdgeActionBody;
import cloud.hyperfluid.models.EdgeActionResponse;
import cloud.hyperfluid.models.EdgeTrafficResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code network_map.edges} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class NetworkMapEdgesAsync {
    private final NetworkMapEdges sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public NetworkMapEdgesAsync(NetworkMapEdges sync) {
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
     * Cut an edge: revoke the access it represents.
     *
     * <p>Writes the cut on the Hyperfluid object that declares the access (a <code>ContainerApp
     * </code>'s public ingress or internet egress, a <code>ServiceLink</code>); the operator
     * reconciles it. Needs the write permission on that resource.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param edgeId the {@code edge_id} path parameter
     * @param edgeActionBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<EdgeActionResponse> cut(
            final UUID organizationId,
            final UUID harborId,
            final UUID edgeId,
            final EdgeActionBody edgeActionBody) {
        return cut(organizationId, harborId, edgeId, edgeActionBody, RequestOptions.none());
    }

    /**
     * Cut an edge: revoke the access it represents.
     *
     * <p>Writes the cut on the Hyperfluid object that declares the access (a <code>ContainerApp
     * </code>'s public ingress or internet egress, a <code>ServiceLink</code>); the operator
     * reconciles it. Needs the write permission on that resource.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param edgeId the {@code edge_id} path parameter
     * @param edgeActionBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EdgeActionResponse> cut(
            final UUID organizationId,
            final UUID harborId,
            final UUID edgeId,
            final EdgeActionBody edgeActionBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCut(organizationId, harborId, edgeId, edgeActionBody, requestOptions)
                .sendAsync();
    }

    /**
     * Restore a cut edge: bring the access back.
     *
     * <p>A cut a platform administrator made cannot be restored by the organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param edgeId the {@code edge_id} path parameter
     * @param edgeActionBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<EdgeActionResponse> restore(
            final UUID organizationId,
            final UUID harborId,
            final UUID edgeId,
            final EdgeActionBody edgeActionBody) {
        return restore(organizationId, harborId, edgeId, edgeActionBody, RequestOptions.none());
    }

    /**
     * Restore a cut edge: bring the access back.
     *
     * <p>A cut a platform administrator made cannot be restored by the organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param edgeId the {@code edge_id} path parameter
     * @param edgeActionBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EdgeActionResponse> restore(
            final UUID organizationId,
            final UUID harborId,
            final UUID edgeId,
            final EdgeActionBody edgeActionBody,
            final RequestOptions requestOptions) {
        return sync.exchangeRestore(
                        organizationId, harborId, edgeId, edgeActionBody, requestOptions)
                .sendAsync();
    }

    /**
     * The traffic of one edge over a window: forwarded and dropped flows a second, their totals,
     * and why flows were dropped. <code>scope</code> says what the series count: <code>pair</code>
     * when both ends are workloads, <code>source_to_world</code> for an app's flows to the
     * internet, and <code>unsupported</code> (an empty series) when an end cannot be named to the
     * caller. <code>available: false</code> means the metrics store did not answer, which is not
     * the same as no traffic.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param edgeId the {@code edge_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<EdgeTrafficResponse> retrieveTraffic(
            final UUID organizationId, final UUID harborId, final UUID edgeId) {
        return retrieveTraffic(
                organizationId,
                harborId,
                edgeId,
                NetworkMapEdgesRetrieveTrafficOptions.none(),
                RequestOptions.none());
    }

    /**
     * The traffic of one edge over a window: forwarded and dropped flows a second, their totals,
     * and why flows were dropped. <code>scope</code> says what the series count: <code>pair</code>
     * when both ends are workloads, <code>source_to_world</code> for an app's flows to the
     * internet, and <code>unsupported</code> (an empty series) when an end cannot be named to the
     * caller. <code>available: false</code> means the metrics store did not answer, which is not
     * the same as no traffic.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param edgeId the {@code edge_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<EdgeTrafficResponse> retrieveTraffic(
            final UUID organizationId,
            final UUID harborId,
            final UUID edgeId,
            final NetworkMapEdgesRetrieveTrafficOptions options) {
        return retrieveTraffic(organizationId, harborId, edgeId, options, RequestOptions.none());
    }

    /**
     * The traffic of one edge over a window: forwarded and dropped flows a second, their totals,
     * and why flows were dropped. <code>scope</code> says what the series count: <code>pair</code>
     * when both ends are workloads, <code>source_to_world</code> for an app's flows to the
     * internet, and <code>unsupported</code> (an empty series) when an end cannot be named to the
     * caller. <code>available: false</code> means the metrics store did not answer, which is not
     * the same as no traffic.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param edgeId the {@code edge_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EdgeTrafficResponse> retrieveTraffic(
            final UUID organizationId,
            final UUID harborId,
            final UUID edgeId,
            final RequestOptions requestOptions) {
        return retrieveTraffic(
                organizationId,
                harborId,
                edgeId,
                NetworkMapEdgesRetrieveTrafficOptions.none(),
                requestOptions);
    }

    /**
     * The traffic of one edge over a window: forwarded and dropped flows a second, their totals,
     * and why flows were dropped. <code>scope</code> says what the series count: <code>pair</code>
     * when both ends are workloads, <code>source_to_world</code> for an app's flows to the
     * internet, and <code>unsupported</code> (an empty series) when an end cannot be named to the
     * caller. <code>available: false</code> means the metrics store did not answer, which is not
     * the same as no traffic.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param edgeId the {@code edge_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EdgeTrafficResponse> retrieveTraffic(
            final UUID organizationId,
            final UUID harborId,
            final UUID edgeId,
            final NetworkMapEdgesRetrieveTrafficOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveTraffic(
                        organizationId, harborId, edgeId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Cut an edge: revoke the access it represents.
         *
         * <p>Writes the cut on the Hyperfluid object that declares the access (a <code>ContainerApp
         * </code>'s public ingress or internet egress, a <code>ServiceLink</code>); the operator
         * reconciles it. Needs the write permission on that resource.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param edgeId the {@code edge_id} path parameter
         * @param edgeActionBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EdgeActionResponse>> cut(
                final UUID organizationId,
                final UUID harborId,
                final UUID edgeId,
                final EdgeActionBody edgeActionBody) {
            return cut(organizationId, harborId, edgeId, edgeActionBody, RequestOptions.none());
        }

        /**
         * Cut an edge: revoke the access it represents.
         *
         * <p>Writes the cut on the Hyperfluid object that declares the access (a <code>ContainerApp
         * </code>'s public ingress or internet egress, a <code>ServiceLink</code>); the operator
         * reconciles it. Needs the write permission on that resource.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param edgeId the {@code edge_id} path parameter
         * @param edgeActionBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EdgeActionResponse>> cut(
                final UUID organizationId,
                final UUID harborId,
                final UUID edgeId,
                final EdgeActionBody edgeActionBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCut(
                            organizationId, harborId, edgeId, edgeActionBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Restore a cut edge: bring the access back.
         *
         * <p>A cut a platform administrator made cannot be restored by the organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param edgeId the {@code edge_id} path parameter
         * @param edgeActionBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EdgeActionResponse>> restore(
                final UUID organizationId,
                final UUID harborId,
                final UUID edgeId,
                final EdgeActionBody edgeActionBody) {
            return restore(organizationId, harborId, edgeId, edgeActionBody, RequestOptions.none());
        }

        /**
         * Restore a cut edge: bring the access back.
         *
         * <p>A cut a platform administrator made cannot be restored by the organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param edgeId the {@code edge_id} path parameter
         * @param edgeActionBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EdgeActionResponse>> restore(
                final UUID organizationId,
                final UUID harborId,
                final UUID edgeId,
                final EdgeActionBody edgeActionBody,
                final RequestOptions requestOptions) {
            return sync.exchangeRestore(
                            organizationId, harborId, edgeId, edgeActionBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The traffic of one edge over a window: forwarded and dropped flows a second, their
         * totals, and why flows were dropped. <code>scope</code> says what the series count: <code>
         * pair</code> when both ends are workloads, <code>source_to_world</code> for an app's flows
         * to the internet, and <code>unsupported</code> (an empty series) when an end cannot be
         * named to the caller. <code>available: false</code> means the metrics store did not
         * answer, which is not the same as no traffic.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param edgeId the {@code edge_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EdgeTrafficResponse>> retrieveTraffic(
                final UUID organizationId, final UUID harborId, final UUID edgeId) {
            return retrieveTraffic(
                    organizationId,
                    harborId,
                    edgeId,
                    NetworkMapEdgesRetrieveTrafficOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The traffic of one edge over a window: forwarded and dropped flows a second, their
         * totals, and why flows were dropped. <code>scope</code> says what the series count: <code>
         * pair</code> when both ends are workloads, <code>source_to_world</code> for an app's flows
         * to the internet, and <code>unsupported</code> (an empty series) when an end cannot be
         * named to the caller. <code>available: false</code> means the metrics store did not
         * answer, which is not the same as no traffic.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param edgeId the {@code edge_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EdgeTrafficResponse>> retrieveTraffic(
                final UUID organizationId,
                final UUID harborId,
                final UUID edgeId,
                final NetworkMapEdgesRetrieveTrafficOptions options) {
            return retrieveTraffic(
                    organizationId, harborId, edgeId, options, RequestOptions.none());
        }

        /**
         * The traffic of one edge over a window: forwarded and dropped flows a second, their
         * totals, and why flows were dropped. <code>scope</code> says what the series count: <code>
         * pair</code> when both ends are workloads, <code>source_to_world</code> for an app's flows
         * to the internet, and <code>unsupported</code> (an empty series) when an end cannot be
         * named to the caller. <code>available: false</code> means the metrics store did not
         * answer, which is not the same as no traffic.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param edgeId the {@code edge_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EdgeTrafficResponse>> retrieveTraffic(
                final UUID organizationId,
                final UUID harborId,
                final UUID edgeId,
                final RequestOptions requestOptions) {
            return retrieveTraffic(
                    organizationId,
                    harborId,
                    edgeId,
                    NetworkMapEdgesRetrieveTrafficOptions.none(),
                    requestOptions);
        }

        /**
         * The traffic of one edge over a window: forwarded and dropped flows a second, their
         * totals, and why flows were dropped. <code>scope</code> says what the series count: <code>
         * pair</code> when both ends are workloads, <code>source_to_world</code> for an app's flows
         * to the internet, and <code>unsupported</code> (an empty series) when an end cannot be
         * named to the caller. <code>available: false</code> means the metrics store did not
         * answer, which is not the same as no traffic.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param edgeId the {@code edge_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EdgeTrafficResponse>> retrieveTraffic(
                final UUID organizationId,
                final UUID harborId,
                final UUID edgeId,
                final NetworkMapEdgesRetrieveTrafficOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveTraffic(
                            organizationId, harborId, edgeId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
