// this file is @generated

import {
  type DevWorkstationResponse,
  DevWorkstationResponseSerializer,
} from "../models/devWorkstationResponse.js";
import {
  type RefreshWorkstationScmCredentialRequest,
  RefreshWorkstationScmCredentialRequestSerializer,
} from "../models/refreshWorkstationScmCredentialRequest.js";
import {
  type ReplaceWorkstationScmCredentialRequest,
  ReplaceWorkstationScmCredentialRequestSerializer,
} from "../models/replaceWorkstationScmCredentialRequest.js";
import {
  type ScmTokenVerification,
  ScmTokenVerificationSerializer,
} from "../models/scmTokenVerification.js";
import {
  type VerifyScmTokenRequest,
  VerifyScmTokenRequestSerializer,
} from "../models/verifyScmTokenRequest.js";
import {
  type WorkstationScmCredentialHealth,
  WorkstationScmCredentialHealthSerializer,
} from "../models/workstationScmCredentialHealth.js";
import {
  type WorkstationScmCredentialRefreshResponse,
  WorkstationScmCredentialRefreshResponseSerializer,
} from "../models/workstationScmCredentialRefreshResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `checkHealth`. */
export interface DevWorkstationsScmCredentialCheckHealthOptions {
  /**
   * Bypass the 60 s cache and ask the forge and the pod again. At most once
   * per 10 s per workstation; inside that window the cached answer is
   * returned.
   */
  refresh?: boolean | undefined;
}

/**
 * The dev workstations scm credential operations, reached through the client's `devWorkstationsScmCredential`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsScmCredential {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `PUT /api/dev/workstations/{id}/scm-credential`. */
  public updateDevWorkstationScmCredential(
    id: string,
    replaceWorkstationScmCredentialRequest: ReplaceWorkstationScmCredentialRequest,
    requestOptions?: RequestOptions
  ): APIPromise<DevWorkstationResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/dev/workstations/{id}/scm-credential"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(
      ReplaceWorkstationScmCredentialRequestSerializer.serialize(
        replaceWorkstationScmCredentialRequest
      )
    );
    return request.send(
      this.requestCtx,
      DevWorkstationResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/dev/workstations/{id}/scm-credential/health`. */
  public checkHealth(
    id: string,
    options?: DevWorkstationsScmCredentialCheckHealthOptions,
    requestOptions?: RequestOptions
  ): APIPromise<WorkstationScmCredentialHealth> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/scm-credential/health"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setQueryParam("refresh", options?.refresh);
    return request.send(
      this.requestCtx,
      WorkstationScmCredentialHealthSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/dev/workstations/{id}/scm-credential/refresh`. */
  public refreshScmCredential(
    id: string,
    refreshWorkstationScmCredentialRequest: RefreshWorkstationScmCredentialRequest,
    requestOptions?: RequestOptions
  ): APIPromise<WorkstationScmCredentialRefreshResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/scm-credential/refresh"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(
      RefreshWorkstationScmCredentialRequestSerializer.serialize(
        refreshWorkstationScmCredentialRequest
      )
    );
    return request.send(
      this.requestCtx,
      WorkstationScmCredentialRefreshResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/dev/workstations/{id}/scm-credential/restart`. */
  public scmCredentialRestartDevWorkstation(
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<WorkstationScmCredentialRefreshResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/scm-credential/restart"
    );

    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      WorkstationScmCredentialRefreshResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/dev/workstations/{id}/scm-credential/verify`. */
  public verifyScmToken(
    id: string,
    verifyScmTokenRequest: VerifyScmTokenRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ScmTokenVerification> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/dev/workstations/{id}/scm-credential/verify"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setBody(VerifyScmTokenRequestSerializer.serialize(verifyScmTokenRequest));
    return request.send(
      this.requestCtx,
      ScmTokenVerificationSerializer.parse,
      requestOptions
    );
  }
}
