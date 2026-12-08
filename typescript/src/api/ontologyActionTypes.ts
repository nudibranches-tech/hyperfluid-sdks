// this file is @generated

import { type ActionResult, ActionResultSerializer } from "../models/actionResult.js";
import { type ActionType, ActionTypeSerializer } from "../models/actionType.js";
import {
  type CreateActionTypeRequest,
  CreateActionTypeRequestSerializer,
} from "../models/createActionTypeRequest.js";
import {
  type ExecuteActionRequest,
  ExecuteActionRequestSerializer,
} from "../models/executeActionRequest.js";
import {
  type UpdateActionTypeRequest,
  UpdateActionTypeRequestSerializer,
} from "../models/updateActionTypeRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The ontology action types operations, reached through the client's `ontology.actionTypes`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class OntologyActionTypes {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/orgs/{organization_id}/ontology/action-types`. */
  public list(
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
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ActionTypeSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/orgs/{organization_id}/ontology/action-types`. */
  public create(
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
  public retrieve(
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
  public delete(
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
  public update(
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
  public execute(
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
}
