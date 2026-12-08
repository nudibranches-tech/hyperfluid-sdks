// this file is @generated

import type { NetworkDirection } from "../models/networkDirection.js";
import {
  type NetworkMapResponse,
  NetworkMapResponseSerializer,
} from "../models/networkMapResponse.js";
import type { NetworkVerdict } from "../models/networkVerdict.js";
import { NetworkMapEdges } from "./networkMapEdges.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieve`. */
export interface NetworkMapRetrieveOptions {
  /**
   * Edges seen within this many seconds. Default 30 days; from 60 seconds to
   * the retention (90 days), anything else is a 400.
   */
  sinceSecs?: number | undefined;
  direction?: NetworkDirection | undefined;
  verdict?: NetworkVerdict | undefined;
  /** Only the edges with an external peer at one end. */
  externalOnly?: boolean | undefined;
  /**
   * Only the edges of this resource (with `resource_name`): its kind, as the
   * nodes name it (`ContainerApp`, `ManagedPostgreSQL`, `HfVirtualMachine`…).
   */
  resourceKind?: string | undefined;
  resourceName?: string | undefined;
  /**
   * Adds the declared links that no observed edge matches, as edges with
   * `observed: false`. Default `false`. Honoured only for a caller who holds
   * `ServiceLinkRead` on the environment, and only without `verdict` or
   * `external_only`, and with `direction` unset or `internal`.
   */
  includeDeclared?: boolean | undefined;
}

/**
 * The network map operations, reached through the client's `networkMap`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class NetworkMap {
  private _edges?: NetworkMapEdges;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The edges operations. */
  public get edges(): NetworkMapEdges {
    this._edges ??= new NetworkMapEdges(this.requestCtx);
    return this._edges;
  }

  /**
   * The network map of an environment: what talks to what, in both directions,
   * forwarded and dropped, with the external network at the edge of it.
   *
   * With `resource_kind` and `resource_name`, only the edges of that resource.
   * `collector` says whether the map can be trusted to be complete: an empty map
   * with an `unavailable` or `disabled` collector is an unobserved network, not
   * a quiet one.
   */
  public retrieve(
    organizationId: string,
    harborId: string,
    options?: NetworkMapRetrieveOptions,
    requestOptions?: RequestOptions
  ): APIPromise<NetworkMapResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-map"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("since_secs", options?.sinceSecs);
    request.setQueryParam("direction", options?.direction);
    request.setQueryParam("verdict", options?.verdict);
    request.setQueryParam("external_only", options?.externalOnly);
    request.setQueryParam("resource_kind", options?.resourceKind);
    request.setQueryParam("resource_name", options?.resourceName);
    request.setQueryParam("include_declared", options?.includeDeclared);
    return request.send(
      this.requestCtx,
      NetworkMapResponseSerializer.parse,
      requestOptions
    );
  }
}
