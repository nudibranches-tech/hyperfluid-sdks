// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ActionParameter, ActionParameterSerializer } from "./actionParameter.js";
/**
 * `api_name` and `object_type_id` are deliberately absent — like
 * [`ObjectType::api_name`] and a link's endpoints, they are the action's
 * structural identity; retargeting is modelled as delete+recreate.
 *
 * PATCH semantics are COALESCE-based: an absent/`null` field is left
 * unchanged, and the nullable `description` cannot be cleared back to
 * `NULL` via PATCH (`parameters` is not nullable — send `[]` to empty it).
 */
export interface UpdateActionTypeRequest {
  description?: string | null | undefined;
  displayName?: string | null | undefined;
  /** One of [`ACTION_OPERATIONS`] when present (validated by the service). */
  operation?: string | null | undefined;
  parameters?: ActionParameter[] | null | undefined;
}

/** Converts `UpdateActionTypeRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateActionTypeRequestSerializer = {
  parse(json: any, path = "$"): UpdateActionTypeRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "description",
        "display_name",
        "operation",
        "parameters",
      ]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName:
        json["display_name"] != null
          ? decodeString(json["display_name"], path, "display_name")
          : json["display_name"],
      operation:
        json["operation"] != null
          ? decodeString(json["operation"], path, "operation")
          : json["operation"],
      parameters:
        json["parameters"] != null
          ? decodeList(
              json["parameters"],
              path,
              "parameters",
              (item: any, p: string, i: number) =>
                ActionParameterSerializer.parse(item, decodePath(p, i))
            )
          : json["parameters"],
    };
  },

  serialize(value: UpdateActionTypeRequest): any {
    return {
      ...extraProperties(value, [
        "description",
        "displayName",
        "operation",
        "parameters",
      ]),
      description: value.description,
      display_name: value.displayName,
      operation: value.operation,
      parameters:
        value.parameters != null
          ? value.parameters.map((item: any) => ActionParameterSerializer.serialize(item))
          : value.parameters,
    };
  },
};
