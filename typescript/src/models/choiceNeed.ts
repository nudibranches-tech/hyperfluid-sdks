// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type YggResourceKind, YggResourceKindSerializer } from "./yggResourceKind.js";
/** A resource a choice would need, as the reader names it. */
export interface ChoiceNeed {
  kind: YggResourceKind | (string & {});
  /** For a `model`: what it is for (`chat`, `embeddings`, `ocr`, `vision`). */
  purpose?: string | null | undefined;
}

/** Converts `ChoiceNeed` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChoiceNeedSerializer = {
  parse(json: any, path = "$"): ChoiceNeed {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "purpose"]),
      kind: YggResourceKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      purpose:
        json["purpose"] != null
          ? decodeString(json["purpose"], path, "purpose")
          : json["purpose"],
    };
  },

  serialize(value: ChoiceNeed): any {
    return {
      ...extraProperties(value, ["kind", "purpose"]),
      kind: YggResourceKindSerializer.serialize(value.kind),
      purpose: value.purpose,
    };
  },
};
