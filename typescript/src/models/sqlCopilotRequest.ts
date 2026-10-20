// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type SqlCopilotRepairContext,
  SqlCopilotRepairContextSerializer,
} from "./sqlCopilotRepairContext.js";

export interface SqlCopilotRequest {
  /** Data Dock whose schema grounds the generation. */
  dataDockId: string;
  /** Model override; defaults to the platform's generation model. */
  model?: string | null | undefined;
  /**
   * The user's natural-language ask ("insert a daily rollup of order
   * totals into a new table"). May be empty when `repair` drives the
   * request.
   */
  prompt?: string | undefined;
  repair?: SqlCopilotRepairContext | null | undefined;
}

/** Converts `SqlCopilotRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SqlCopilotRequestSerializer = {
  parse(json: any, path = "$"): SqlCopilotRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data_dock_id", "model", "prompt", "repair"]),
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      prompt:
        json["prompt"] != null ? decodeString(json["prompt"], path, "prompt") : undefined,
      repair:
        json["repair"] != null
          ? SqlCopilotRepairContextSerializer.parse(
              json["repair"],
              decodePath(path, "repair")
            )
          : json["repair"],
    };
  },

  serialize(value: SqlCopilotRequest): any {
    return {
      ...extraProperties(value, ["dataDockId", "model", "prompt", "repair"]),
      data_dock_id: value.dataDockId,
      model: value.model,
      prompt: value.prompt,
      repair:
        value.repair != null
          ? SqlCopilotRepairContextSerializer.serialize(value.repair)
          : value.repair,
    };
  },
};
