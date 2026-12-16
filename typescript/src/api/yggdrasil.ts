// this file is @generated

import { type AppWake, AppWakeSerializer } from "../models/appWake.js";
import { type Home, HomeSerializer } from "../models/home.js";
import { type Inbox, InboxSerializer } from "../models/inbox.js";
import { type PlanView, PlanViewSerializer } from "../models/planView.js";
import { type Portfolio, PortfolioSerializer } from "../models/portfolio.js";
import {
  type ProductDraftSlot,
  ProductDraftSlotSerializer,
} from "../models/productDraftSlot.js";
import {
  type SaveProductDraftRequest,
  SaveProductDraftRequestSerializer,
} from "../models/saveProductDraftRequest.js";
import {
  type SavedProductDraft,
  SavedProductDraftSerializer,
} from "../models/savedProductDraft.js";
import {
  type SetupReadiness,
  SetupReadinessSerializer,
} from "../models/setupReadiness.js";
import { type Template, TemplateSerializer } from "../models/template.js";
import {
  type UpdateTaskRequest,
  UpdateTaskRequestSerializer,
} from "../models/updateTaskRequest.js";
import { decodeList, decodePath } from "../decode.js";
import { YggdrasilApprovalRules } from "./yggdrasilApprovalRules.js";
import { YggdrasilAssist } from "./yggdrasilAssist.js";
import { YggdrasilBuilds } from "./yggdrasilBuilds.js";
import { YggdrasilChanges } from "./yggdrasilChanges.js";
import { YggdrasilDrafts } from "./yggdrasilDrafts.js";
import { YggdrasilNodes } from "./yggdrasilNodes.js";
import { YggdrasilProducts } from "./yggdrasilProducts.js";
import { YggdrasilReleases } from "./yggdrasilReleases.js";
import { YggdrasilRuns } from "./yggdrasilRuns.js";
import { YggdrasilSettings } from "./yggdrasilSettings.js";
import { YggdrasilStyle } from "./yggdrasilStyle.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The yggdrasil operations, reached through the client's `yggdrasil`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Yggdrasil {
  private _approvalRules?: YggdrasilApprovalRules;
  private _assist?: YggdrasilAssist;
  private _builds?: YggdrasilBuilds;
  private _changes?: YggdrasilChanges;
  private _drafts?: YggdrasilDrafts;
  private _nodes?: YggdrasilNodes;
  private _products?: YggdrasilProducts;
  private _releases?: YggdrasilReleases;
  private _runs?: YggdrasilRuns;
  private _settings?: YggdrasilSettings;
  private _style?: YggdrasilStyle;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The approval rules operations. */
  public get approvalRules(): YggdrasilApprovalRules {
    this._approvalRules ??= new YggdrasilApprovalRules(this.requestCtx);
    return this._approvalRules;
  }

  /** The assist operations. */
  public get assist(): YggdrasilAssist {
    this._assist ??= new YggdrasilAssist(this.requestCtx);
    return this._assist;
  }

  /** The builds operations. */
  public get builds(): YggdrasilBuilds {
    this._builds ??= new YggdrasilBuilds(this.requestCtx);
    return this._builds;
  }

  /** The changes operations. */
  public get changes(): YggdrasilChanges {
    this._changes ??= new YggdrasilChanges(this.requestCtx);
    return this._changes;
  }

  /** The drafts operations. */
  public get drafts(): YggdrasilDrafts {
    this._drafts ??= new YggdrasilDrafts(this.requestCtx);
    return this._drafts;
  }

  /** The nodes operations. */
  public get nodes(): YggdrasilNodes {
    this._nodes ??= new YggdrasilNodes(this.requestCtx);
    return this._nodes;
  }

  /** The products operations. */
  public get products(): YggdrasilProducts {
    this._products ??= new YggdrasilProducts(this.requestCtx);
    return this._products;
  }

  /** The releases operations. */
  public get releases(): YggdrasilReleases {
    this._releases ??= new YggdrasilReleases(this.requestCtx);
    return this._releases;
  }

  /** The runs operations. */
  public get runs(): YggdrasilRuns {
    this._runs ??= new YggdrasilRuns(this.requestCtx);
    return this._runs;
  }

  /** The settings operations. */
  public get settings(): YggdrasilSettings {
    this._settings ??= new YggdrasilSettings(this.requestCtx);
    return this._settings;
  }

  /** The style operations. */
  public get style(): YggdrasilStyle {
    this._style ??= new YggdrasilStyle(this.requestCtx);
    return this._style;
  }

  /**
   * One attempt to wake an app of the organization (a Preview's, or Staging's or Production's, which
   * may run in another harbor) before it is opened: one request to the address the operator
   * reported for it, which wakes a Preview asleep. `awake` once the app answers with something other
   * than a 5xx; until then the page asks again, so a person never lands on the `502` a cold start
   * may answer. Nothing is written: the request is the one a browser would send. The app is read as
   * the caller may read it: one they may not read is `unreadable`, never knocked on.
   */
  public wakeApp(
    organizationId: string,
    harborId: string,
    appId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AppWake> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/apps/{app_id}/wake"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    return request.send(this.requestCtx, AppWakeSerializer.parse, requestOptions);
  }

  /** The caller's teams, the Tree of the catalog (the harbor of the route) and its settings. */
  public retrieveHome(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<Home> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/home"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(this.requestCtx, HomeSerializer.parse, requestOptions);
  }

  /**
   * What waits on the caller across the products of the catalog (the oldest first), each product's
   * next step whoever takes it (the catalog's "Next" column), and the Changes whose state could not
   * be read.
   */
  public retrieveInbox(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<Inbox> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/inbox"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(this.requestCtx, InboxSerializer.parse, requestOptions);
  }

  /** Reassign a Task to the AI or to a person, or move its status. Not an edit of the Plan. */
  public updatePlanTask(
    organizationId: string,
    harborId: string,
    taskId: string,
    updateTaskRequest: UpdateTaskRequest,
    requestOptions?: RequestOptions
  ): APIPromise<PlanView> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/plan-tasks/{task_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("task_id", taskId, "simple", false);
    request.setBody(UpdateTaskRequestSerializer.serialize(updateTaskRequest));
    return request.send(this.requestCtx, PlanViewSerializer.parse, requestOptions);
  }

  /**
   * Every app of the catalog: its owner team, the version in use (or what it waits for, and for
   * whom), who may reach it, the data it holds, what it uses, and how the version in use runs.
   * Production's apps are read with the caller's own container-app rights.
   */
  public retrievePortfolio(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<Portfolio> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/portfolio"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(this.requestCtx, PortfolioSerializer.parse, requestOptions);
  }

  /**
   * The caller's newest New product in progress in this catalog, when they have one. Kept for a
   * console that still reads the single draft: the journey reads `…/drafts/{draft_id}`.
   */
  public retrieveProductDraft(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ProductDraftSlot> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/product-draft"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      ProductDraftSlotSerializer.parse,
      requestOptions
    );
  }

  /**
   * Saves over the caller's newest New product in progress, or starts one. Kept for a console that
   * still saves the single draft: the journey saves `…/drafts/{draft_id}`.
   */
  public updateProductDraft(
    organizationId: string,
    harborId: string,
    saveProductDraftRequest: SaveProductDraftRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SavedProductDraft> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/product-draft"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(SaveProductDraftRequestSerializer.serialize(saveProductDraftRequest));
    return request.send(
      this.requestCtx,
      SavedProductDraftSerializer.parse,
      requestOptions
    );
  }

  /**
   * Drops the caller's newest New product in progress. Kept for a console that still drops the
   * single draft: the journey drops `…/drafts/{draft_id}`.
   */
  public deleteProductDraft(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/product-draft"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * What this environment still needs before the caller can take an app from a need to a running
   * build, each item with its code, a sentence, whether it blocks, and whether the caller may fix
   * it (and where): the AI model and whether its provider takes the key (the last check, at most
   * a few minutes old: the provider is not asked on every read), the code host, the caller's right
   * to create workstations, and a build runner or the right to create one (the Builder's
   * preflight). Empty and `ready` when nothing is missing. A read.
   */
  public retrieveReadiness(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<SetupReadiness> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/readiness"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(this.requestCtx, SetupReadinessSerializer.parse, requestOptions);
  }

  /** The templates a new product can start from, with the parts, database and volume each starts with. */
  public listTemplates(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<Template[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/templates"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          TemplateSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
