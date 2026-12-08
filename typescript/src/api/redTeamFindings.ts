// this file is @generated

import {
  type RedTeamIdentityDetailResponse,
  RedTeamIdentityDetailResponseSerializer,
} from "../models/redTeamIdentityDetailResponse.js";
import {
  type RedTeamIdentityResponse,
  RedTeamIdentityResponseSerializer,
} from "../models/redTeamIdentityResponse.js";
import {
  type RedTeamOwnerValidationRequest,
  RedTeamOwnerValidationRequestSerializer,
} from "../models/redTeamOwnerValidationRequest.js";
import {
  type RedTeamRunResponse,
  RedTeamRunResponseSerializer,
} from "../models/redTeamRunResponse.js";
import {
  type RedTeamTriageEventResponse,
  RedTeamTriageEventResponseSerializer,
} from "../models/redTeamTriageEventResponse.js";
import {
  type RedTeamTriageRequest,
  RedTeamTriageRequestSerializer,
} from "../models/redTeamTriageRequest.js";
import type { RedTeamTriageState } from "../models/redTeamTriageState.js";
import type { Verdict } from "../models/verdict.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface RedTeamFindingsListOptions {
  repositoryId?: string | undefined;
  verdict?: Verdict | undefined;
  triageState?: RedTeamTriageState | undefined;
}

/**
 * The red team findings operations, reached through the client's `redTeam.findings`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class RedTeamFindings {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings`. */
  public list(
    organizationId: string,
    harborId: string,
    options?: RedTeamFindingsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamIdentityResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("repository_id", options?.repositoryId);
    request.setQueryParam("verdict", options?.verdict);
    request.setQueryParam("triage_state", options?.triageState);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          RedTeamIdentityResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}`. */
  public retrieve(
    organizationId: string,
    harborId: string,
    identityId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamIdentityDetailResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("identity_id", identityId, "simple", false);
    return request.send(
      this.requestCtx,
      RedTeamIdentityDetailResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/events`. */
  public listEvents(
    organizationId: string,
    harborId: string,
    identityId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamTriageEventResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/events"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("identity_id", identityId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          RedTeamTriageEventResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/owner-validation`. */
  public updateOwnerValidation(
    organizationId: string,
    harborId: string,
    identityId: string,
    redTeamOwnerValidationRequest: RedTeamOwnerValidationRequest,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamIdentityResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/owner-validation"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("identity_id", identityId, "simple", false);
    request.setBody(
      RedTeamOwnerValidationRequestSerializer.serialize(redTeamOwnerValidationRequest)
    );
    return request.send(
      this.requestCtx,
      RedTeamIdentityResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Starts a re-test: a tracked, `quick` run scoped to the files the
   * finding's latest record names, with the repository's prior context. Needs
   * `red_team:run` (checked by the route) and `red_team:findings_read`
   * (checked by the service, IDN-2).
   */
  public retest(
    organizationId: string,
    harborId: string,
    identityId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamRunResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/retest"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("identity_id", identityId, "simple", false);
    return request.send(
      this.requestCtx,
      RedTeamRunResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/triage`. */
  public updateTriage(
    organizationId: string,
    harborId: string,
    identityId: string,
    redTeamTriageRequest: RedTeamTriageRequest,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamIdentityResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/triage"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("identity_id", identityId, "simple", false);
    request.setBody(RedTeamTriageRequestSerializer.serialize(redTeamTriageRequest));
    return request.send(
      this.requestCtx,
      RedTeamIdentityResponseSerializer.parse,
      requestOptions
    );
  }
}
