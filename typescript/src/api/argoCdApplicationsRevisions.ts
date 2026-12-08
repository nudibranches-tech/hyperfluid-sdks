// this file is @generated

import {
  type ArgocdApplicationDetail,
  ArgocdApplicationDetailSerializer,
} from "../models/argocdApplicationDetail.js";
import {
  type ArgocdChangeRevisionRequest,
  ArgocdChangeRevisionRequestSerializer,
} from "../models/argocdChangeRevisionRequest.js";
import {
  type ArgocdRevisionOptionsResponse,
  ArgocdRevisionOptionsResponseSerializer,
} from "../models/argocdRevisionOptionsResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The argo cd applications revisions operations, reached through the client's `argoCd.applications.revisions`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ArgoCdApplicationsRevisions {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revision`. */
  public update(
    organizationId: string,
    harborId: string,
    app: string,
    argocdChangeRevisionRequest: ArgocdChangeRevisionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ArgocdApplicationDetail> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revision"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("app", app);
    request.setBody(
      ArgocdChangeRevisionRequestSerializer.serialize(argocdChangeRevisionRequest)
    );
    return request.send(
      this.requestCtx,
      ArgocdApplicationDetailSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revisions`. */
  public list(
    organizationId: string,
    harborId: string,
    app: string,
    requestOptions?: RequestOptions
  ): APIPromise<ArgocdRevisionOptionsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/revisions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("app", app);
    return request.send(
      this.requestCtx,
      ArgocdRevisionOptionsResponseSerializer.parse,
      requestOptions
    );
  }
}
