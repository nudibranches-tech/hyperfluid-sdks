// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** Model reasoning / thinking trace. */
export interface MessagePartReasoningVariant {
  /**
   * How long it took, in milliseconds; absent while it runs and on
   * engines that do not say.
   */
  durationMs?: number | null | undefined;
  /** Id of the part (`prt_...`). */
  id?: string | null | undefined;
  kind: "reasoning";
  text: string;
}

/** Converts `MessagePartReasoningVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const MessagePartReasoningVariantSerializer = {
  parse(json: any, path = "$"): MessagePartReasoningVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["duration_ms", "id", "kind", "text"]),
      durationMs:
        json["duration_ms"] != null
          ? decodeInteger(json["duration_ms"], path, "duration_ms")
          : json["duration_ms"],
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "reasoning")
          : "reasoning",
      text: decodeString(json["text"], path, "text"),
    };
  },

  serialize(value: MessagePartReasoningVariant): any {
    return {
      ...extraProperties(value, ["durationMs", "id", "kind", "text"]),
      duration_ms: value.durationMs,
      id: value.id,
      kind: value.kind ?? "reasoning",
      text: value.text,
    };
  },
};
