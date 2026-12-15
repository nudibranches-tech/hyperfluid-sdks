// this file is @generated

import {
  type ApproveChangeRequest,
  ApproveChangeRequestSerializer,
} from "../models/approveChangeRequest.js";
import {
  type ChangeDesignView,
  ChangeDesignViewSerializer,
} from "../models/changeDesignView.js";
import { type ChangeView, ChangeViewSerializer } from "../models/changeView.js";
import { type CodeCompare, CodeCompareSerializer } from "../models/codeCompare.js";
import {
  type CommentRequest,
  CommentRequestSerializer,
} from "../models/commentRequest.js";
import {
  type DraftPreviewView,
  DraftPreviewViewSerializer,
} from "../models/draftPreviewView.js";
import { type PreviewEntry, PreviewEntrySerializer } from "../models/previewEntry.js";
import {
  type PreviewFrameView,
  PreviewFrameViewSerializer,
} from "../models/previewFrameView.js";
import { type Readiness, ReadinessSerializer } from "../models/readiness.js";
import {
  type RequestChangesRequest,
  RequestChangesRequestSerializer,
} from "../models/requestChangesRequest.js";
import { type ShipResult, ShipResultSerializer } from "../models/shipResult.js";
import { YggdrasilChangesBuild } from "./yggdrasilChangesBuild.js";
import { YggdrasilChangesDescribe } from "./yggdrasilChangesDescribe.js";
import { YggdrasilChangesInstructions } from "./yggdrasilChangesInstructions.js";
import { YggdrasilChangesPlan } from "./yggdrasilChangesPlan.js";
import { YggdrasilChangesProposal } from "./yggdrasilChangesProposal.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieveCompare`. */
export interface YggdrasilChangesRetrieveCompareOptions {
  /** One run of the Change: the commits it pushed, instead of the whole Change. */
  runId?: string | undefined;
}

/**
 * The yggdrasil changes operations, reached through the client's `yggdrasil.changes`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilChanges {
  private _build?: YggdrasilChangesBuild;
  private _describe?: YggdrasilChangesDescribe;
  private _instructions?: YggdrasilChangesInstructions;
  private _plan?: YggdrasilChangesPlan;
  private _proposal?: YggdrasilChangesProposal;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The build operations. */
  public get build(): YggdrasilChangesBuild {
    this._build ??= new YggdrasilChangesBuild(this.requestCtx);
    return this._build;
  }

  /** The describe operations. */
  public get describe(): YggdrasilChangesDescribe {
    this._describe ??= new YggdrasilChangesDescribe(this.requestCtx);
    return this._describe;
  }

  /** The instructions operations. */
  public get instructions(): YggdrasilChangesInstructions {
    this._instructions ??= new YggdrasilChangesInstructions(this.requestCtx);
    return this._instructions;
  }

  /** The plan operations. */
  public get plan(): YggdrasilChangesPlan {
    this._plan ??= new YggdrasilChangesPlan(this.requestCtx);
    return this._plan;
  }

  /** The proposal operations. */
  public get proposal(): YggdrasilChangesProposal {
    this._proposal ??= new YggdrasilChangesProposal(this.requestCtx);
    return this._proposal;
  }

  /** A Change with its item deltas, its Plan, its approvals and what the caller may do. */
  public retrieve(
    organizationId: string,
    harborId: string,
    changeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ChangeView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    return request.send(this.requestCtx, ChangeViewSerializer.parse, requestOptions);
  }

  /**
   * Give one approval the catalog's rules ask of a Change in review (slice S7): the rule at the
   * version the caller saw, on the subject they saw. By who the rule names (the app's owner, a team,
   * the catalog admins), never by the Change's author. Two rules naming the same person are two
   * approvals.
   */
  public approve(
    organizationId: string,
    harborId: string,
    changeId: string,
    approveChangeRequest: ApproveChangeRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ChangeView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/approvals"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    request.setBody(ApproveChangeRequestSerializer.serialize(approveChangeRequest));
    return request.send(this.requestCtx, ChangeViewSerializer.parse, requestOptions);
  }

  /** Close a Change without merging it. Its author or the product's owner team may. */
  public close(
    organizationId: string,
    harborId: string,
    changeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ChangeView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/close"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    return request.send(this.requestCtx, ChangeViewSerializer.parse, requestOptions);
  }

  /**
   * Comment on a live Change, one of its layers or one of its Spec items: a `comment` line of its
   * activity, by any person of the catalog.
   */
  public createComment(
    organizationId: string,
    harborId: string,
    changeId: string,
    commentRequest: CommentRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ChangeView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/comments"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    request.setBody(CommentRequestSerializer.serialize(commentRequest));
    return request.send(this.requestCtx, ChangeViewSerializer.parse, requestOptions);
  }

  /**
   * The commits and files a Change brings, from the commit of `main` it started from to its head (to
   * the commit it merged as, once applied); with `run_id`, what one of its runs pushed. Each file's
   * diff is read with the product's `code/diff` and the `base` and `head` this answers with.
   */
  public retrieveCompare(
    organizationId: string,
    harborId: string,
    changeId: string,
    options?: YggdrasilChangesRetrieveCompareOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CodeCompare> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/compare"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    request.setQueryParam("run_id", options?.runId);
    return request.send(this.requestCtx, CodeCompareSerializer.parse, requestOptions);
  }

  /**
   * A Change's screens before (`main` at its base) and after (its head), one row per screen-state
   * and width, with the findings each side adds or fixes.
   */
  public retrieveDesign(
    organizationId: string,
    harborId: string,
    changeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ChangeDesignView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/design"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    return request.send(
      this.requestCtx,
      ChangeDesignViewSerializer.parse,
      requestOptions
    );
  }

  /**
   * Apply a Change (UI "Apply", ADR-0060 D13.4): queued on the product's apply lock. The job brings
   * the branch up to date when it is behind (a clean merge only), waits for that head's Build and
   * checks, and fast-forwards `main`, or sends the Change back with the reason (`code_conflict`,
   * `build_failed`, `checks_failed`, `item_conflict`, `approvals_moved`). In continuous mode it then
   * cuts the release and puts it on Staging as the person who applied.
   */
  public merge(
    organizationId: string,
    harborId: string,
    changeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ChangeView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/merge"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    return request.send(this.requestCtx, ChangeViewSerializer.parse, requestOptions);
  }

  /**
   * The live draft of a Change for the caller: the app the Builder keeps running in the Code
   * session of the caller's active run, its port, and whether the sandbox runs. Framed through the
   * session's preview (`POST …/code/sessions/{code_session_id}/preview-authorize/{port}`), which
   * only the session's owner may open; absent for anyone else, and once the run ended.
   */
  public previewDraft(
    organizationId: string,
    harborId: string,
    changeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<DraftPreviewView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/preview/draft"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    return request.send(
      this.requestCtx,
      DraftPreviewViewSerializer.parse,
      requestOptions
    );
  }

  /**
   * What the Change's Preview answers about being framed: its `X-Frame-Options` and the
   * `frame-ancestors` of its policy, read from one `GET /` of the running app.
   */
  public previewFrame(
    organizationId: string,
    harborId: string,
    changeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<PreviewFrameView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/preview/frame"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    return request.send(
      this.requestCtx,
      PreviewFrameViewSerializer.parse,
      requestOptions
    );
  }

  /**
   * Start a stopped Preview: its app runs again, and sleeps after 30 minutes without a request.
   * The same people as Stop. Recorded in the Change's activity.
   */
  public previewStart(
    organizationId: string,
    harborId: string,
    changeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<PreviewEntry> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/preview/start"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    return request.send(this.requestCtx, PreviewEntrySerializer.parse, requestOptions);
  }

  /**
   * Stop a Preview: its app scales to nothing until someone starts it (or a new Build reaches
   * it). Whoever writes the Change, or the product's owner or steward team; the caller also needs
   * the update right on the app. Recorded in the Change's activity.
   */
  public previewStop(
    organizationId: string,
    harborId: string,
    changeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<PreviewEntry> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/preview/stop"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    return request.send(this.requestCtx, PreviewEntrySerializer.parse, requestOptions);
  }

  /**
   * Whether a live Change can be put in use now (slice S7): what the catalog's approval rules ask of
   * it against what Production runs, which approvals are given and by whom, the checks of the Build
   * of its head, and what still stops Apply or Ship. A read.
   */
  public retrieveReadiness(
    organizationId: string,
    harborId: string,
    changeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<Readiness> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/readiness"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    return request.send(this.requestCtx, ReadinessSerializer.parse, requestOptions);
  }

  /**
   * Request changes on one layer of a Change in review, at the hash the reviewer read: the Change
   * goes back to its author as a draft, the reason recorded in its activity. By someone who may
   * approve that layer.
   */
  public createRequestChange(
    organizationId: string,
    harborId: string,
    changeId: string,
    requestChangesRequest: RequestChangesRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ChangeView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/request-changes"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    request.setBody(RequestChangesRequestSerializer.serialize(requestChangesRequest));
    return request.send(this.requestCtx, ChangeViewSerializer.parse, requestOptions);
  }

  /**
   * Ship (Solo only): Submit, the caller's approvals ("no second person"), Apply, then the release,
   * Staging, the sign-off and Production, in order and through the same gates. What can be done now
   * is done; the console carries the rest as the caller. Answers where it got and what stopped it.
   */
  public ship(
    organizationId: string,
    harborId: string,
    changeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ShipResult> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/ship"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    return request.send(this.requestCtx, ShipResultSerializer.parse, requestOptions);
  }

  /** Ask for review: the draft is complete. Clears every current-draft pointer to it. */
  public submit(
    organizationId: string,
    harborId: string,
    changeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ChangeView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/submit"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    return request.send(this.requestCtx, ChangeViewSerializer.parse, requestOptions);
  }

  /** Bring the branch up to date: `main` is merged into it and the Change keeps its own commits. */
  public update(
    organizationId: string,
    harborId: string,
    changeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ChangeView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/update"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    return request.send(this.requestCtx, ChangeViewSerializer.parse, requestOptions);
  }

  /** Take a Change in review back to draft. */
  public withdraw(
    organizationId: string,
    harborId: string,
    changeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ChangeView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/withdraw"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    return request.send(this.requestCtx, ChangeViewSerializer.parse, requestOptions);
  }
}
