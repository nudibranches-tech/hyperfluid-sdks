// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type BuildStarted, BuildStartedSerializer } from "./buildStarted.js";
/** The Builder, or the build of the app, was started. */
export interface ProgressEventStartedVariant {
  started: BuildStarted;
  type: "started";
}

/** Converts `ProgressEventStartedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProgressEventStartedVariantSerializer = {
  parse(json: any, path = "$"): ProgressEventStartedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["started", "type"]),
      started: BuildStartedSerializer.parse(json["started"], decodePath(path, "started")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "started")
          : "started",
    };
  },

  serialize(value: ProgressEventStartedVariant): any {
    return {
      ...extraProperties(value, ["started", "type"]),
      started: BuildStartedSerializer.serialize(value.started),
      type: value.type ?? "started",
    };
  },
};
