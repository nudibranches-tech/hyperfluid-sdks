// this file is @generated

import {
  type EffectiveDataAccessResponse,
  EffectiveDataAccessResponseSerializer,
} from "../models/effectiveDataAccessResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieveOrgDataDockDataAccessEffective`. */
export interface SuperDataAccessHandlersRetrieveOrgDataDockDataAccessEffectiveOptions {
  /** Trino catalog name. */
  catalog: string;
  /** Schema name inside the catalog. */
  schema: string;
  /** Table name inside the schema. */
  table: string;
}

/**
 * The super data access handlers operations, reached through the client's `superDataAccessHandlers`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class SuperDataAccessHandlers {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** What the caller may do on a table, and why not where they may not. */
  public retrieveOrgDataDockDataAccessEffective(
    organizationId: string,
    dataDockId: string,
    options: SuperDataAccessHandlersRetrieveOrgDataDockDataAccessEffectiveOptions,
    requestOptions?: RequestOptions
  ): APIPromise<EffectiveDataAccessResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/data-docks/{data_dock_id}/data-access/effective"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    request.setQueryParam("catalog", options.catalog);
    request.setQueryParam("schema", options.schema);
    request.setQueryParam("table", options.table);
    return request.send(
      this.requestCtx,
      EffectiveDataAccessResponseSerializer.parse,
      requestOptions
    );
  }
}
