// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type EgressOrganizationListChangedLog,
  EgressOrganizationListChangedLogSerializer,
} from "./egressOrganizationListChangedLog.js";
/** The organization's egress list changed. */
export interface AuditLogEventEgressOrganizationListChangedVariant {
  data: EgressOrganizationListChangedLog;
  type: "egress_organization_list_changed";
}

/** Converts `AuditLogEventEgressOrganizationListChangedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventEgressOrganizationListChangedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventEgressOrganizationListChangedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: EgressOrganizationListChangedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "egress_organization_list_changed")
          : "egress_organization_list_changed",
    };
  },

  serialize(value: AuditLogEventEgressOrganizationListChangedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: EgressOrganizationListChangedLogSerializer.serialize(value.data),
      type: value.type ?? "egress_organization_list_changed",
    };
  },
};
