// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type ExportedImage, ExportedImageSerializer } from "./exportedImage.js";
import { type IncompleteReason, IncompleteReasonSerializer } from "./incompleteReason.js";
/** An image whose entries may miss vulnerabilities. */
export interface IncompleteImage extends ExportedImage {
  /** At least one. */
  reasons: (IncompleteReason | (string & {}))[];
}

/** Converts `IncompleteImage` values from (`parse`) and to (`serialize`) their JSON form. */
export const IncompleteImageSerializer = {
  parse(json: any, path = "$"): IncompleteImage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "reasons",
        "digest",
        "environment",
        "image",
        "kind",
        "namespace",
        "workload",
      ]),
      ...pickProperties(ExportedImageSerializer.parse(json, path), [
        "digest",
        "environment",
        "image",
        "kind",
        "namespace",
        "workload",
      ]),
      reasons: decodeList(
        json["reasons"],
        path,
        "reasons",
        (item: any, p: string, i: number) =>
          IncompleteReasonSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: IncompleteImage): any {
    return {
      ...extraProperties(value, [
        "reasons",
        "digest",
        "environment",
        "image",
        "kind",
        "namespace",
        "workload",
      ]),
      ...pickProperties(ExportedImageSerializer.serialize(value), [
        "digest",
        "environment",
        "image",
        "kind",
        "namespace",
        "workload",
      ]),
      reasons: value.reasons.map((item: any) =>
        IncompleteReasonSerializer.serialize(item)
      ),
    };
  },
};
