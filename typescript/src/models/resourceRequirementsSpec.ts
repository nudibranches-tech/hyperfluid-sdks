// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type ResourceSpec, ResourceSpecSerializer } from "./resourceSpec.js";
/** Resource requests and limits for the container. */
export interface ResourceRequirementsSpec {
  limits?: ResourceSpec | null | undefined;
  requests?: ResourceSpec | null | undefined;
}

/** Converts `ResourceRequirementsSpec` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceRequirementsSpecSerializer = {
  parse(json: any, path = "$"): ResourceRequirementsSpec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["limits", "requests"]),
      limits:
        json["limits"] != null
          ? ResourceSpecSerializer.parse(json["limits"], decodePath(path, "limits"))
          : json["limits"],
      requests:
        json["requests"] != null
          ? ResourceSpecSerializer.parse(json["requests"], decodePath(path, "requests"))
          : json["requests"],
    };
  },

  serialize(value: ResourceRequirementsSpec): any {
    return {
      ...extraProperties(value, ["limits", "requests"]),
      limits:
        value.limits != null
          ? ResourceSpecSerializer.serialize(value.limits)
          : value.limits,
      requests:
        value.requests != null
          ? ResourceSpecSerializer.serialize(value.requests)
          : value.requests,
    };
  },
};
