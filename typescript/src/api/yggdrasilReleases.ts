// this file is @generated

import {
  type ApproveChangeRequest,
  ApproveChangeRequestSerializer,
} from "../models/approveChangeRequest.js";
import { type ReleaseRules, ReleaseRulesSerializer } from "../models/releaseRules.js";
import { type ReleaseView, ReleaseViewSerializer } from "../models/releaseView.js";
import {
  type SignOffRequest,
  SignOffRequestSerializer,
} from "../models/signOffRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The yggdrasil releases operations, reached through the client's `yggdrasil.releases`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilReleases {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * A release: its stage, commit, digests, tag, the Changes it carries, its notes, its sign-off and
   * what it waits for.
   */
  public retrieve(
    organizationId: string,
    harborId: string,
    releaseId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ReleaseView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/releases/{release_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("release_id", releaseId, "simple", false);
    return request.send(this.requestCtx, ReleaseViewSerializer.parse, requestOptions);
  }

  /**
   * Approve, on the release itself, an approval its Production pin asks that the Changes it carries
   * do not hold (a rule edited since, an approval given on an earlier content): the rule at the
   * version `GET .../rules` gave, on its `subject_hash`, by someone the rule names who wrote none of
   * what the release carries.
   */
  public approve(
    organizationId: string,
    harborId: string,
    releaseId: string,
    approveChangeRequest: ApproveChangeRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ReleaseRules> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/releases/{release_id}/approvals"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("release_id", releaseId, "simple", false);
    request.setBody(ApproveChangeRequestSerializer.serialize(approveChangeRequest));
    return request.send(this.requestCtx, ReleaseRulesSerializer.parse, requestOptions);
  }

  /**
   * What the Production pin of a release asks under the catalog's approval rules, against what
   * Production runs: every approval it needs, the ones neither its Changes nor the release itself
   * hold (`unmet`: the pin is refused with `rules_not_approved` until they are given), the subject an
   * approval of the release binds to, and the rules the caller may approve on it.
   */
  public listRules(
    organizationId: string,
    harborId: string,
    releaseId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ReleaseRules> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/releases/{release_id}/rules"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("release_id", releaseId, "simple", false);
    return request.send(this.requestCtx, ReleaseRulesSerializer.parse, requestOptions);
  }

  /**
   * Sign off the release running on Staging ("Validation"): an approval of layer `release` on its
   * `content_hash` by the product's owner team, while Staging runs it live with its checks recorded,
   * listing every failing Example it accepts and every Example no check ran.
   */
  public signOff(
    organizationId: string,
    harborId: string,
    releaseId: string,
    signOffRequest: SignOffRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ReleaseView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/releases/{release_id}/sign-off"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("release_id", releaseId, "simple", false);
    request.setBody(SignOffRequestSerializer.serialize(signOffRequest));
    return request.send(this.requestCtx, ReleaseViewSerializer.parse, requestOptions);
  }
}
