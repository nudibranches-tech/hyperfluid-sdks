// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The organization-wide logs view (editors only, like the route). */
export interface InvestigationSubjectOrganizationVariant {
  kind: "organization";
}

/** Converts `InvestigationSubjectOrganizationVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvestigationSubjectOrganizationVariantSerializer = {
  parse(json: any, path = "$"): InvestigationSubjectOrganizationVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "organization")
          : "organization",
    };
  },

  serialize(value: InvestigationSubjectOrganizationVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "organization",
    };
  },
};
