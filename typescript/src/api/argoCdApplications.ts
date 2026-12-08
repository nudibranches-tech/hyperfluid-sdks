// this file is @generated

import {
  type ArgocdApplicationDetail,
  ArgocdApplicationDetailSerializer,
} from "../models/argocdApplicationDetail.js";
import {
  type ArgocdApplicationListResponse,
  ArgocdApplicationListResponseSerializer,
} from "../models/argocdApplicationListResponse.js";
import {
  type ArgocdLiveDiffResponse,
  ArgocdLiveDiffResponseSerializer,
} from "../models/argocdLiveDiffResponse.js";
import {
  type ArgocdPauseRequest,
  ArgocdPauseRequestSerializer,
} from "../models/argocdPauseRequest.js";
import {
  type ArgocdRefreshRequest,
  ArgocdRefreshRequestSerializer,
} from "../models/argocdRefreshRequest.js";
import {
  type ArgocdResumeRequest,
  ArgocdResumeRequestSerializer,
} from "../models/argocdResumeRequest.js";
import {
  type ArgocdSyncRequest,
  ArgocdSyncRequestSerializer,
} from "../models/argocdSyncRequest.js";
import { ArgoCdApplicationsRevisions } from "./argoCdApplicationsRevisions.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `delete`. */
export interface ArgoCdApplicationsDeleteOptions {
  /**
   * Delete what the application deployed too. Without it, the resources
   * stay and only the Argo CD application goes.
   */
  cascade?: boolean | undefined;
}

/**
 * The argo cd applications operations, reached through the client's `argoCd.applications`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ArgoCdApplications {
  private _revisions?: ArgoCdApplicationsRevisions;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The revisions operations. */
  public get revisions(): ArgoCdApplicationsRevisions {
    this._revisions ??= new ArgoCdApplicationsRevisions(this.requestCtx);
    return this._revisions;
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications`. */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ArgocdApplicationListResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      ArgocdApplicationListResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}`. */
  public retrieve(
    organizationId: string,
    harborId: string,
    app: string,
    requestOptions?: RequestOptions
  ): APIPromise<ArgocdApplicationDetail> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("app", app);
    return request.send(
      this.requestCtx,
      ArgocdApplicationDetailSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}`. */
  public delete(
    organizationId: string,
    harborId: string,
    app: string,
    options?: ArgoCdApplicationsDeleteOptions,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("app", app);
    request.setQueryParam("cascade", options?.cascade);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/diff`. */
  public retrieveDiff(
    organizationId: string,
    harborId: string,
    app: string,
    requestOptions?: RequestOptions
  ): APIPromise<ArgocdLiveDiffResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/diff"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("app", app);
    return request.send(
      this.requestCtx,
      ArgocdLiveDiffResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/pause`. */
  public pause(
    organizationId: string,
    harborId: string,
    app: string,
    argocdPauseRequest: ArgocdPauseRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ArgocdApplicationDetail> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/pause"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("app", app);
    request.setBody(ArgocdPauseRequestSerializer.serialize(argocdPauseRequest));
    return request.send(
      this.requestCtx,
      ArgocdApplicationDetailSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/refresh`. */
  public refresh(
    organizationId: string,
    harborId: string,
    app: string,
    argocdRefreshRequest: ArgocdRefreshRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/refresh"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("app", app);
    request.setBody(ArgocdRefreshRequestSerializer.serialize(argocdRefreshRequest));
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/resume`. */
  public resume(
    organizationId: string,
    harborId: string,
    app: string,
    argocdResumeRequest: ArgocdResumeRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ArgocdApplicationDetail> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/resume"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("app", app);
    request.setBody(ArgocdResumeRequestSerializer.serialize(argocdResumeRequest));
    return request.send(
      this.requestCtx,
      ArgocdApplicationDetailSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/sync`. */
  public sync(
    organizationId: string,
    harborId: string,
    app: string,
    argocdSyncRequest: ArgocdSyncRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ArgocdApplicationDetail> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/argocd/applications/{app}/sync"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("app", app);
    request.setBody(ArgocdSyncRequestSerializer.serialize(argocdSyncRequest));
    return request.send(
      this.requestCtx,
      ArgocdApplicationDetailSerializer.parse,
      requestOptions
    );
  }
}
