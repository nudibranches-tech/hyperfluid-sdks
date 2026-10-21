// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** Request for AI classification. */
export interface AiClassifyRequestBody {
  dataDockId: string;
  /** Optional model name (defaults to org's configured model) */
  modelName?: string | null | undefined;
  /** List of fully qualified table names to classify */
  tableFqdns: string[];
}

/** Converts `AiClassifyRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiClassifyRequestBodySerializer = {
  parse(json: any, path = "$"): AiClassifyRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data_dock_id", "model_name", "table_fqdns"]),
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      modelName:
        json["model_name"] != null
          ? decodeString(json["model_name"], path, "model_name")
          : json["model_name"],
      tableFqdns: decodeList(
        json["table_fqdns"],
        path,
        "table_fqdns",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: AiClassifyRequestBody): any {
    return {
      ...extraProperties(value, ["dataDockId", "modelName", "tableFqdns"]),
      data_dock_id: value.dataDockId,
      model_name: value.modelName,
      table_fqdns: value.tableFqdns,
    };
  },
};
