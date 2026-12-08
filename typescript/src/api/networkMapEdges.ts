// this file is @generated

import {
  type EdgeActionBody,
  EdgeActionBodySerializer,
} from "../models/edgeActionBody.js";
import {
  type EdgeActionResponse,
  EdgeActionResponseSerializer,
} from "../models/edgeActionResponse.js";
import {
  type EdgeTrafficResponse,
  EdgeTrafficResponseSerializer,
} from "../models/edgeTrafficResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieveTraffic`. */
export interface NetworkMapEdgesRetrieveTrafficOptions {
  /**
   * The window, in seconds: 3600, 86400 (the default), 604800 or 2592000
   * (30 days, the metrics retention). Anything else is a 400.
   */
  sinceSecs?: number | undefined;
}

/**
 * The network map edges operations, reached through the client's `networkMap.edges`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class NetworkMapEdges {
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

  /**
   * The traffic of one edge over a window: forwarded and dropped flows a second,
   * their totals, and why flows were dropped.
   *
   * `scope` says what the series count: `pair` when both ends are workloads,
   * `source_to_world` for an app's flows to the internet, and `unsupported` (an
   * empty series) when an end cannot be named to the caller. `available: false`
   * means the metrics store did not answer, which is not the same as no traffic.
   */
  public retrieveTraffic(
    organizationId: string,
    harborId: string,
    edgeId: string,
    options?: NetworkMapEdgesRetrieveTrafficOptions,
    requestOptions?: RequestOptions
  ): APIPromise<EdgeTrafficResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-map/edges/{edge_id}/traffic"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("edge_id", edgeId, "simple", false);
    request.setQueryParam("since_secs", options?.sinceSecs);
    return request.send(
      this.requestCtx,
      EdgeTrafficResponseSerializer.parse,
      requestOptions
    );
  }
}
