// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ServiceAccountAccessRequest,
  ServiceAccountAccessRequestSerializer,
} from "./serviceAccountAccessRequest.js";

export interface RequestPayloadServiceAccountAccessVariant {
  kind: "service_account_access";
  payload: ServiceAccountAccessRequest;
}

/** Converts `RequestPayloadServiceAccountAccessVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RequestPayloadServiceAccountAccessVariantSerializer = {
  parse(json: any, path = "$"): RequestPayloadServiceAccountAccessVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "payload"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "service_account_access")
          : "service_account_access",
      payload: ServiceAccountAccessRequestSerializer.parse(
        json["payload"],
        decodePath(path, "payload")
      ),
    };
  },

  serialize(value: RequestPayloadServiceAccountAccessVariant): any {
    return {
      ...extraProperties(value, ["kind", "payload"]),
      kind: value.kind ?? "service_account_access",
      payload: ServiceAccountAccessRequestSerializer.serialize(value.payload),
    };
  },
};
