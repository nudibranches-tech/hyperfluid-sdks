// this file is @generated

import {
  type CreateManagedPostgresqlCrdRequestBody,
  CreateManagedPostgresqlCrdRequestBodySerializer,
} from "../models/createManagedPostgresqlCrdRequestBody.js";
import {
  type ManagedPostgresqlResponse,
  ManagedPostgresqlResponseSerializer,
} from "../models/managedPostgresqlResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface ManagedPostgreSqLsHarborsManagedPostgresqlsListOptions {
  /**
   * Keep only the resource with this exact slug (case-sensitive). Absent:
   * no slug filter.
   */
  slug?: string | undefined;
}

/**
 * The managed postgre sq ls harbors managed postgresqls operations, reached through the client's `managedPostgreSqLs.harbors.managedPostgresqls`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ManagedPostgreSqLsHarborsManagedPostgresqls {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls`. */
  public list(
    organizationId: string,
    harborId: string,
    options?: ManagedPostgreSqLsHarborsManagedPostgresqlsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ManagedPostgresqlResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("slug", options?.slug);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ManagedPostgresqlResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd`. */
  public createCrd(
    organizationId: string,
    harborId: string,
    createManagedPostgresqlCrdRequestBody: CreateManagedPostgresqlCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<ManagedPostgresqlResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateManagedPostgresqlCrdRequestBodySerializer.serialize(
        createManagedPostgresqlCrdRequestBody
      )
    );
    return request.send(
      this.requestCtx,
      ManagedPostgresqlResponseSerializer.parse,
      requestOptions
    );
  }
}
