// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
/**
 * Body of `PATCH /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}`:
 * only the catalog's attached egress lists are editable.
 */
export interface PatchDataDockCatalogRequest {
  egress?: WorkloadEgress | null | undefined;
}

/** Converts `PatchDataDockCatalogRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchDataDockCatalogRequestSerializer = {
  parse(json: any, path = "$"): PatchDataDockCatalogRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["egress"]),
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
    };
  },

  serialize(value: PatchDataDockCatalogRequest): any {
    return {
      ...extraProperties(value, ["egress"]),
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
    };
  },
};
