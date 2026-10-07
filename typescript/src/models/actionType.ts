// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type ActionParameter, ActionParameterSerializer } from "./actionParameter.js";
/**
 * A governed, parameterized write-back to an object type's backing Iceberg
 * table — the Kinetic layer's unit. Declares WHAT a write may do (target,
 * operation, parameter shape); executing it builds ONE constrained DML
 * statement run through the caller's JWT (Vauban/OPA + Trino authorize the
 * actual write, and it is recorded in query history). Never arbitrary DML.
 */
export interface ActionType {
  /**
   * Stable machine name, unique per org. Immutable after creation (same
   * rationale as [`ObjectType::api_name`]).
   */
  apiName: string;
  createdAt: Date;
  creatorId: string;
  description?: string | null | undefined;
  displayName: string;
  id: string;
  objectTypeId: string;
  /** One of [`ACTION_OPERATIONS`]. */
  operation: string;
  organizationId: string;
  /** Decoded straight from the JSONB `parameters` column. */
  parameters: ActionParameter[];
  updatedAt: Date;
}

/** Converts `ActionType` values from (`parse`) and to (`serialize`) their JSON form. */
export const ActionTypeSerializer = {
  parse(json: any): ActionType {
    return {
      ...extraProperties(json, [
        "api_name",
        "created_at",
        "creator_id",
        "description",
        "display_name",
        "id",
        "object_type_id",
        "operation",
        "organization_id",
        "parameters",
        "updated_at",
      ]),
      apiName: json["api_name"],
      createdAt: parseDateTime(json["created_at"]),
      creatorId: json["creator_id"],
      description: json["description"],
      displayName: json["display_name"],
      id: json["id"],
      objectTypeId: json["object_type_id"],
      operation: json["operation"],
      organizationId: json["organization_id"],
      parameters: json["parameters"].map((item: any) =>
        ActionParameterSerializer.parse(item)
      ),
      updatedAt: parseDateTime(json["updated_at"]),
    };
  },

  serialize(value: ActionType): any {
    return {
      ...extraProperties(value, [
        "apiName",
        "createdAt",
        "creatorId",
        "description",
        "displayName",
        "id",
        "objectTypeId",
        "operation",
        "organizationId",
        "parameters",
        "updatedAt",
      ]),
      api_name: value.apiName,
      created_at: value.createdAt,
      creator_id: value.creatorId,
      description: value.description,
      display_name: value.displayName,
      id: value.id,
      object_type_id: value.objectTypeId,
      operation: value.operation,
      organization_id: value.organizationId,
      parameters: value.parameters.map((item: any) =>
        ActionParameterSerializer.serialize(item)
      ),
      updated_at: value.updatedAt,
    };
  },
};
