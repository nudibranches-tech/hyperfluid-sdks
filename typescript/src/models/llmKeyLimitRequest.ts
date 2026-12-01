// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type LlmKeyLimit, LlmKeyLimitSerializer } from "./llmKeyLimit.js";
/** A higher budget or rate for one of the requester's own API keys. */
export interface LlmKeyLimitRequest {
  apiKeyId: string;
  limit: LlmKeyLimit;
}

/** Converts `LlmKeyLimitRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const LlmKeyLimitRequestSerializer = {
  parse(json: any, path = "$"): LlmKeyLimitRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["api_key_id", "limit"]),
      apiKeyId: decodeString(json["api_key_id"], path, "api_key_id"),
      limit: LlmKeyLimitSerializer.parse(json["limit"], decodePath(path, "limit")),
    };
  },

  serialize(value: LlmKeyLimitRequest): any {
    return {
      ...extraProperties(value, ["apiKeyId", "limit"]),
      api_key_id: value.apiKeyId,
      limit: LlmKeyLimitSerializer.serialize(value.limit),
    };
  },
};
