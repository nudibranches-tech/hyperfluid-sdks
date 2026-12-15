// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** Parts left out to keep the transcript under 4 MiB: the oldest after the prompt. */
export interface TranscriptPartOmittedVariant {
  count: number;
  kind: "omitted";
}

/** Converts `TranscriptPartOmittedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const TranscriptPartOmittedVariantSerializer = {
  parse(json: any, path = "$"): TranscriptPartOmittedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["count", "kind"]),
      count: decodeInteger(json["count"], path, "count"),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "omitted")
          : "omitted",
    };
  },

  serialize(value: TranscriptPartOmittedVariant): any {
    return {
      ...extraProperties(value, ["count", "kind"]),
      count: value.count,
      kind: value.kind ?? "omitted",
    };
  },
};
