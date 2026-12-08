// this file is @generated

import {
  type ArgocdConnectionResponse,
  ArgocdConnectionResponseSerializer,
} from "../models/argocdConnectionResponse.js";
import {
  type ArgocdConnectionTestResponse,
  ArgocdConnectionTestResponseSerializer,
} from "../models/argocdConnectionTestResponse.js";
import {
  type PutArgocdConnectionRequest,
  PutArgocdConnectionRequestSerializer,
} from "../models/putArgocdConnectionRequest.js";
import {
  type TestArgocdConnectionRequest,
  TestArgocdConnectionRequestSerializer,
} from "../models/testArgocdConnectionRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `update`. */
export interface ArgoCdConnectionUpdateOptions {
  /**
   * Close, as abandoned, the pauses and revision changes Hyperfluid holds on
   * the Argo CD being left. Without it, they block the change.
   */
  abandonOpenRecords?: boolean | undefined;
}

/** The query and header parameters of `delete`. */
export interface ArgoCdConnectionDeleteOptions {
  /**
   * Close, as abandoned, the pauses and revision changes Hyperfluid holds on
   * the Argo CD being left. Without it, they block the change.
   */
  abandonOpenRecords?: boolean | undefined;
}

/**
 * The argo cd connection operations, reached through the client's `argoCd.connection`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ArgoCdConnection {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/argocd/connection`. */
  public retrieve(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ArgocdConnectionResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/argocd/connection"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      ArgocdConnectionResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/argocd/connection`. */
  public update(
    organizationId: string,
    putArgocdConnectionRequest: PutArgocdConnectionRequest,
    options?: ArgoCdConnectionUpdateOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ArgocdConnectionResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/argocd/connection"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("abandon_open_records", options?.abandonOpenRecords);
    request.setBody(
      PutArgocdConnectionRequestSerializer.serialize(putArgocdConnectionRequest)
    );
    return request.send(
      this.requestCtx,
      ArgocdConnectionResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/argocd/connection`. */
  public delete(
    organizationId: string,
    options?: ArgoCdConnectionDeleteOptions,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/argocd/connection"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("abandon_open_records", options?.abandonOpenRecords);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/argocd/connection/test`. */
  public test(
    organizationId: string,
    testArgocdConnectionRequest: TestArgocdConnectionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ArgocdConnectionTestResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/argocd/connection/test"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      TestArgocdConnectionRequestSerializer.serialize(testArgocdConnectionRequest)
    );
    return request.send(
      this.requestCtx,
      ArgocdConnectionTestResponseSerializer.parse,
      requestOptions
    );
  }
}
