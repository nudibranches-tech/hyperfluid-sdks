// this file is @generated

import {
  type TrinoConnectorDescriptorResponse,
  TrinoConnectorDescriptorResponseSerializer,
} from "../models/trinoConnectorDescriptorResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The trino connectors operations, reached through the client's `trinoConnectors`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class TrinoConnectors {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/trino/connectors`. */
  public listOrganizationTrinoConnectors(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<TrinoConnectorDescriptorResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/trino/connectors"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          TrinoConnectorDescriptorResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
