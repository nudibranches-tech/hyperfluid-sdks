// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): SqlCopilotRequest {
    return {
      ...extraProperties(json, ["data_dock_id", "model", "prompt", "repair"]),
      dataDockId: json["data_dock_id"],
      model: json["model"],
      prompt: json["prompt"],
      repair:
        json["repair"] != null
          ? SqlCopilotRepairContextSerializer.parse(json["repair"])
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
