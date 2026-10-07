// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.TrinoConnectorDescriptorResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code trino_connectors} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class TrinoConnectorsAsync {
    private final TrinoConnectors sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public TrinoConnectorsAsync(TrinoConnectors sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/trino/connectors}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<TrinoConnectorDescriptorResponse>>
            listOrganizationTrinoConnectors(final UUID organizationId) {
        return listOrganizationTrinoConnectors(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/trino/connectors}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<TrinoConnectorDescriptorResponse>>
            listOrganizationTrinoConnectors(
                    final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationTrinoConnectors(organizationId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/trino/connectors}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<TrinoConnectorDescriptorResponse>>>
                listOrganizationTrinoConnectors(final UUID organizationId) {
            return listOrganizationTrinoConnectors(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/trino/connectors}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<TrinoConnectorDescriptorResponse>>>
                listOrganizationTrinoConnectors(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationTrinoConnectors(organizationId, requestOptions)
                    .sendRawAsync();
        }
    }
}
