// this file is @generated

import { type ChooseRequest, ChooseRequestSerializer } from "../models/chooseRequest.js";
import {
  type InstructRequest,
  InstructRequestSerializer,
} from "../models/instructRequest.js";
import {
  type InstructionEntry,
  InstructionEntrySerializer,
} from "../models/instructionEntry.js";
import {
  type InstructionView,
  InstructionViewSerializer,
} from "../models/instructionView.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The yggdrasil changes instructions operations, reached through the client's `yggdrasil.changes.instructions`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilChangesInstructions {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * The instructions given to the Builder on a Change, the oldest first: each with the Spec edits
   * proposed and kept, the run it started, the files that run changed and the tests of the Build of
   * what it pushed.
   */
  public list(
    organizationId: string,
    harborId: string,
    changeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<InstructionEntry[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/instructions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          InstructionEntrySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Tell the Builder what to change (UX revision 9.9 F1). Answered at once (202) with the
   * instruction kept in `reading`; the AI then reads it against the Change's Spec in the
   * background: code-only, it becomes a Plan revision with a Task for it, then a run (`building`);
   * a change of behaviour comes back as Spec edits proposed in the Change (`proposed`), which the
   * person keeps, edits or drops before anything runs; edits reaching a feature the Change does not
   * touch wait for `scope` (`needs_choice`); a question is answered (`answered`), even while a
   * proposal waits or building is blocked; a refusal is kept on the row (`failed`, `error`:
   * `proposal_pending` for an instruction while a proposal waits). `GET …/instructions` follows it.
   */
  public create(
    organizationId: string,
    harborId: string,
    changeId: string,
    instructRequest: InstructRequest,
    requestOptions?: RequestOptions
  ): APIPromise<InstructionView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/instructions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    request.setBody(InstructRequestSerializer.serialize(instructRequest));
    return request.send(this.requestCtx, InstructionViewSerializer.parse, requestOptions);
  }

  /**
   * Pick a choice of the Builder's question (slice S6). Recorded on the question, once. A choice
   * that changes something is sent as an instruction of its own, pointing where the question
   * pointed, and answered like `POST …/instructions` (202, the new instruction being read); a
   * "not now" changes nothing and the question comes back (200).
   */
  public choose(
    organizationId: string,
    harborId: string,
    changeId: string,
    instructionId: string,
    chooseRequest: ChooseRequest,
    requestOptions?: RequestOptions
  ): APIPromise<InstructionView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/instructions/{instruction_id}/choose"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    request.setStyledPathParam("instruction_id", instructionId, "simple", false);
    request.setBody(ChooseRequestSerializer.serialize(chooseRequest));
    return request.send(this.requestCtx, InstructionViewSerializer.parse, requestOptions);
  }
}
