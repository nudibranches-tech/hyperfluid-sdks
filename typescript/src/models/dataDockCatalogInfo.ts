// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
import {
  type WorkloadEgressStatus,
  WorkloadEgressStatusSerializer,
} from "./workloadEgressStatus.js";
/** Status of one catalog, as returned by `GET /api/v1/data-docks/{data_dock_id}/catalogs`. */
export interface DataDockCatalogInfo {
  egress?: WorkloadEgress | null | undefined;
  egressStatus?: WorkloadEgressStatus | null | undefined;
  /**
   * Connector kind as a lowercase string (e.g. `"iceberg"`, `"tpch"`).
   * Derived from `spec.type` via `TrinoCatalogType`'s `Display` impl.
   */
  kind: string;
  /** Human-readable operator message (`status.message`), or `null`. */
  message?: string | null | undefined;
  /** Catalog name. */
  name: string;
  /** Current phase of the catalog, or `null` when the platform has not reported one yet. */
  phase?: string | null | undefined;
}

/** Converts `DataDockCatalogInfo` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockCatalogInfoSerializer = {
  parse(json: any, path = "$"): DataDockCatalogInfo {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "egress",
        "egress_status",
        "kind",
        "message",
        "name",
        "phase",
      ]),
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      egressStatus:
        json["egress_status"] != null
          ? WorkloadEgressStatusSerializer.parse(
              json["egress_status"],
              decodePath(path, "egress_status")
            )
          : json["egress_status"],
      kind: decodeString(json["kind"], path, "kind"),
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      name: decodeString(json["name"], path, "name"),
      phase:
        json["phase"] != null
          ? decodeString(json["phase"], path, "phase")
          : json["phase"],
    };
  },

  serialize(value: DataDockCatalogInfo): any {
    return {
      ...extraProperties(value, [
        "egress",
        "egressStatus",
        "kind",
        "message",
        "name",
        "phase",
      ]),
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      egress_status:
        value.egressStatus != null
          ? WorkloadEgressStatusSerializer.serialize(value.egressStatus)
          : value.egressStatus,
      kind: value.kind,
      message: value.message,
      name: value.name,
      phase: value.phase,
    };
  },
};
