// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodeString } from "../decode.js";
/** Extra configuration for the model serving instance. */
export interface ModelConfig {
  /** Extra CLI arguments passed to the runtime */
  extraArgs?: string[] | undefined;
  /** Maximum model context length (vLLM --max-model-len) */
  maxModelLen?: number | null | undefined;
  /** Served model name override */
  servedModelName?: string | null | undefined;
  /** Custom storage URI (e.g. s3:// or pvc://) */
  storageUri?: string | null | undefined;
}

/** Converts `ModelConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelConfigSerializer = {
  parse(json: any, path = "$"): ModelConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "extraArgs",
        "maxModelLen",
        "servedModelName",
        "storageUri",
      ]),
      extraArgs:
        json["extraArgs"] != null
          ? decodeList(
              json["extraArgs"],
              path,
              "extraArgs",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      maxModelLen:
        json["maxModelLen"] != null
          ? decodeInteger(json["maxModelLen"], path, "maxModelLen")
          : json["maxModelLen"],
      servedModelName:
        json["servedModelName"] != null
          ? decodeString(json["servedModelName"], path, "servedModelName")
          : json["servedModelName"],
      storageUri:
        json["storageUri"] != null
          ? decodeString(json["storageUri"], path, "storageUri")
          : json["storageUri"],
    };
  },

  serialize(value: ModelConfig): any {
    return {
      ...extraProperties(value, [
        "extraArgs",
        "maxModelLen",
        "servedModelName",
        "storageUri",
      ]),
      extraArgs: value.extraArgs,
      maxModelLen: value.maxModelLen,
      servedModelName: value.servedModelName,
      storageUri: value.storageUri,
    };
  },
};
