// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code iceberg_delete_table} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class IcebergDeleteTable {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public IcebergDeleteTable(HyperfluidHttpClient client) {
        this.client = client;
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
     */
    public void deleteDataContainerIcebergSchemaTable(
            final UUID dataContainerId, final String schemaName, final String tableName) {
        deleteDataContainerIcebergSchemaTable(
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
     */
    public void deleteDataContainerIcebergSchemaTable(
            final UUID dataContainerId,
            final String schemaName,
            final String tableName,
            final RequestOptions requestOptions) {
        exchangeDeleteDataContainerIcebergSchemaTable(
                        dataContainerId, schemaName, tableName, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteDataContainerIcebergSchemaTable(
            final UUID dataContainerId,
            final String schemaName,
            final String tableName,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        Objects.requireNonNull(schemaName, "schema_name");
        Objects.requireNonNull(tableName, "table_name");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-containers/iceberg")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_container_id",
                                        Utils.encodePathParam(
                                                "data_container_id",
                                                dataContainerId,
                                                "simple",
                                                false)))
                        .addPathSegments("schemas")
                        .addPathSegment(Utils.pathSegment("schema_name", schemaName))
                        .addPathSegments("tables")
                        .addPathSegment(Utils.pathSegment("table_name", tableName))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDataContainerIcebergSchemaTable(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDataContainerIcebergSchemaTable(
                final UUID dataContainerId,
                final String schemaName,
                final String tableName,
                final RequestOptions requestOptions) {
            return IcebergDeleteTable.this
                    .exchangeDeleteDataContainerIcebergSchemaTable(
                            dataContainerId, schemaName, tableName, requestOptions)
                    .sendRaw();
        }
    }
}
