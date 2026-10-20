// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ActionParameter, ActionParameterSerializer } from "./actionParameter.js";

export interface CreateActionTypeRequest {
  apiName: string;
  description?: string | null | undefined;
  displayName: string;
  objectTypeId: string;
  /** One of [`ACTION_OPERATIONS`] (validated by the service). */
  operation: string;
  parameters?: ActionParameter[] | undefined;
}

/** Converts `CreateActionTypeRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateActionTypeRequestSerializer = {
  parse(json: any, path = "$"): CreateActionTypeRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "api_name",
        "description",
        "display_name",
        "object_type_id",
        "operation",
        "parameters",
      ]),
      apiName: decodeString(json["api_name"], path, "api_name"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName: decodeString(json["display_name"], path, "display_name"),
      objectTypeId: decodeString(json["object_type_id"], path, "object_type_id"),
      operation: decodeString(json["operation"], path, "operation"),
      parameters:
        json["parameters"] != null
          ? decodeList(
              json["parameters"],
              path,
              "parameters",
              (item: any, p: string, i: number) =>
                ActionParameterSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
    };
  },

  serialize(value: CreateActionTypeRequest): any {
    return {
      ...extraProperties(value, [
        "apiName",
        "description",
        "displayName",
        "objectTypeId",
        "operation",
        "parameters",
      ]),
      api_name: value.apiName,
      description: value.description,
      display_name: value.displayName,
      object_type_id: value.objectTypeId,
      operation: value.operation,
      parameters:
        value.parameters != null
          ? value.parameters.map((item: any) => ActionParameterSerializer.serialize(item))
          : undefined,
    };
  },
};
