// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type EgressFlowSummaryDto,
  EgressFlowSummaryDtoSerializer,
} from "./egressFlowSummaryDto.js";
/**
 * Aggregated egress flows for a workstation pod. Best-effort: Hubble
 * Relay's ring buffer, not a complete historical record — see the module doc.
 */
export interface DevWorkstationEgressFlowsResponse {
  flows: EgressFlowSummaryDto[];
  /** Effective lookback window this response covers, in seconds. */
  windowSecs: number;
}

/** Converts `DevWorkstationEgressFlowsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DevWorkstationEgressFlowsResponseSerializer = {
  parse(json: any, path = "$"): DevWorkstationEgressFlowsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["flows", "window_secs"]),
      flows: decodeList(json["flows"], path, "flows", (item: any, p: string, i: number) =>
        EgressFlowSummaryDtoSerializer.parse(item, decodePath(p, i))
      ),
      windowSecs: decodeInteger(json["window_secs"], path, "window_secs"),
    };
  },

  serialize(value: DevWorkstationEgressFlowsResponse): any {
    return {
      ...extraProperties(value, ["flows", "windowSecs"]),
      flows: value.flows.map((item: any) =>
        EgressFlowSummaryDtoSerializer.serialize(item)
      ),
      window_secs: value.windowSecs,
    };
  },
};
