// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type FederationPeerCallLog,
  FederationPeerCallLogSerializer,
} from "./federationPeerCallLog.js";
/** A call to or from another installation: its intent, its outcome or its refusal. */
export interface AuditLogEventFederationPeerCallVariant {
  data: FederationPeerCallLog;
  type: "federation_peer_call";
}

/** Converts `AuditLogEventFederationPeerCallVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventFederationPeerCallVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventFederationPeerCallVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: FederationPeerCallLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "federation_peer_call")
          : "federation_peer_call",
    };
  },

  serialize(value: AuditLogEventFederationPeerCallVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: FederationPeerCallLogSerializer.serialize(value.data),
      type: value.type ?? "federation_peer_call",
    };
  },
};
