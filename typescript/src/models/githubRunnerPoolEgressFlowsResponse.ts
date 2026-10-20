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
/**
 * Aggregated egress flows for one CI Farm runner pool, forwarded and blocked.
 *
 * Scoped to the pool the same way the logs are — by the
 * `hyperfluid.io/github-runner` pod label — because runner pods are ephemeral
 * (ARC replaces them after every job) and every pool of a harbor shares one
 * namespace, so neither the pod name nor the namespace identifies a pool.
 *
 * Best-effort by construction: Hubble Relay keeps a bounded in-memory ring
 * buffer, so this answers "what happened in the last few minutes", never "what
 * has this pool ever dialled". That is the right shape for the job it does —
 * a user reads it right after a workflow step failed, and the destination they
 * need is the one that was just blocked.
 */
export interface GithubRunnerPoolEgressFlowsResponse {
  flows: EgressFlowSummaryDto[];
  /** `"{harbor_id}/{pool_name}"` — see [`pool_resource_id`]. */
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
