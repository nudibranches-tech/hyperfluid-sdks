// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ManifestOutcome, ManifestOutcomeSerializer } from "./manifestOutcome.js";

export interface ManifestResult {
  /**
   * Why a document is refused: a lint rule (`HC001` to `HC011`), the code the resource's own
   * create route answers, or an access refusal (`forbidden`, `feature_disabled`).
   */
  code?: string | null | undefined;
  /** The document's position among the non-empty documents, from 0. */
  index: number;
  /** The document's kind, when it is one of the five. */
  kind?: string | null | undefined;
  /** `metadata.name`, when it is a plain name. */
  name?: string | null | undefined;
  outcome: ManifestOutcome | (string & {});
  /** Where in the document, as a JSON pointer. */
  pointer?: string | null | undefined;
}

/** Converts `ManifestResult` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManifestResultSerializer = {
  parse(json: any, path = "$"): ManifestResult {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["code", "index", "kind", "name", "outcome", "pointer"]),
      code:
        json["code"] != null ? decodeString(json["code"], path, "code") : json["code"],
      index: decodeInteger(json["index"], path, "index"),
      kind:
        json["kind"] != null ? decodeString(json["kind"], path, "kind") : json["kind"],
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      outcome: ManifestOutcomeSerializer.parse(
        json["outcome"],
        decodePath(path, "outcome")
      ),
      pointer:
        json["pointer"] != null
          ? decodeString(json["pointer"], path, "pointer")
          : json["pointer"],
    };
  },

  serialize(value: ManifestResult): any {
    return {
      ...extraProperties(value, ["code", "index", "kind", "name", "outcome", "pointer"]),
      code: value.code,
      index: value.index,
      kind: value.kind,
      name: value.name,
      outcome: ManifestOutcomeSerializer.serialize(value.outcome),
      pointer: value.pointer,
    };
  },
};
