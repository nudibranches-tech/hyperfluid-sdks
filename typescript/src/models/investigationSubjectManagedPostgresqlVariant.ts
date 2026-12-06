// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface InvestigationSubjectManagedPostgresqlVariant {
  id: string;
  kind: "managed_postgresql";
}

/** Converts `InvestigationSubjectManagedPostgresqlVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvestigationSubjectManagedPostgresqlVariantSerializer = {
  parse(json: any, path = "$"): InvestigationSubjectManagedPostgresqlVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "kind"]),
      id: decodeString(json["id"], path, "id"),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "managed_postgresql")
          : "managed_postgresql",
    };
  },

  serialize(value: InvestigationSubjectManagedPostgresqlVariant): any {
    return {
      ...extraProperties(value, ["id", "kind"]),
      id: value.id,
      kind: value.kind ?? "managed_postgresql",
    };
  },
};
