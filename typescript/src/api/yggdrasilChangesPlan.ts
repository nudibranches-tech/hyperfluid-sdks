// this file is @generated

import { type DraftEvent, DraftEventSerializer } from "../models/draftEvent.js";
import {
  type EditPlanRequest,
  EditPlanRequestSerializer,
} from "../models/editPlanRequest.js";
import {
  type GeneratePlanRequest,
  GeneratePlanRequestSerializer,
} from "../models/generatePlanRequest.js";
import { type PlanView, PlanViewSerializer } from "../models/planView.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { Stream } from "../streaming.js";

/**
 * The yggdrasil changes plan operations, reached through the client's `yggdrasil.changes.plan`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilChangesPlan {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Edit the Plan: the next revision, with a new hash, so no approval of the old one counts. What a
   * machine derives (touched nodes, edges, data, approvals required) is put back as the Change says it.
   */
  public update(
    organizationId: string,
    harborId: string,
    changeId: string,
    editPlanRequest: EditPlanRequest,
    requestOptions?: RequestOptions
  ): APIPromise<PlanView> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/plan"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    request.setBody(EditPlanRequestSerializer.serialize(editPlanRequest));
    return request.send(this.requestCtx, PlanViewSerializer.parse, requestOptions);
  }

  /**
   * Have the Plan of the Change written as it goes: a `task` event per Task, then `done` with the
   * stored Plan (derived parts, invariants), or `error`. A Plan that fails an invariant is stored and
   * shows it.
   */
  public create(
    organizationId: string,
    harborId: string,
    changeId: string,
    generatePlanRequest: GeneratePlanRequest,
    requestOptions?: RequestOptions
  ): APIPromise<Stream<DraftEvent>> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/plan"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    request.setBody(GeneratePlanRequestSerializer.serialize(generatePlanRequest));
    return request.sendJsonStream(
      this.requestCtx,
      DraftEventSerializer.parse,
      requestOptions
    );
  }

  /** Keep the plan: a stale Plan is kept over the items that moved, as a person's revision. */
  public keep(
    organizationId: string,
    harborId: string,
    changeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<PlanView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/plan/keep"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    return request.send(this.requestCtx, PlanViewSerializer.parse, requestOptions);
  }
}
