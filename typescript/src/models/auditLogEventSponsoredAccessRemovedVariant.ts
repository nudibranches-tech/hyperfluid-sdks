// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type SponsoredAccessRemovedLog,
  SponsoredAccessRemovedLogSerializer,
} from "./sponsoredAccessRemovedLog.js";
/** Request-born access of a service account was removed because its sponsor does not hold it. */
export interface AuditLogEventSponsoredAccessRemovedVariant {
  data: SponsoredAccessRemovedLog;
  type: "sponsored_access_removed";
}

/** Converts `AuditLogEventSponsoredAccessRemovedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventSponsoredAccessRemovedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventSponsoredAccessRemovedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: SponsoredAccessRemovedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "sponsored_access_removed")
          : "sponsored_access_removed",
    };
  },

  serialize(value: AuditLogEventSponsoredAccessRemovedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: SponsoredAccessRemovedLogSerializer.serialize(value.data),
      type: value.type ?? "sponsored_access_removed",
    };
  },
};
