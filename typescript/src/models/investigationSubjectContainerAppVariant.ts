// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface InvestigationSubjectContainerAppVariant {
  id: string;
  kind: "container_app";
}

/** Converts `InvestigationSubjectContainerAppVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvestigationSubjectContainerAppVariantSerializer = {
  parse(json: any, path = "$"): InvestigationSubjectContainerAppVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "kind"]),
      id: decodeString(json["id"], path, "id"),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "container_app")
          : "container_app",
    };
  },

  serialize(value: InvestigationSubjectContainerAppVariant): any {
    return {
      ...extraProperties(value, ["id", "kind"]),
      id: value.id,
      kind: value.kind ?? "container_app",
    };
  },
};
