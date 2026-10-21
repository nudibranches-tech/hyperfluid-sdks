// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeMap,
  decodeObject,
  decodeString,
} from "../decode.js";
/**
 * A model in the catalog, in our units.
 *
 * Token prices are micro-credits per million tokens; unit prices are
 * micro-credits per image / request / search. One credit is one US dollar of
 * upstream cost — see [`price`](super::price) for why none of this is a float.
 */
export interface CatalogModel {
  available: boolean;
  cacheReadMicroCreditsPerMtok?: number | null | undefined;
  cacheWriteMicroCreditsPerMtok?: number | null | undefined;
  completionMicroCreditsPerMtok: number;
  contextLength?: number | null | undefined;
  description: string;
  displayName: string;
  firstSeenAt: Date;
  /**
   * The model quotes a different price above some prompt length. The tiers
   * are in `pricing["overrides"]`.
   */
  hasPriceTiers: boolean;
  imageMicroCreditsPerUnit?: number | null | undefined;
  inputModalities: string[];
  internalReasoningMicroCreditsPerMtok?: number | null | undefined;
  lastSeenAt: Date;
  maxCompletionTokens?: number | null | undefined;
  modelId: string;
  outputModalities: string[];
  pricing: { [key: string]: unknown };
  promptMicroCreditsPerMtok: number;
  requestMicroCreditsPerUnit?: number | null | undefined;
  supportedParameters: string[];
  tokenizer?: string | null | undefined;
  updatedAt: Date;
  vendor: string;
  webSearchMicroCreditsPerUnit?: number | null | undefined;
}

/** Converts `CatalogModel` values from (`parse`) and to (`serialize`) their JSON form. */
export const CatalogModelSerializer = {
  parse(json: any, path = "$"): CatalogModel {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "available",
        "cache_read_micro_credits_per_mtok",
        "cache_write_micro_credits_per_mtok",
        "completion_micro_credits_per_mtok",
        "context_length",
        "description",
        "display_name",
        "first_seen_at",
        "has_price_tiers",
        "image_micro_credits_per_unit",
        "input_modalities",
        "internal_reasoning_micro_credits_per_mtok",
        "last_seen_at",
        "max_completion_tokens",
        "model_id",
        "output_modalities",
        "pricing",
        "prompt_micro_credits_per_mtok",
        "request_micro_credits_per_unit",
        "supported_parameters",
        "tokenizer",
        "updated_at",
        "vendor",
        "web_search_micro_credits_per_unit",
      ]),
      available: decodeBoolean(json["available"], path, "available"),
      cacheReadMicroCreditsPerMtok:
        json["cache_read_micro_credits_per_mtok"] != null
          ? decodeInteger(
              json["cache_read_micro_credits_per_mtok"],
              path,
              "cache_read_micro_credits_per_mtok"
            )
          : json["cache_read_micro_credits_per_mtok"],
      cacheWriteMicroCreditsPerMtok:
        json["cache_write_micro_credits_per_mtok"] != null
          ? decodeInteger(
              json["cache_write_micro_credits_per_mtok"],
              path,
              "cache_write_micro_credits_per_mtok"
            )
          : json["cache_write_micro_credits_per_mtok"],
      completionMicroCreditsPerMtok: decodeInteger(
        json["completion_micro_credits_per_mtok"],
        path,
        "completion_micro_credits_per_mtok"
      ),
      contextLength:
        json["context_length"] != null
          ? decodeInteger(json["context_length"], path, "context_length")
          : json["context_length"],
      description: decodeString(json["description"], path, "description"),
      displayName: decodeString(json["display_name"], path, "display_name"),
      firstSeenAt: decodeDateTime(json["first_seen_at"], path, "first_seen_at"),
      hasPriceTiers: decodeBoolean(json["has_price_tiers"], path, "has_price_tiers"),
      imageMicroCreditsPerUnit:
        json["image_micro_credits_per_unit"] != null
          ? decodeInteger(
              json["image_micro_credits_per_unit"],
              path,
              "image_micro_credits_per_unit"
            )
          : json["image_micro_credits_per_unit"],
      inputModalities: decodeList(
        json["input_modalities"],
        path,
        "input_modalities",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      internalReasoningMicroCreditsPerMtok:
        json["internal_reasoning_micro_credits_per_mtok"] != null
          ? decodeInteger(
              json["internal_reasoning_micro_credits_per_mtok"],
              path,
              "internal_reasoning_micro_credits_per_mtok"
            )
          : json["internal_reasoning_micro_credits_per_mtok"],
      lastSeenAt: decodeDateTime(json["last_seen_at"], path, "last_seen_at"),
      maxCompletionTokens:
        json["max_completion_tokens"] != null
          ? decodeInteger(json["max_completion_tokens"], path, "max_completion_tokens")
          : json["max_completion_tokens"],
      modelId: decodeString(json["model_id"], path, "model_id"),
      outputModalities: decodeList(
        json["output_modalities"],
        path,
        "output_modalities",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      pricing: decodeMap(json["pricing"], path, "pricing", (entry: any) => entry),
      promptMicroCreditsPerMtok: decodeInteger(
        json["prompt_micro_credits_per_mtok"],
        path,
        "prompt_micro_credits_per_mtok"
      ),
      requestMicroCreditsPerUnit:
        json["request_micro_credits_per_unit"] != null
          ? decodeInteger(
              json["request_micro_credits_per_unit"],
              path,
              "request_micro_credits_per_unit"
            )
          : json["request_micro_credits_per_unit"],
      supportedParameters: decodeList(
        json["supported_parameters"],
        path,
        "supported_parameters",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      tokenizer:
        json["tokenizer"] != null
          ? decodeString(json["tokenizer"], path, "tokenizer")
          : json["tokenizer"],
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      vendor: decodeString(json["vendor"], path, "vendor"),
      webSearchMicroCreditsPerUnit:
        json["web_search_micro_credits_per_unit"] != null
          ? decodeInteger(
              json["web_search_micro_credits_per_unit"],
              path,
              "web_search_micro_credits_per_unit"
            )
          : json["web_search_micro_credits_per_unit"],
    };
  },

  serialize(value: CatalogModel): any {
    return {
      ...extraProperties(value, [
        "available",
        "cacheReadMicroCreditsPerMtok",
        "cacheWriteMicroCreditsPerMtok",
        "completionMicroCreditsPerMtok",
        "contextLength",
        "description",
        "displayName",
        "firstSeenAt",
        "hasPriceTiers",
        "imageMicroCreditsPerUnit",
        "inputModalities",
        "internalReasoningMicroCreditsPerMtok",
        "lastSeenAt",
        "maxCompletionTokens",
        "modelId",
        "outputModalities",
        "pricing",
        "promptMicroCreditsPerMtok",
        "requestMicroCreditsPerUnit",
        "supportedParameters",
        "tokenizer",
        "updatedAt",
        "vendor",
        "webSearchMicroCreditsPerUnit",
      ]),
      available: value.available,
      cache_read_micro_credits_per_mtok: value.cacheReadMicroCreditsPerMtok,
      cache_write_micro_credits_per_mtok: value.cacheWriteMicroCreditsPerMtok,
      completion_micro_credits_per_mtok: value.completionMicroCreditsPerMtok,
      context_length: value.contextLength,
      description: value.description,
      display_name: value.displayName,
      first_seen_at: value.firstSeenAt,
      has_price_tiers: value.hasPriceTiers,
      image_micro_credits_per_unit: value.imageMicroCreditsPerUnit,
      input_modalities: value.inputModalities,
      internal_reasoning_micro_credits_per_mtok:
        value.internalReasoningMicroCreditsPerMtok,
      last_seen_at: value.lastSeenAt,
      max_completion_tokens: value.maxCompletionTokens,
      model_id: value.modelId,
      output_modalities: value.outputModalities,
      pricing: value.pricing,
      prompt_micro_credits_per_mtok: value.promptMicroCreditsPerMtok,
      request_micro_credits_per_unit: value.requestMicroCreditsPerUnit,
      supported_parameters: value.supportedParameters,
      tokenizer: value.tokenizer,
      updated_at: value.updatedAt,
      vendor: value.vendor,
      web_search_micro_credits_per_unit: value.webSearchMicroCreditsPerUnit,
    };
  },
};
