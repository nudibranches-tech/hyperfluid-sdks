// this file is @generated

import {
  type CreateLinkTypeRequest,
  CreateLinkTypeRequestSerializer,
} from "../models/createLinkTypeRequest.js";
import { type LinkType, LinkTypeSerializer } from "../models/linkType.js";
import {
  type UpdateLinkTypeRequest,
  UpdateLinkTypeRequestSerializer,
} from "../models/updateLinkTypeRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The ontology link types operations, reached through the client's `ontology.linkTypes`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class OntologyLinkTypes {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/orgs/{organization_id}/ontology/link-types`. */
  public list(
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
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          LinkTypeSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/orgs/{organization_id}/ontology/link-types`. */
  public create(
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
  public retrieve(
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
  public delete(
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
  public update(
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
}
