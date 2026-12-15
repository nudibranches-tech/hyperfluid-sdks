// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** Any holder of `GroupUpdate` in the organization but the version's writers (`excluded`). */
export interface ResolvedApproverCatalogAdminsVariant {
  excluded: string[];
  type: "catalog_admins";
}

/** Converts `ResolvedApproverCatalogAdminsVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResolvedApproverCatalogAdminsVariantSerializer = {
  parse(json: any, path = "$"): ResolvedApproverCatalogAdminsVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["excluded", "type"]),
      excluded: decodeList(
        json["excluded"],
        path,
        "excluded",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "catalog_admins")
          : "catalog_admins",
    };
  },

  serialize(value: ResolvedApproverCatalogAdminsVariant): any {
    return {
      ...extraProperties(value, ["excluded", "type"]),
      excluded: value.excluded,
      type: value.type ?? "catalog_admins",
    };
  },
};
