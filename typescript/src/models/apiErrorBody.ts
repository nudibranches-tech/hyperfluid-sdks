// this file is @generated
import { extraProperties } from "../json.js";

export interface ApiErrorBody {
  message?: string | null | undefined;
  organizationId?: string | null | undefined;
  requiredPermission?: string | null | undefined;
  resource?: string | null | undefined;
}

/** Converts `ApiErrorBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApiErrorBodySerializer = {
  parse(json: any): ApiErrorBody {
    return {
      ...extraProperties(json, [
        "message",
        "organization_id",
        "required_permission",
        "resource",
      ]),
      message: json["message"],
      organizationId: json["organization_id"],
      requiredPermission: json["required_permission"],
      resource: json["resource"],
    };
  },

  serialize(value: ApiErrorBody): any {
    return {
      ...extraProperties(value, [
        "message",
        "organizationId",
        "requiredPermission",
        "resource",
      ]),
      message: value.message,
      organization_id: value.organizationId,
      required_permission: value.requiredPermission,
      resource: value.resource,
    };
  },
};
