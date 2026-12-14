// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type ResolvedApproverCatalogAdminsVariant,
  ResolvedApproverCatalogAdminsVariantSerializer,
} from "./resolvedApproverCatalogAdminsVariant.js";
import {
  type ResolvedApproverNobodyVariant,
  ResolvedApproverNobodyVariantSerializer,
} from "./resolvedApproverNobodyVariant.js";
import {
  type ResolvedApproverTeamVariant,
  ResolvedApproverTeamVariantSerializer,
} from "./resolvedApproverTeamVariant.js";

export interface ResolvedApproverTeam extends ResolvedApproverTeamVariant {
  type: "team";
}
export interface ResolvedApproverCatalogAdmins
  extends ResolvedApproverCatalogAdminsVariant {
  type: "catalog_admins";
}
export interface ResolvedApproverNobody extends ResolvedApproverNobodyVariant {
  type: "nobody";
}

/** Who may give an approval, concretely. */
export type ResolvedApprover =
  | ResolvedApproverTeam
  | ResolvedApproverCatalogAdmins
  | ResolvedApproverNobody;

/** Converts `ResolvedApprover` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResolvedApproverSerializer = {
  parse(json: any, path = "$"): ResolvedApprover {
    decodeObject(json, path);
    switch (json["type"]) {
      case "team":
        return {
          ...ResolvedApproverTeamVariantSerializer.parse(json, path),
          type: "team",
        };
      case "catalog_admins":
        return {
          ...ResolvedApproverCatalogAdminsVariantSerializer.parse(json, path),
          type: "catalog_admins",
        };
      case "nobody":
        return {
          ...ResolvedApproverNobodyVariantSerializer.parse(json, path),
          type: "nobody",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: ResolvedApprover): any {
    switch (value.type) {
      case "team":
        return {
          ...ResolvedApproverTeamVariantSerializer.serialize(value),
          type: "team",
        };
      case "catalog_admins":
        return {
          ...ResolvedApproverCatalogAdminsVariantSerializer.serialize(value),
          type: "catalog_admins",
        };
      case "nobody":
        return {
          ...ResolvedApproverNobodyVariantSerializer.serialize(value),
          type: "nobody",
        };
      default:
        return value;
    }
  },
};
