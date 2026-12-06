// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type FixTarget, FixTargetSerializer } from "./fixTarget.js";
import { type ResourceRef, ResourceRefSerializer } from "./resourceRef.js";

export interface SuggestedFix {
  resource: ResourceRef;
  target: FixTarget | (string & {});
  /** At most 200 characters. */
  text: string;
}

/** Converts `SuggestedFix` values from (`parse`) and to (`serialize`) their JSON form. */
export const SuggestedFixSerializer = {
  parse(json: any, path = "$"): SuggestedFix {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["resource", "target", "text"]),
      resource: ResourceRefSerializer.parse(
        json["resource"],
        decodePath(path, "resource")
      ),
      target: FixTargetSerializer.parse(json["target"], decodePath(path, "target")),
      text: decodeString(json["text"], path, "text"),
    };
  },

  serialize(value: SuggestedFix): any {
    return {
      ...extraProperties(value, ["resource", "target", "text"]),
      resource: ResourceRefSerializer.serialize(value.resource),
      target: FixTargetSerializer.serialize(value.target),
      text: value.text,
    };
  },
};
