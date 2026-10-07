// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): CreateActionTypeRequest {
    return {
      ...extraProperties(json, [
        "api_name",
        "description",
        "display_name",
        "object_type_id",
        "operation",
        "parameters",
      ]),
      apiName: json["api_name"],
      description: json["description"],
      displayName: json["display_name"],
      objectTypeId: json["object_type_id"],
      operation: json["operation"],
      parameters:
        json["parameters"] != null
          ? json["parameters"].map((item: any) => ActionParameterSerializer.parse(item))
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
