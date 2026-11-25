// this file is @generated

import {
  type EdgeActionBody,
  EdgeActionBodySerializer,
} from "../models/edgeActionBody.js";
import {
  type EdgeActionResponse,
  EdgeActionResponseSerializer,
} from "../models/edgeActionResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The network map edges operations, reached through the client's `networkMap.edges`. */
export class NetworkMapEdges {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Cut an edge: revoke the access it represents.
   *
   * Writes the cut on the Hyperfluid object that declares the access (a
   * `ContainerApp`'s public ingress or internet egress, a `ServiceLink`); the
   * operator reconciles it. Needs the write permission on that resource.
   */
  public cut(
    organizationId: string,
    harborId: string,
    edgeId: string,
    edgeActionBody: EdgeActionBody,
    requestOptions?: RequestOptions
  ): APIPromise<EdgeActionResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-map/edges/{edge_id}/cut"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("edge_id", edgeId, "simple", false);
    request.setBody(EdgeActionBodySerializer.serialize(edgeActionBody));
    return request.send(
      this.requestCtx,
      EdgeActionResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Restore a cut edge: bring the access back.
   *
   * A cut a platform administrator made cannot be restored by the organization.
   */
  public restore(
    organizationId: string,
    harborId: string,
    edgeId: string,
    edgeActionBody: EdgeActionBody,
    requestOptions?: RequestOptions
  ): APIPromise<EdgeActionResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-map/edges/{edge_id}/restore"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("edge_id", edgeId, "simple", false);
    request.setBody(EdgeActionBodySerializer.serialize(edgeActionBody));
    return request.send(
      this.requestCtx,
      EdgeActionResponseSerializer.parse,
      requestOptions
    );
  }
}
