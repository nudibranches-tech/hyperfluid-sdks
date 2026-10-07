// this file is @generated
import { extraProperties } from "../json.js";
import { type ObservedFlow, ObservedFlowSerializer } from "./observedFlow.js";

export interface ObservedFlows {
  /**
   * `false` when Hubble metrics are absent (Cilium not installed, or the
   * dev cluster's Hubble metrics aren't scraped) — the UI degrades to
   * "not available" rather than showing an empty (and misleadingly
   * reassuring) flow list.
   */
  available: boolean;
  flows: ObservedFlow[];
  window: string;
}

/** Converts `ObservedFlows` values from (`parse`) and to (`serialize`) their JSON form. */
export const ObservedFlowsSerializer = {
  parse(json: any): ObservedFlows {
    return {
      ...extraProperties(json, ["available", "flows", "window"]),
      available: json["available"],
      flows: json["flows"].map((item: any) => ObservedFlowSerializer.parse(item)),
      window: json["window"],
    };
  },

  serialize(value: ObservedFlows): any {
    return {
      ...extraProperties(value, ["available", "flows", "window"]),
      available: value.available,
      flows: value.flows.map((item: any) => ObservedFlowSerializer.serialize(item)),
      window: value.window,
    };
  },
};
