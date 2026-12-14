// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type YggResourceKind, YggResourceKindSerializer } from "./yggResourceKind.js";
/** Something a version needs from the platform, in everyday words. */
export interface VersionNeed {
  kind: YggResourceKind;
  /**
   * What a model is for: `chat`, `embeddings`, `ocr` or `vision` (`chat` when absent). Only for
   * a model.
   */
  model?: string | null | undefined;
  /** What it is, as the person reads it ("A database for the team"). */
  purpose: string;
  /** Why the version needs it, in one short sentence. */
  why?: string | undefined;
}

/** Converts `VersionNeed` values from (`parse`) and to (`serialize`) their JSON form. */
export const VersionNeedSerializer = {
  parse(json: any, path = "$"): VersionNeed {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "model", "purpose", "why"]),
      kind: YggResourceKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      purpose: decodeString(json["purpose"], path, "purpose"),
      why: json["why"] != null ? decodeString(json["why"], path, "why") : undefined,
    };
  },

  serialize(value: VersionNeed): any {
    return {
      ...extraProperties(value, ["kind", "model", "purpose", "why"]),
      kind: YggResourceKindSerializer.serialize(value.kind),
      model: value.model,
      purpose: value.purpose,
      why: value.why,
    };
  },
};
