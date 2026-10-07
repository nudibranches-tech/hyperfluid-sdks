// this file is @generated

import { type ActionResult, ActionResultSerializer } from "../models/actionResult.js";
import { type ActionType, ActionTypeSerializer } from "../models/actionType.js";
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
  type CreateActionTypeRequest,
  CreateActionTypeRequestSerializer,
} from "../models/createActionTypeRequest.js";
import {
  type CreateLinkTypeRequest,
  CreateLinkTypeRequestSerializer,
} from "../models/createLinkTypeRequest.js";
import {
  type CreateObjectTypeRequest,
  CreateObjectTypeRequestSerializer,
} from "../models/createObjectTypeRequest.js";
import {
  type CreatePropertyDefinitionRequest,
  CreatePropertyDefinitionRequestSerializer,
} from "../models/createPropertyDefinitionRequest.js";
import {
  type ExecuteActionRequest,
  ExecuteActionRequestSerializer,
} from "../models/executeActionRequest.js";
import {
  type GenerateOntologyRequest,
  GenerateOntologyRequestSerializer,
} from "../models/generateOntologyRequest.js";
import { type InstancePage, InstancePageSerializer } from "../models/instancePage.js";
import { type LinkType, LinkTypeSerializer } from "../models/linkType.js";
import {
  type ObjectInstance,
  ObjectInstanceSerializer,
} from "../models/objectInstance.js";
import { type ObjectType, ObjectTypeSerializer } from "../models/objectType.js";
import {
  type ObjectTypeWithProperties,
  ObjectTypeWithPropertiesSerializer,
} from "../models/objectTypeWithProperties.js";
import {
  type OntologyProposal,
  OntologyProposalSerializer,
} from "../models/ontologyProposal.js";
import {
  type PropertyDefinition,
  PropertyDefinitionSerializer,
} from "../models/propertyDefinition.js";
import {
  type UpdateActionTypeRequest,
  UpdateActionTypeRequestSerializer,
} from "../models/updateActionTypeRequest.js";
import {
  type UpdateLinkTypeRequest,
  UpdateLinkTypeRequestSerializer,
} from "../models/updateLinkTypeRequest.js";
import {
  type UpdateObjectTypeRequest,
  UpdateObjectTypeRequestSerializer,
} from "../models/updateObjectTypeRequest.js";
import {
  type UpdatePropertyDefinitionRequest,
  UpdatePropertyDefinitionRequestSerializer,
} from "../models/updatePropertyDefinitionRequest.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listObjectTypeInstances`. */
export interface OntologyListObjectTypeInstancesOptions {
  /** Page size (1–200, default 50) */
  limit?: number | undefined;
  /** Rows to skip (default 0) */
  offset?: number | undefined;
}

/** The query and header parameters of `retrieveObjectTypeInstanceLink`. */
export interface OntologyRetrieveObjectTypeInstanceLinkOptions {
  /** Page size (1–200, default 50) */
  limit?: number | undefined;
  /** Rows to skip (default 0) */
  offset?: number | undefined;
}

/** The ontology operations, reached through the client's `ontology`. */
export class Ontology {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/orgs/{organization_id}/ontology/action-types`. */
  public listActionTypes(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ActionType[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/ontology/action-types"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => ActionTypeSerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/v1/orgs/{organization_id}/ontology/action-types`. */
  public createActionType(
    organizationId: string,
    createActionTypeRequest: CreateActionTypeRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ActionType> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/orgs/{organization_id}/ontology/action-types"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(CreateActionTypeRequestSerializer.serialize(createActionTypeRequest));
    return request.send(this.requestCtx, ActionTypeSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}`. */
  public retrieveActionType(
    organizationId: string,
    actionTypeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ActionType> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("action_type_id", actionTypeId, "simple", false);
    return request.send(this.requestCtx, ActionTypeSerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}`. */
  public deleteActionType(
    organizationId: string,
    actionTypeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("action_type_id", actionTypeId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}`. */
  public updateActionType(
    organizationId: string,
    actionTypeId: string,
    updateActionTypeRequest: UpdateActionTypeRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ActionType> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("action_type_id", actionTypeId, "simple", false);
    request.setBody(UpdateActionTypeRequestSerializer.serialize(updateActionTypeRequest));
    return request.send(this.requestCtx, ActionTypeSerializer.parse, requestOptions);
  }

  /**
   * Execute an action type: build one constrained DML statement from the
   * validated parameters and run it through the caller's JWT.
   */
  public executeActionType(
    organizationId: string,
    actionTypeId: string,
    executeActionRequest: ExecuteActionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ActionResult> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}/execute"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("action_type_id", actionTypeId, "simple", false);
    request.setBody(ExecuteActionRequestSerializer.serialize(executeActionRequest));
    return request.send(this.requestCtx, ActionResultSerializer.parse, requestOptions);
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

  /** `GET /api/v1/orgs/{organization_id}/ontology/link-types`. */
  public listLinkTypes(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<LinkType[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/ontology/link-types"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => LinkTypeSerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/v1/orgs/{organization_id}/ontology/link-types`. */
  public createLinkType(
    organizationId: string,
    createLinkTypeRequest: CreateLinkTypeRequest,
    requestOptions?: RequestOptions
  ): APIPromise<LinkType> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/orgs/{organization_id}/ontology/link-types"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(CreateLinkTypeRequestSerializer.serialize(createLinkTypeRequest));
    return request.send(this.requestCtx, LinkTypeSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`. */
  public retrieveLinkType(
    organizationId: string,
    linkTypeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<LinkType> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("link_type_id", linkTypeId, "simple", false);
    return request.send(this.requestCtx, LinkTypeSerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`. */
  public deleteLinkType(
    organizationId: string,
    linkTypeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("link_type_id", linkTypeId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`. */
  public updateLinkType(
    organizationId: string,
    linkTypeId: string,
    updateLinkTypeRequest: UpdateLinkTypeRequest,
    requestOptions?: RequestOptions
  ): APIPromise<LinkType> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("link_type_id", linkTypeId, "simple", false);
    request.setBody(UpdateLinkTypeRequestSerializer.serialize(updateLinkTypeRequest));
    return request.send(this.requestCtx, LinkTypeSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/orgs/{organization_id}/ontology/object-types`. */
  public listObjectTypes(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ObjectType[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/ontology/object-types"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => ObjectTypeSerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/v1/orgs/{organization_id}/ontology/object-types`. */
  public createObjectType(
    organizationId: string,
    createObjectTypeRequest: CreateObjectTypeRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ObjectType> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/orgs/{organization_id}/ontology/object-types"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(CreateObjectTypeRequestSerializer.serialize(createObjectTypeRequest));
    return request.send(this.requestCtx, ObjectTypeSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`. */
  public retrieveObjectType(
    organizationId: string,
    objectTypeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ObjectTypeWithProperties> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("object_type_id", objectTypeId, "simple", false);
    return request.send(
      this.requestCtx,
      ObjectTypeWithPropertiesSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`. */
  public deleteObjectType(
    organizationId: string,
    objectTypeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("object_type_id", objectTypeId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`. */
  public updateObjectType(
    organizationId: string,
    objectTypeId: string,
    updateObjectTypeRequest: UpdateObjectTypeRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ObjectType> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("object_type_id", objectTypeId, "simple", false);
    request.setBody(UpdateObjectTypeRequestSerializer.serialize(updateObjectTypeRequest));
    return request.send(this.requestCtx, ObjectTypeSerializer.parse, requestOptions);
  }

  /**
   * A page of an object type's instances (real rows of its backing table).
   *
   * Await it for the first page, or iterate it with `for await` over every item of every
   * page, fetched on demand.
   */
  public listObjectTypeInstances(
    organizationId: string,
    objectTypeId: string,
    options?: OntologyListObjectTypeInstancesOptions,
    requestOptions?: RequestOptions
  ): PagePromise<InstancePage, ObjectInstance> {
    return new PagePromise<InstancePage, ObjectInstance>(
      {
        style: "offset",
        items: (page) => page.instances,
        hasMore: (page) => page.hasMore,
        fetch: (offset) =>
          this.#listObjectTypeInstances(
            organizationId,
            objectTypeId,
            { ...options, offset: offset },
            requestOptions
          ),
      },
      options?.offset
    );
  }

  #listObjectTypeInstances(
    organizationId: string,
    objectTypeId: string,
    options?: OntologyListObjectTypeInstancesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<InstancePage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("object_type_id", objectTypeId, "simple", false);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("offset", options?.offset);
    return request.send(this.requestCtx, InstancePageSerializer.parse, requestOptions);
  }

  /** One instance by its primary-key value. */
  public retrieveObjectTypeInstance(
    organizationId: string,
    objectTypeId: string,
    primaryKey: string,
    requestOptions?: RequestOptions
  ): APIPromise<ObjectInstance> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances/{primary_key}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("object_type_id", objectTypeId, "simple", false);
    request.setPathParam("primary_key", primaryKey);
    return request.send(this.requestCtx, ObjectInstanceSerializer.parse, requestOptions);
  }

  /**
   * Instances reachable from one instance across a link type — the graph
   * traversal (e.g. a patient's encounters). Resolves the link direction, reads
   * the join value off the source instance, then queries the other side.
   *
   * Await it for the first page, or iterate it with `for await` over every item of every
   * page, fetched on demand.
   */
  public retrieveObjectTypeInstanceLink(
    organizationId: string,
    objectTypeId: string,
    primaryKey: string,
    linkTypeId: string,
    options?: OntologyRetrieveObjectTypeInstanceLinkOptions,
    requestOptions?: RequestOptions
  ): PagePromise<InstancePage, ObjectInstance> {
    return new PagePromise<InstancePage, ObjectInstance>(
      {
        style: "offset",
        items: (page) => page.instances,
        hasMore: (page) => page.hasMore,
        fetch: (offset) =>
          this.#retrieveObjectTypeInstanceLink(
            organizationId,
            objectTypeId,
            primaryKey,
            linkTypeId,
            { ...options, offset: offset },
            requestOptions
          ),
      },
      options?.offset
    );
  }

  #retrieveObjectTypeInstanceLink(
    organizationId: string,
    objectTypeId: string,
    primaryKey: string,
    linkTypeId: string,
    options?: OntologyRetrieveObjectTypeInstanceLinkOptions,
    requestOptions?: RequestOptions
  ): APIPromise<InstancePage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances/{primary_key}/links/{link_type_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("object_type_id", objectTypeId, "simple", false);
    request.setPathParam("primary_key", primaryKey);
    request.setStyledPathParam("link_type_id", linkTypeId, "simple", false);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("offset", options?.offset);
    return request.send(this.requestCtx, InstancePageSerializer.parse, requestOptions);
  }

  /** `POST /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties`. */
  public createObjectTypeProperty(
    organizationId: string,
    objectTypeId: string,
    createPropertyDefinitionRequest: CreatePropertyDefinitionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<PropertyDefinition> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("object_type_id", objectTypeId, "simple", false);
    request.setBody(
      CreatePropertyDefinitionRequestSerializer.serialize(createPropertyDefinitionRequest)
    );
    return request.send(
      this.requestCtx,
      PropertyDefinitionSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}`. */
  public deleteProperty(
    organizationId: string,
    propertyId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/orgs/{organization_id}/ontology/properties/{property_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("property_id", propertyId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/orgs/{organization_id}/ontology/properties/{property_id}`. */
  public updateProperty(
    organizationId: string,
    propertyId: string,
    updatePropertyDefinitionRequest: UpdatePropertyDefinitionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<PropertyDefinition> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/orgs/{organization_id}/ontology/properties/{property_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("property_id", propertyId, "simple", false);
    request.setBody(
      UpdatePropertyDefinitionRequestSerializer.serialize(updatePropertyDefinitionRequest)
    );
    return request.send(
      this.requestCtx,
      PropertyDefinitionSerializer.parse,
      requestOptions
    );
  }
}
