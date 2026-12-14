// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Whoever may change the catalog's settings (`GroupUpdate`), the version's writers excluded. */
export interface ApproverCatalogAdminsVariant {
  type: "catalog_admins";
}

/** Converts `ApproverCatalogAdminsVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApproverCatalogAdminsVariantSerializer = {
  parse(json: any, path = "$"): ApproverCatalogAdminsVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type"]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "catalog_admins")
          : "catalog_admins",
    };
  },

  serialize(value: ApproverCatalogAdminsVariant): any {
    return {
      ...extraProperties(value, ["type"]),
      type: value.type ?? "catalog_admins",
    };
  },
};
