// this file is @generated

import {
  type PropertyDefinition,
  PropertyDefinitionSerializer,
} from "../models/propertyDefinition.js";
import {
  type UpdatePropertyDefinitionRequest,
  UpdatePropertyDefinitionRequestSerializer,
} from "../models/updatePropertyDefinitionRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The ontology properties operations, reached through the client's `ontology.properties`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class OntologyProperties {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}`. */
  public delete(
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
  public update(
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
