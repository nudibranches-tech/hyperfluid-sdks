// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): DevWorkstationEgressFlowsResponse {
    return {
      ...extraProperties(json, ["flows", "window_secs"]),
      flows: json["flows"].map((item: any) => EgressFlowSummaryDtoSerializer.parse(item)),
      windowSecs: json["window_secs"],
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
