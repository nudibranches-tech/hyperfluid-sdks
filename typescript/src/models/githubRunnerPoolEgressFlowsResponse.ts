// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type EgressFlowSummaryDto,
  EgressFlowSummaryDtoSerializer,
} from "./egressFlowSummaryDto.js";
/** Aggregated egress flows for one CI Farm runner pool, forwarded and blocked. */
export interface GithubRunnerPoolEgressFlowsResponse {
  flows: EgressFlowSummaryDto[];
  /** `"{harbor_id}/{pool_name}"`. */
  resourceId: string;
  resourceType: string;
  /** Effective lookback window this response covers, in seconds. */
  windowSecs: number;
}

/** Converts `GithubRunnerPoolEgressFlowsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const GithubRunnerPoolEgressFlowsResponseSerializer = {
  parse(json: any, path = "$"): GithubRunnerPoolEgressFlowsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["flows", "resource_id", "resource_type", "window_secs"]),
      flows: decodeList(json["flows"], path, "flows", (item: any, p: string, i: number) =>
        EgressFlowSummaryDtoSerializer.parse(item, decodePath(p, i))
      ),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      resourceType: decodeString(json["resource_type"], path, "resource_type"),
      windowSecs: decodeInteger(json["window_secs"], path, "window_secs"),
    };
  },

  serialize(value: GithubRunnerPoolEgressFlowsResponse): any {
    return {
      ...extraProperties(value, ["flows", "resourceId", "resourceType", "windowSecs"]),
      flows: value.flows.map((item: any) =>
        EgressFlowSummaryDtoSerializer.serialize(item)
      ),
      resource_id: value.resourceId,
      resource_type: value.resourceType,
      window_secs: value.windowSecs,
    };
  },
};
