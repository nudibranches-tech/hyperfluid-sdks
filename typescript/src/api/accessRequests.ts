// this file is @generated

import { AccessRequestsApprovalRules } from "./accessRequestsApprovalRules.js";
import { AccessRequestsRequests } from "./accessRequestsRequests.js";
import type { HyperfluidRequestContext } from "../request.js";

/** The access requests operations, reached through the client's `accessRequests`. */
export class AccessRequests {
  private _approvalRules?: AccessRequestsApprovalRules;
  private _requests?: AccessRequestsRequests;
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The approval rules operations. */
  public get approvalRules(): AccessRequestsApprovalRules {
    this._approvalRules ??= new AccessRequestsApprovalRules(this.requestCtx);
    return this._approvalRules;
  }

  /** The requests operations. */
  public get requests(): AccessRequestsRequests {
    this._requests ??= new AccessRequestsRequests(this.requestCtx);
    return this._requests;
  }
}
