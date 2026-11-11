// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodePath, decodeString } from "../decode.js";
import { type SystemOneAnswer, SystemOneAnswerSerializer } from "./systemOneAnswer.js";
import { type SystemOneUsage, SystemOneUsageSerializer } from "./systemOneUsage.js";
/**
 * TypeSafe's `SystemOneResponse`, plus Hyperfluid's `id`, `object` and
 * `usage.decisions`.
 */
export interface SystemOneResponse {
  /** Keyed by question name, in request order. */
  answers: { [key: string]: SystemOneAnswer };
  /** Hyperfluid: `dec-<uuid v4>`, the gateway request id. */
  id?: string | null | undefined;
  model: string;
  /** Hyperfluid: always `decision`. */
  object?: string | null | undefined;
  usage: SystemOneUsage;
}

/** Converts `SystemOneResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const SystemOneResponseSerializer = {
  parse(json: any, path = "$"): SystemOneResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["answers", "id", "model", "object", "usage"]),
      answers: decodeMap(
        json["answers"],
        path,
        "answers",
        (entry: any, p: string, key: string) =>
          SystemOneAnswerSerializer.parse(entry, decodePath(p, key))
      ),
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      model: decodeString(json["model"], path, "model"),
      object:
        json["object"] != null
          ? decodeString(json["object"], path, "object")
          : json["object"],
      usage: SystemOneUsageSerializer.parse(json["usage"], decodePath(path, "usage")),
    };
  },

  serialize(value: SystemOneResponse): any {
    return {
      ...extraProperties(value, ["answers", "id", "model", "object", "usage"]),
      answers: Object.fromEntries(
        Object.entries(value.answers).map(([key, entry]) => [
          key,
          SystemOneAnswerSerializer.serialize(entry),
        ])
      ),
      id: value.id,
      model: value.model,
      object: value.object,
      usage: SystemOneUsageSerializer.serialize(value.usage),
    };
  },
};
