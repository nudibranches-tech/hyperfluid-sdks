// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ApiErrorBody {
  /** Validation detail of a 422: a string or a map of field errors */
  errors?: unknown | undefined;
  message?: string | null | undefined;
  organizationId?: string | null | undefined;
  requiredPermission?: string | null | undefined;
  resource?: string | null | undefined;
}

/** Converts `ApiErrorBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApiErrorBodySerializer = {
  parse(json: any, path = "$"): ApiErrorBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "errors",
        "message",
        "organization_id",
        "required_permission",
        "resource",
      ]),
      errors: json["errors"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      organizationId:
        json["organization_id"] != null
          ? decodeString(json["organization_id"], path, "organization_id")
          : json["organization_id"],
      requiredPermission:
        json["required_permission"] != null
          ? decodeString(json["required_permission"], path, "required_permission")
          : json["required_permission"],
      resource:
        json["resource"] != null
          ? decodeString(json["resource"], path, "resource")
          : json["resource"],
    };
  },

  serialize(value: ApiErrorBody): any {
    return {
      ...extraProperties(value, [
        "errors",
        "message",
        "organizationId",
        "requiredPermission",
        "resource",
      ]),
      errors: value.errors,
      message: value.message,
      organization_id: value.organizationId,
      required_permission: value.requiredPermission,
      resource: value.resource,
    };
  },
};
