// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  parse(json: any, path = "$"): ObservedFlows {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["available", "flows", "window"]),
      available: decodeBoolean(json["available"], path, "available"),
      flows: decodeList(json["flows"], path, "flows", (item: any, p: string, i: number) =>
        ObservedFlowSerializer.parse(item, decodePath(p, i))
      ),
      window: decodeString(json["window"], path, "window"),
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
