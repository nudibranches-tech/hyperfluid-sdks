// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface ApiErrorBody {
  /** The refusal's stable code, usually a SCREAMING_SNAKE_CASE string */
  code?: unknown | undefined;
  /** The reason, on a surface that answers `{"error":{"type","message"}}` or `{"error":".."}` */
  error?: unknown | undefined;
  /** Validation detail of a 422: a string or a map of field errors */
  errors?: unknown | undefined;
  message?: string | null | undefined;
  organizationId?: string | null | undefined;
  organizationWide?: boolean | null | undefined;
  requiredPermission?: string | null | undefined;
  resource?: string | null | undefined;
}

/** Converts `ApiErrorBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApiErrorBodySerializer = {
  parse(json: any, path = "$"): ApiErrorBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "code",
        "error",
        "errors",
        "message",
        "organization_id",
        "organization_wide",
        "required_permission",
        "resource",
      ]),
      code: json["code"],
      error: json["error"],
      errors: json["errors"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      organizationId:
        json["organization_id"] != null
          ? decodeString(json["organization_id"], path, "organization_id")
          : json["organization_id"],
      organizationWide:
        json["organization_wide"] != null
          ? decodeBoolean(json["organization_wide"], path, "organization_wide")
          : json["organization_wide"],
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
        "code",
        "error",
        "errors",
        "message",
        "organizationId",
        "organizationWide",
        "requiredPermission",
        "resource",
      ]),
      code: value.code,
      error: value.error,
      errors: value.errors,
      message: value.message,
      organization_id: value.organizationId,
      organization_wide: value.organizationWide,
      required_permission: value.requiredPermission,
      resource: value.resource,
    };
  },
};
