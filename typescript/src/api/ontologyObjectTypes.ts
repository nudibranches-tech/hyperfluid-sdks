// this file is @generated

import {
  type CreateObjectTypeRequest,
  CreateObjectTypeRequestSerializer,
} from "../models/createObjectTypeRequest.js";
import {
  type CreatePropertyDefinitionRequest,
  CreatePropertyDefinitionRequestSerializer,
} from "../models/createPropertyDefinitionRequest.js";
import { type ObjectType, ObjectTypeSerializer } from "../models/objectType.js";
import {
  type ObjectTypeWithProperties,
  ObjectTypeWithPropertiesSerializer,
} from "../models/objectTypeWithProperties.js";
import {
  type PropertyDefinition,
  PropertyDefinitionSerializer,
} from "../models/propertyDefinition.js";
import {
  type UpdateObjectTypeRequest,
  UpdateObjectTypeRequestSerializer,
} from "../models/updateObjectTypeRequest.js";
import { decodeList, decodePath } from "../decode.js";
import { OntologyObjectTypesInstances } from "./ontologyObjectTypesInstances.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The ontology object types operations, reached through the client's `ontology.objectTypes`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class OntologyObjectTypes {
  private _instances?: OntologyObjectTypesInstances;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The instances operations. */
  public get instances(): OntologyObjectTypesInstances {
    this._instances ??= new OntologyObjectTypesInstances(this.requestCtx);
    return this._instances;
  }

  /** `GET /api/v1/orgs/{organization_id}/ontology/object-types`. */
  public list(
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
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ObjectTypeSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/orgs/{organization_id}/ontology/object-types`. */
  public create(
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
  public retrieve(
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
  public delete(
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
  public update(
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

  /** `POST /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties`. */
  public createProperty(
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
}
