// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type LlmKeyLimitRequest,
  LlmKeyLimitRequestSerializer,
} from "./llmKeyLimitRequest.js";

export interface RequestPayloadLlmKeyLimitVariant {
  kind: "llm_key_limit";
  payload: LlmKeyLimitRequest;
}

/** Converts `RequestPayloadLlmKeyLimitVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RequestPayloadLlmKeyLimitVariantSerializer = {
  parse(json: any, path = "$"): RequestPayloadLlmKeyLimitVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "payload"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "llm_key_limit")
          : "llm_key_limit",
      payload: LlmKeyLimitRequestSerializer.parse(
        json["payload"],
        decodePath(path, "payload")
      ),
    };
  },

  serialize(value: RequestPayloadLlmKeyLimitVariant): any {
    return {
      ...extraProperties(value, ["kind", "payload"]),
      kind: value.kind ?? "llm_key_limit",
      payload: LlmKeyLimitRequestSerializer.serialize(value.payload),
    };
  },
};
