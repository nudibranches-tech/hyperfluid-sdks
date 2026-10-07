// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): AiClassifyRequestBody {
    return {
      ...extraProperties(json, ["data_dock_id", "model_name", "table_fqdns"]),
      dataDockId: json["data_dock_id"],
      modelName: json["model_name"],
      tableFqdns: json["table_fqdns"],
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
