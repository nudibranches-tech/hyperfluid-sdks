// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type QuotaRequest, QuotaRequestSerializer } from "./quotaRequest.js";

export interface RequestPayloadQuotaVariant {
  kind: "quota";
  payload: QuotaRequest;
}

/** Converts `RequestPayloadQuotaVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RequestPayloadQuotaVariantSerializer = {
  parse(json: any, path = "$"): RequestPayloadQuotaVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "payload"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "quota")
          : "quota",
      payload: QuotaRequestSerializer.parse(json["payload"], decodePath(path, "payload")),
    };
  },

  serialize(value: RequestPayloadQuotaVariant): any {
    return {
      ...extraProperties(value, ["kind", "payload"]),
      kind: value.kind ?? "quota",
      payload: QuotaRequestSerializer.serialize(value.payload),
    };
  },
};
