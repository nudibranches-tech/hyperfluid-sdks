// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type EgressOfferAcceptedLog,
  EgressOfferAcceptedLogSerializer,
} from "./egressOfferAcceptedLog.js";
/** A reviewer accepted an offer of the platform. */
export interface AuditLogEventEgressOfferAcceptedVariant {
  data: EgressOfferAcceptedLog;
  type: "egress_offer_accepted";
}

/** Converts `AuditLogEventEgressOfferAcceptedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventEgressOfferAcceptedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventEgressOfferAcceptedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: EgressOfferAcceptedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "egress_offer_accepted")
          : "egress_offer_accepted",
    };
  },

  serialize(value: AuditLogEventEgressOfferAcceptedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: EgressOfferAcceptedLogSerializer.serialize(value.data),
      type: value.type ?? "egress_offer_accepted",
    };
  },
};
