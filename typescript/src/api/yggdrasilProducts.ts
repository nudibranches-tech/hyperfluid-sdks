// this file is @generated

import {
  type AllowBuilderEgressRequest,
  AllowBuilderEgressRequestSerializer,
} from "../models/allowBuilderEgressRequest.js";
import { type Architecture, ArchitectureSerializer } from "../models/architecture.js";
import {
  type BuilderEgressView,
  BuilderEgressViewSerializer,
} from "../models/builderEgressView.js";
import { type ChangeView, ChangeViewSerializer } from "../models/changeView.js";
import {
  type CreateChangeRequest,
  CreateChangeRequestSerializer,
} from "../models/createChangeRequest.js";
import {
  type DescribeRequest,
  DescribeRequestSerializer,
} from "../models/describeRequest.js";
import {
  type DescribeStarted,
  DescribeStartedSerializer,
} from "../models/describeStarted.js";
import {
  type EnvironmentView,
  EnvironmentViewSerializer,
} from "../models/environmentView.js";
import { type ForgeAccess, ForgeAccessSerializer } from "../models/forgeAccess.js";
import {
  type ForgeAccessRequest,
  ForgeAccessRequestSerializer,
} from "../models/forgeAccessRequest.js";
import { type NextVersion, NextVersionSerializer } from "../models/nextVersion.js";
import { type PreviewEntry, PreviewEntrySerializer } from "../models/previewEntry.js";
import {
  type ProductActivity,
  ProductActivitySerializer,
} from "../models/productActivity.js";
import { type ProductPeople, ProductPeopleSerializer } from "../models/productPeople.js";
import { type ProductView, ProductViewSerializer } from "../models/productView.js";
import {
  type ResourceKindsView,
  ResourceKindsViewSerializer,
} from "../models/resourceKindsView.js";
import {
  type SetBuilderEgressRequest,
  SetBuilderEgressRequestSerializer,
} from "../models/setBuilderEgressRequest.js";
import {
  type SetDraftRequest,
  SetDraftRequestSerializer,
} from "../models/setDraftRequest.js";
import {
  type SpecEditRequest,
  SpecEditRequestSerializer,
} from "../models/specEditRequest.js";
import {
  type SpecEditResult,
  SpecEditResultSerializer,
} from "../models/specEditResult.js";
import { type SpecView, SpecViewSerializer } from "../models/specView.js";
import {
  type UpdateProductRequest,
  UpdateProductRequestSerializer,
} from "../models/updateProductRequest.js";
import { decodeList, decodePath } from "../decode.js";
import { YggdrasilProductsCode } from "./yggdrasilProductsCode.js";
import { YggdrasilProductsDesign } from "./yggdrasilProductsDesign.js";
import { YggdrasilProductsEnvironments } from "./yggdrasilProductsEnvironments.js";
import { YggdrasilProductsReleases } from "./yggdrasilProductsReleases.js";
import { YggdrasilProductsStyle } from "./yggdrasilProductsStyle.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { BinaryResponse } from "../streaming.js";

/** The query and header parameters of `retrieveArchitecture`. */
export interface YggdrasilProductsRetrieveArchitectureOptions {
  /** A recorded version of `main`; the head by default. */
  version?: number | undefined;
  /** A Change: its architecture once applied, beside the one it started from. */
  change?: string | undefined;
}

/** The query and header parameters of `exportOpenspec`. */
export interface YggdrasilProductsExportOpenspecOptions {
  /** A recorded version of `main`; the head by default. */
  version?: number | undefined;
}

/** The query and header parameters of `retrieveSpec`. */
export interface YggdrasilProductsRetrieveSpecOptions {
  /** A recorded version of `main`; the head by default. */
  version?: number | undefined;
  /** The open Change whose branch to read instead of `main`. */
  changeId?: string | undefined;
}

/**
 * The yggdrasil products operations, reached through the client's `yggdrasil.products`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilProducts {
  private _code?: YggdrasilProductsCode;
  private _design?: YggdrasilProductsDesign;
  private _environments?: YggdrasilProductsEnvironments;
  private _releases?: YggdrasilProductsReleases;
  private _style?: YggdrasilProductsStyle;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The code operations. */
  public get code(): YggdrasilProductsCode {
    this._code ??= new YggdrasilProductsCode(this.requestCtx);
    return this._code;
  }

  /** The design operations. */
  public get design(): YggdrasilProductsDesign {
    this._design ??= new YggdrasilProductsDesign(this.requestCtx);
    return this._design;
  }

  /** The environments operations. */
  public get environments(): YggdrasilProductsEnvironments {
    this._environments ??= new YggdrasilProductsEnvironments(this.requestCtx);
    return this._environments;
  }

  /** The releases operations. */
  public get releases(): YggdrasilProductsReleases {
    this._releases ??= new YggdrasilProductsReleases(this.requestCtx);
    return this._releases;
  }

  /** The style operations. */
  public get style(): YggdrasilProductsStyle {
    this._style ??= new YggdrasilProductsStyle(this.requestCtx);
    return this._style;
  }

  /** A product with its owner, Changes and releases. */
  public retrieve(
    organizationId: string,
    harborId: string,
    productId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ProductView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    return request.send(this.requestCtx, ProductViewSerializer.parse, requestOptions);
  }

  /**
   * Delete a product and its history; refused while an environment has an app or a Change is open.
   * Its repository is archived, never deleted.
   */
  public delete(
    organizationId: string,
    harborId: string,
    productId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Rename a product, change its owner or steward team (the current team must
   * consent and be a member, a holder of `GroupUpdate` repairs a lost one), or
   * name its Preview and Production harbor, which must be the catalog's own.
   */
  public update(
    organizationId: string,
    harborId: string,
    productId: string,
    updateProductRequest: UpdateProductRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ProductView> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setBody(UpdateProductRequestSerializer.serialize(updateProductRequest));
    return request.send(this.requestCtx, ProductViewSerializer.parse, requestOptions);
  }

  /**
   * What the product is made of and where it runs: its parts, databases, volumes and links, each with
   * the file and line it is read from, at a recorded version of `main` (the head by default) or for
   * a Change (before and after); the deployments that run it now; and the Guardrails of the Plan
   * that made it.
   */
  public retrieveArchitecture(
    organizationId: string,
    harborId: string,
    productId: string,
    options?: YggdrasilProductsRetrieveArchitectureOptions,
    requestOptions?: RequestOptions
  ): APIPromise<Architecture> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/architecture"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setQueryParam("version", options?.version);
    request.setQueryParam("change", options?.change);
    return request.send(this.requestCtx, ArchitectureSerializer.parse, requestOptions);
  }

  /**
   * The hosts the product's architect allowed for its Builder sessions (on top of the forge, the
   * model and the hosts its template declares), whether the caller may allow one, and the team that
   * decides: the steward team, else the owner team.
   */
  public retrieveBuilderEgress(
    organizationId: string,
    harborId: string,
    productId: string,
    requestOptions?: RequestOptions
  ): APIPromise<BuilderEgressView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/builder-egress"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    return request.send(
      this.requestCtx,
      BuilderEgressViewSerializer.parse,
      requestOptions
    );
  }

  /**
   * Replace the hosts allowed for the product's Builder sessions: a host taken away leaves the
   * profile when the next run starts, one added reaches it at once. Only the steward team, else the
   * owner team, may.
   */
  public updateBuilderEgress(
    organizationId: string,
    harborId: string,
    productId: string,
    setBuilderEgressRequest: SetBuilderEgressRequest,
    requestOptions?: RequestOptions
  ): APIPromise<BuilderEgressView> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/builder-egress"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setBody(SetBuilderEgressRequestSerializer.serialize(setBuilderEgressRequest));
    return request.send(
      this.requestCtx,
      BuilderEgressViewSerializer.parse,
      requestOptions
    );
  }

  /**
   * Allow a host a Builder ran into for every Builder session of the product: kept with the
   * product (every teammate's run gets it too) and added at once to the product's Builder profile,
   * so a run blocked on it goes on without a restart. Only the steward team, else the owner team,
   * may.
   */
  public builderEgress(
    organizationId: string,
    harborId: string,
    productId: string,
    allowBuilderEgressRequest: AllowBuilderEgressRequest,
    requestOptions?: RequestOptions
  ): APIPromise<BuilderEgressView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/builder-egress"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setBody(
      AllowBuilderEgressRequestSerializer.serialize(allowBuilderEgressRequest)
    );
    return request.send(
      this.requestCtx,
      BuilderEgressViewSerializer.parse,
      requestOptions
    );
  }

  /**
   * Open a Change on a product: a branch of its repository, a proposal, and, for the Assistant, the
   * Spec it wrote from a sentence, in one commit by the caller.
   */
  public createChange(
    organizationId: string,
    harborId: string,
    productId: string,
    createChangeRequest: CreateChangeRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ChangeView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/changes"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setBody(CreateChangeRequestSerializer.serialize(createChangeRequest));
    return request.send(this.requestCtx, ChangeViewSerializer.parse, requestOptions);
  }

  /**
   * Run the Example checks of the release Staging runs. The console calls the
   * app over HTTP, step by step, and stores what it answers on Staging: only
   * these results make an Example Checked or Failing. The owner or the technical
   * team runs them, once a minute per product, while Staging runs the release
   * and is Ready.
   */
  public createCheck(
    organizationId: string,
    harborId: string,
    productId: string,
    requestOptions?: RequestOptions
  ): APIPromise<EnvironmentView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/checks"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    return request.send(this.requestCtx, EnvironmentViewSerializer.parse, requestOptions);
  }

  /**
   * Describe what's built: opens a draft Change of kind `describe` ("Describe what's built", by the
   * caller) with the proposals the files make (Parts, Entities, Decisions, Roles), asks a crawl of
   * `main`'s Build, and starts the Assistant. While one is open, 409 `describe_in_progress: <id>`
   * names it.
   */
  public describe(
    organizationId: string,
    harborId: string,
    productId: string,
    describeRequest: DescribeRequest,
    requestOptions?: RequestOptions
  ): APIPromise<DescribeStarted> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/describe"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setBody(DescribeRequestSerializer.serialize(describeRequest));
    return request.send(this.requestCtx, DescribeStartedSerializer.parse, requestOptions);
  }

  /** Make another live Change the caller's current draft on this product. */
  public updateDraft(
    organizationId: string,
    harborId: string,
    productId: string,
    setDraftRequest: SetDraftRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ProductView> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/draft"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setBody(SetDraftRequestSerializer.serialize(setDraftRequest));
    return request.send(this.requestCtx, ProductViewSerializer.parse, requestOptions);
  }

  /**
   * Edit the Spec where it is read: Need, Rule, Example and Access items go into the caller's
   * current draft (created by the first edit) as OpenSpec delta files committed as the caller; a
   * Resource rewrites the draft's `yggdrasil/resources.yaml` (its `infra` layer), admitted against
   * the resource kind registry and what the organization offers.
   */
  public createEdit(
    organizationId: string,
    harborId: string,
    productId: string,
    specEditRequest: SpecEditRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SpecEditResult> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/edits"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setBody(SpecEditRequestSerializer.serialize(specEditRequest));
    return request.send(this.requestCtx, SpecEditResultSerializer.parse, requestOptions);
  }

  /**
   * What happened to a product, newest first: every step of its Changes, and each release's life
   * (cut, built, put on Staging, checked, signed off, put live, returned), each row naming who,
   * when, and the Change, release and environment it is about.
   */
  public listEvents(
    organizationId: string,
    harborId: string,
    productId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ProductActivity> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/events"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    return request.send(this.requestCtx, ProductActivitySerializer.parse, requestOptions);
  }

  /**
   * Open the product in the forge: the caller, a person of the product's owner or steward team, is
   * put in the repository's forge write team (Change branches and comments; `main` and the tags stay
   * the console's), and gets the page to open: the repository, or the request to merge of the
   * Change `change_id` (its branch while it has none). Nobody else's access changes.
   */
  public forgeAccess(
    organizationId: string,
    harborId: string,
    productId: string,
    forgeAccessRequest: ForgeAccessRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ForgeAccess> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/forge-access"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setBody(ForgeAccessRequestSerializer.serialize(forgeAccessRequest));
    return request.send(this.requestCtx, ForgeAccessSerializer.parse, requestOptions);
  }

  /**
   * The later versions a product keeps beside it since it was built from its first one ("Choose a
   * first version"), by number: what the app's page offers to build next. A read.
   */
  public listNextVersions(
    organizationId: string,
    harborId: string,
    productId: string,
    requestOptions?: RequestOptions
  ): APIPromise<NextVersion[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/next-versions"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          NextVersionSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** The product's `openspec/` folder at a recorded Spec version, archive included, as a zip. */
  public exportOpenspec(
    organizationId: string,
    harborId: string,
    productId: string,
    options?: YggdrasilProductsExportOpenspecOptions,
    requestOptions?: RequestOptions
  ): APIPromise<BinaryResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/openspec"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setQueryParam("version", options?.version);
    return request.sendBinary(this.requestCtx, requestOptions);
  }

  /**
   * The people of a product: the members of its owner and technical teams, one row per person
   * with every role they hold.
   */
  public retrievePeople(
    organizationId: string,
    harborId: string,
    productId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ProductPeople> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/people"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    return request.send(this.requestCtx, ProductPeopleSerializer.parse, requestOptions);
  }

  /**
   * The Previews of the product's draft and open Changes, the newest Change first: running, asleep
   * (since when), stopped (by whom, when), and whether the caller may stop or start each. One
   * query; nothing is asked of Kubernetes.
   */
  public listPreviews(
    organizationId: string,
    harborId: string,
    productId: string,
    requestOptions?: RequestOptions
  ): APIPromise<PreviewEntry[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/previews"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          PreviewEntrySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * The resource kinds a product's Spec may declare (PostgreSQL, bucket, secret, model), each with
   * whether the organization offers it now, the feature it needs, what its `config` reads and what
   * removing one does; the models the organization's AI gateway offers the product.
   */
  public listResourceKinds(
    organizationId: string,
    harborId: string,
    productId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceKindsView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/resource-kinds"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    return request.send(
      this.requestCtx,
      ResourceKindsViewSerializer.parse,
      requestOptions
    );
  }

  /**
   * The Spec at a recorded version of `main`, or at the head of an open Change's branch, read from the
   * repository: its items, parts, Interfaces, edges, resources and files, and what is wrong in them.
   */
  public retrieveSpec(
    organizationId: string,
    harborId: string,
    productId: string,
    options?: YggdrasilProductsRetrieveSpecOptions,
    requestOptions?: RequestOptions
  ): APIPromise<SpecView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/spec"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("product_id", productId, "simple", false);
    request.setQueryParam("version", options?.version);
    request.setQueryParam("change_id", options?.changeId);
    return request.send(this.requestCtx, SpecViewSerializer.parse, requestOptions);
  }
}
