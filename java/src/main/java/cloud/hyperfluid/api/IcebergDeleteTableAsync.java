// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code iceberg_delete_table} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class IcebergDeleteTableAsync {
    private final IcebergDeleteTable sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public IcebergDeleteTableAsync(IcebergDeleteTable sync) {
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
     * Drops an Iceberg table and removes every trace of it the console owns: the Trino table
     * itself, the declarative <code>TrinoTable</code> CRD (when the table was declared rather than
     * ad-hoc) and the DB metadata row.
     *
     * <p>Addressed by <code>(schema_name, table_name)</code> rather than a UUID because the list
     * endpoint synthesizes rows for CRD-declared tables that have no DB row yet — those carry a nil
     * id and would be undeletable by id.
     *
     * <p>The <code>DROP TABLE</code> runs first, as the user, so Trino/OPA enforce the caller's own
     * privileges and a permission failure aborts before anything is unwound. The CRD is
     * force-removed afterwards: its finalizer only drops the table when <code>reclaimPolicy: Delete
     * </code>, and the table is already gone by then either way.
     *
     * <p>That ordering is deliberate but not atomic: if the CRD removal fails after the DROP
     * succeeded, the declaration outlives the table and the operator's drift reconciler recreates
     * it *empty* within one <code>DRIFT_CHECK_INTERVAL</code>. The error message says so, because
     * the user has to delete the <code>TrinoTable</code> object to make it stick. The reverse order
     * would be worse: a caller whom OPA then refuses would have stripped the declaration off a
     * table that is still standing, turning a governed table into an unmanaged one without ever
     * holding the privilege to drop it.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaName the {@code schema_name} path parameter
     * @param tableName the {@code table_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDataContainerIcebergSchemaTable(
            final UUID dataContainerId, final String schemaName, final String tableName) {
        return deleteDataContainerIcebergSchemaTable(
                dataContainerId, schemaName, tableName, RequestOptions.none());
    }

    /**
     * Drops an Iceberg table and removes every trace of it the console owns: the Trino table
     * itself, the declarative <code>TrinoTable</code> CRD (when the table was declared rather than
     * ad-hoc) and the DB metadata row.
     *
     * <p>Addressed by <code>(schema_name, table_name)</code> rather than a UUID because the list
     * endpoint synthesizes rows for CRD-declared tables that have no DB row yet — those carry a nil
     * id and would be undeletable by id.
     *
     * <p>The <code>DROP TABLE</code> runs first, as the user, so Trino/OPA enforce the caller's own
     * privileges and a permission failure aborts before anything is unwound. The CRD is
     * force-removed afterwards: its finalizer only drops the table when <code>reclaimPolicy: Delete
     * </code>, and the table is already gone by then either way.
     *
     * <p>That ordering is deliberate but not atomic: if the CRD removal fails after the DROP
     * succeeded, the declaration outlives the table and the operator's drift reconciler recreates
     * it *empty* within one <code>DRIFT_CHECK_INTERVAL</code>. The error message says so, because
     * the user has to delete the <code>TrinoTable</code> object to make it stick. The reverse order
     * would be worse: a caller whom OPA then refuses would have stripped the declaration off a
     * table that is still standing, turning a governed table into an unmanaged one without ever
     * holding the privilege to drop it.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaName the {@code schema_name} path parameter
     * @param tableName the {@code table_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDataContainerIcebergSchemaTable(
            final UUID dataContainerId,
            final String schemaName,
            final String tableName,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteDataContainerIcebergSchemaTable(
                        dataContainerId, schemaName, tableName, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Drops an Iceberg table and removes every trace of it the console owns: the Trino table
         * itself, the declarative <code>TrinoTable</code> CRD (when the table was declared rather
         * than ad-hoc) and the DB metadata row.
         *
         * <p>Addressed by <code>(schema_name, table_name)</code> rather than a UUID because the
         * list endpoint synthesizes rows for CRD-declared tables that have no DB row yet — those
         * carry a nil id and would be undeletable by id.
         *
         * <p>The <code>DROP TABLE</code> runs first, as the user, so Trino/OPA enforce the caller's
         * own privileges and a permission failure aborts before anything is unwound. The CRD is
         * force-removed afterwards: its finalizer only drops the table when <code>
         * reclaimPolicy: Delete</code>, and the table is already gone by then either way.
         *
         * <p>That ordering is deliberate but not atomic: if the CRD removal fails after the DROP
         * succeeded, the declaration outlives the table and the operator's drift reconciler
         * recreates it *empty* within one <code>DRIFT_CHECK_INTERVAL</code>. The error message says
         * so, because the user has to delete the <code>TrinoTable</code> object to make it stick.
         * The reverse order would be worse: a caller whom OPA then refuses would have stripped the
         * declaration off a table that is still standing, turning a governed table into an
         * unmanaged one without ever holding the privilege to drop it.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaName the {@code schema_name} path parameter
         * @param tableName the {@code table_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDataContainerIcebergSchemaTable(
                final UUID dataContainerId, final String schemaName, final String tableName) {
            return deleteDataContainerIcebergSchemaTable(
                    dataContainerId, schemaName, tableName, RequestOptions.none());
        }

        /**
         * Drops an Iceberg table and removes every trace of it the console owns: the Trino table
         * itself, the declarative <code>TrinoTable</code> CRD (when the table was declared rather
         * than ad-hoc) and the DB metadata row.
         *
         * <p>Addressed by <code>(schema_name, table_name)</code> rather than a UUID because the
         * list endpoint synthesizes rows for CRD-declared tables that have no DB row yet — those
         * carry a nil id and would be undeletable by id.
         *
         * <p>The <code>DROP TABLE</code> runs first, as the user, so Trino/OPA enforce the caller's
         * own privileges and a permission failure aborts before anything is unwound. The CRD is
         * force-removed afterwards: its finalizer only drops the table when <code>
         * reclaimPolicy: Delete</code>, and the table is already gone by then either way.
         *
         * <p>That ordering is deliberate but not atomic: if the CRD removal fails after the DROP
         * succeeded, the declaration outlives the table and the operator's drift reconciler
         * recreates it *empty* within one <code>DRIFT_CHECK_INTERVAL</code>. The error message says
         * so, because the user has to delete the <code>TrinoTable</code> object to make it stick.
         * The reverse order would be worse: a caller whom OPA then refuses would have stripped the
         * declaration off a table that is still standing, turning a governed table into an
         * unmanaged one without ever holding the privilege to drop it.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaName the {@code schema_name} path parameter
         * @param tableName the {@code table_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDataContainerIcebergSchemaTable(
                final UUID dataContainerId,
                final String schemaName,
                final String tableName,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteDataContainerIcebergSchemaTable(
                            dataContainerId, schemaName, tableName, requestOptions)
                    .sendRawAsync();
        }
    }
}
