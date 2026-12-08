// this file is @generated

import {
  type AppliedProposal,
  AppliedProposalSerializer,
} from "../models/appliedProposal.js";
import {
  type ApplyOntologyProposalRequest,
  ApplyOntologyProposalRequestSerializer,
} from "../models/applyOntologyProposalRequest.js";
import {
  type AssistantAnswer,
  AssistantAnswerSerializer,
} from "../models/assistantAnswer.js";
import {
  type AssistantRequest,
  AssistantRequestSerializer,
} from "../models/assistantRequest.js";
import {
  type GenerateOntologyRequest,
  GenerateOntologyRequestSerializer,
} from "../models/generateOntologyRequest.js";
import {
  type OntologyProposal,
  OntologyProposalSerializer,
} from "../models/ontologyProposal.js";
import { OntologyActionTypes } from "./ontologyActionTypes.js";
import { OntologyLinkTypes } from "./ontologyLinkTypes.js";
import { OntologyObjectTypes } from "./ontologyObjectTypes.js";
import { OntologyProperties } from "./ontologyProperties.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The ontology operations, reached through the client's `ontology`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Ontology {
  private _actionTypes?: OntologyActionTypes;
  private _linkTypes?: OntologyLinkTypes;
  private _objectTypes?: OntologyObjectTypes;
  private _properties?: OntologyProperties;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The action types operations. */
  public get actionTypes(): OntologyActionTypes {
    this._actionTypes ??= new OntologyActionTypes(this.requestCtx);
    return this._actionTypes;
  }

  /** The link types operations. */
  public get linkTypes(): OntologyLinkTypes {
    this._linkTypes ??= new OntologyLinkTypes(this.requestCtx);
    return this._linkTypes;
  }

  /** The object types operations. */
  public get objectTypes(): OntologyObjectTypes {
    this._objectTypes ??= new OntologyObjectTypes(this.requestCtx);
    return this._objectTypes;
  }

  /** The properties operations. */
  public get properties(): OntologyProperties {
    this._properties ??= new OntologyProperties(this.requestCtx);
    return this._properties;
  }

  /**
   * One-click persist of a reviewed (possibly user-edited) proposal. Not
   * idempotent in the HTTP sense but idempotent-*ish* in effect: object types
   * and link types that already exist (by `api_name`) are skipped rather than
   * erroring, so re-submitting after editing only creates what's missing.
   */
  public apply(
    organizationId: string,
    applyOntologyProposalRequest: ApplyOntologyProposalRequest,
    requestOptions?: RequestOptions
  ): APIPromise<AppliedProposal> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/orgs/{organization_id}/ontology/apply"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      ApplyOntologyProposalRequestSerializer.serialize(applyOntologyProposalRequest)
    );
    return request.send(this.requestCtx, AppliedProposalSerializer.parse, requestOptions);
  }

  /**
   * Natural-language Q&A over the org's semantic model. Grounds the LLM on the
   * ontology DEFINITIONS only (object types, properties, links, actions — pure
   * console-DB metadata, no Trino), so it answers "how do X and Y relate?" /
   * "what can I do to Z?" and returns validated `api_name` pointers the UI turns
   * into one-click chips. Invented suggestions are dropped server-side.
   */
  public assistant(
    organizationId: string,
    assistantRequest: AssistantRequest,
    requestOptions?: RequestOptions
  ): APIPromise<AssistantAnswer> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/orgs/{organization_id}/ontology/assistant"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(AssistantRequestSerializer.serialize(assistantRequest));
    return request.send(this.requestCtx, AssistantAnswerSerializer.parse, requestOptions);
  }

  /**
   * Data Dock schema in, semantic-model proposal out. The schema is fetched
   * through `tiny_query_service.get_schema` with the caller's own JWT —
   * EXACTLY the grounding call `generate_dashboard_widgets` makes — so
   * generation can never see more of the dock than the caller is themselves
   * authorized to query.
   */
  public generate(
    organizationId: string,
    generateOntologyRequest: GenerateOntologyRequest,
    requestOptions?: RequestOptions
  ): APIPromise<OntologyProposal> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/orgs/{organization_id}/ontology/generate"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(GenerateOntologyRequestSerializer.serialize(generateOntologyRequest));
    return request.send(
      this.requestCtx,
      OntologyProposalSerializer.parse,
      requestOptions
    );
  }
}
