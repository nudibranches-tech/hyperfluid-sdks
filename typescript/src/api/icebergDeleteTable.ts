// this file is @generated

import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The iceberg delete table operations, reached through the client's `icebergDeleteTable`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class IcebergDeleteTable {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Drops an Iceberg table and removes every trace of it the console owns:
   * the Trino table itself, the declarative `TrinoTable` CRD (when the table
   * was declared rather than ad-hoc) and the DB metadata row.
   *
   * Addressed by `(schema_name, table_name)` rather than a UUID because the
   * list endpoint synthesizes rows for CRD-declared tables that have no DB
   * row yet — those carry a nil id and would be undeletable by id.
   *
   * The `DROP TABLE` runs first, as the user, so Trino/OPA enforce the
   * caller's own privileges and a permission failure aborts before anything
   * is unwound. The CRD is force-removed afterwards: its finalizer only
   * drops the table when `reclaimPolicy: Delete`, and the table is already
   * gone by then either way.
   *
   * That ordering is deliberate but not atomic: if the CRD removal fails
   * after the DROP succeeded, the declaration outlives the table and the
   * operator's drift reconciler recreates it *empty* within one
   * `DRIFT_CHECK_INTERVAL`. The error message says so, because the user has
   * to delete the `TrinoTable` object to make it stick. The reverse order
   * would be worse: a caller whom OPA then refuses would have stripped the
   * declaration off a table that is still standing, turning a governed table
   * into an unmanaged one without ever holding the privilege to drop it.
   */
  public deleteDataContainerIcebergSchemaTable(
    dataContainerId: string,
    schemaName: string,
    tableName: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}/tables/{table_name}"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setPathParam("schema_name", schemaName);
    request.setPathParam("table_name", tableName);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
