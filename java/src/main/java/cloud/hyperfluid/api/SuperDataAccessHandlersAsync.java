// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.EffectiveDataAccessResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code super_data_access_handlers} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SuperDataAccessHandlersAsync {
    private final SuperDataAccessHandlers sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SuperDataAccessHandlersAsync(SuperDataAccessHandlers sync) {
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
     * What the caller may do on a table, and why not where they may not.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param catalog the {@code catalog} required parameter
     * @param schema the {@code schema} required parameter
     * @param table the {@code table} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<EffectiveDataAccessResponse> retrieveOrgDataDockDataAccessEffective(
            final UUID organizationId,
            final UUID dataDockId,
            final String catalog,
            final String schema,
            final String table) {
        return retrieveOrgDataDockDataAccessEffective(
                organizationId, dataDockId, catalog, schema, table, RequestOptions.none());
    }

    /**
     * What the caller may do on a table, and why not where they may not.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param catalog the {@code catalog} required parameter
     * @param schema the {@code schema} required parameter
     * @param table the {@code table} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EffectiveDataAccessResponse> retrieveOrgDataDockDataAccessEffective(
            final UUID organizationId,
            final UUID dataDockId,
            final String catalog,
            final String schema,
            final String table,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrgDataDockDataAccessEffective(
                        organizationId, dataDockId, catalog, schema, table, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * What the caller may do on a table, and why not where they may not.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param catalog the {@code catalog} required parameter
         * @param schema the {@code schema} required parameter
         * @param table the {@code table} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EffectiveDataAccessResponse>>
                retrieveOrgDataDockDataAccessEffective(
                        final UUID organizationId,
                        final UUID dataDockId,
                        final String catalog,
                        final String schema,
                        final String table) {
            return retrieveOrgDataDockDataAccessEffective(
                    organizationId, dataDockId, catalog, schema, table, RequestOptions.none());
        }

        /**
         * What the caller may do on a table, and why not where they may not.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param catalog the {@code catalog} required parameter
         * @param schema the {@code schema} required parameter
         * @param table the {@code table} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EffectiveDataAccessResponse>>
                retrieveOrgDataDockDataAccessEffective(
                        final UUID organizationId,
                        final UUID dataDockId,
                        final String catalog,
                        final String schema,
                        final String table,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrgDataDockDataAccessEffective(
                            organizationId, dataDockId, catalog, schema, table, requestOptions)
                    .sendRawAsync();
        }
    }
}
