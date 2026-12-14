// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ForeignAirflowConnectionsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code airflow_connections} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AirflowConnectionsAsync {
    private final AirflowConnections sync;
    private final WithRawResponse withRawResponse;

    private final AirflowConnectionsConnectionsAsync connections;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AirflowConnectionsAsync(AirflowConnections sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.connections = new AirflowConnectionsConnectionsAsync(sync.connections());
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
     * The {@code connections} operations.
     *
     * @return the operations
     */
    public AirflowConnectionsConnectionsAsync connections() {
        return connections;
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/airflows/{instance_id}/foreign-connections}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ForeignAirflowConnectionsResponse>
            listOrganizationAirflowForeignConnections(
                    final UUID organizationId, final UUID instanceId) {
        return listOrganizationAirflowForeignConnections(
                organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/airflows/{instance_id}/foreign-connections}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ForeignAirflowConnectionsResponse>
            listOrganizationAirflowForeignConnections(
                    final UUID organizationId,
                    final UUID instanceId,
                    final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationAirflowForeignConnections(
                        organizationId, instanceId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code connections} operations.
         *
         * @return the operations
         */
        public AirflowConnectionsConnectionsAsync.WithRawResponse connections() {
            return AirflowConnectionsAsync.this.connections.withRawResponse();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/airflows/{instance_id}/foreign-connections}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ForeignAirflowConnectionsResponse>>
                listOrganizationAirflowForeignConnections(
                        final UUID organizationId, final UUID instanceId) {
            return listOrganizationAirflowForeignConnections(
                    organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/airflows/{instance_id}/foreign-connections}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ForeignAirflowConnectionsResponse>>
                listOrganizationAirflowForeignConnections(
                        final UUID organizationId,
                        final UUID instanceId,
                        final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationAirflowForeignConnections(
                            organizationId, instanceId, requestOptions)
                    .sendRawAsync();
        }
    }
}
