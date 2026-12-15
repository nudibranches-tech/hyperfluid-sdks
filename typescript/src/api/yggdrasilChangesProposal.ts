// this file is @generated

import { type ChangeView, ChangeViewSerializer } from "../models/changeView.js";
import {
  type DropProposalRequest,
  DropProposalRequestSerializer,
} from "../models/dropProposalRequest.js";
import {
  type InstructionResult,
  InstructionResultSerializer,
} from "../models/instructionResult.js";
import {
  type KeepProposalRequest,
  KeepProposalRequestSerializer,
} from "../models/keepProposalRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The yggdrasil changes proposal operations, reached through the client's `yggdrasil.changes.proposal`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilChangesProposal {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** Drop proposed Spec edits, or the whole proposal with its instruction. */
  public drop(
    organizationId: string,
    harborId: string,
    changeId: string,
    dropProposalRequest: DropProposalRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ChangeView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/proposal/drop"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    request.setBody(DropProposalRequestSerializer.serialize(dropProposalRequest));
    return request.send(this.requestCtx, ChangeViewSerializer.parse, requestOptions);
  }

  /**
   * Keep proposed Spec edits (as the Builder wrote them, or with the person's words), or "Keep and
   * build": the kept edits are written to the branch as the caller, then the instruction becomes a
   * Plan revision with a Task and a run.
   */
  public keep(
    organizationId: string,
    harborId: string,
    changeId: string,
    keepProposalRequest: KeepProposalRequest,
    requestOptions?: RequestOptions
  ): APIPromise<InstructionResult> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/proposal/keep"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    request.setBody(KeepProposalRequestSerializer.serialize(keepProposalRequest));
    return request.send(
      this.requestCtx,
      InstructionResultSerializer.parse,
      requestOptions
    );
  }
}
