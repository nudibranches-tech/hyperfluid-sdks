// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
} from "../decode.js";
import { type McpCallCounts, McpCallCountsSerializer } from "./mcpCallCounts.js";
import { type McpCallerUsage, McpCallerUsageSerializer } from "./mcpCallerUsage.js";
import { type McpServerUsage, McpServerUsageSerializer } from "./mcpServerUsage.js";
import { type McpToolUsage, McpToolUsageSerializer } from "./mcpToolUsage.js";
import { type McpUsageCoverage, McpUsageCoverageSerializer } from "./mcpUsageCoverage.js";
import { type McpUsagePoint, McpUsagePointSerializer } from "./mcpUsagePoint.js";
/** Tool calls of the organization. They use no tokens and no credits. */
export interface McpUsageView {
  bucketSeconds: number;
  /** The 50 that call the most. */
  callers: McpCallerUsage[];
  coverage: McpUsageCoverage;
  /** The period read, in whole hours. */
  from: Date;
  /** Whether there are others. */
  moreCallers: boolean;
  /** Whether there are others. */
  moreTools: boolean;
  series: McpUsagePoint[];
  servers: McpServerUsage[];
  to: Date;
  /** The 50 most called. */
  tools: McpToolUsage[];
  totals: McpCallCounts;
}

/** Converts `McpUsageView` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpUsageViewSerializer = {
  parse(json: any, path = "$"): McpUsageView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket_seconds",
        "callers",
        "coverage",
        "from",
        "more_callers",
        "more_tools",
        "series",
        "servers",
        "to",
        "tools",
        "totals",
      ]),
      bucketSeconds: decodeInteger(json["bucket_seconds"], path, "bucket_seconds"),
      callers: decodeList(
        json["callers"],
        path,
        "callers",
        (item: any, p: string, i: number) =>
          McpCallerUsageSerializer.parse(item, decodePath(p, i))
      ),
      coverage: McpUsageCoverageSerializer.parse(
        json["coverage"],
        decodePath(path, "coverage")
      ),
      from: decodeDateTime(json["from"], path, "from"),
      moreCallers: decodeBoolean(json["more_callers"], path, "more_callers"),
      moreTools: decodeBoolean(json["more_tools"], path, "more_tools"),
      series: decodeList(
        json["series"],
        path,
        "series",
        (item: any, p: string, i: number) =>
          McpUsagePointSerializer.parse(item, decodePath(p, i))
      ),
      servers: decodeList(
        json["servers"],
        path,
        "servers",
        (item: any, p: string, i: number) =>
          McpServerUsageSerializer.parse(item, decodePath(p, i))
      ),
      to: decodeDateTime(json["to"], path, "to"),
      tools: decodeList(json["tools"], path, "tools", (item: any, p: string, i: number) =>
        McpToolUsageSerializer.parse(item, decodePath(p, i))
      ),
      totals: McpCallCountsSerializer.parse(json["totals"], decodePath(path, "totals")),
    };
  },

  serialize(value: McpUsageView): any {
    return {
      ...extraProperties(value, [
        "bucketSeconds",
        "callers",
        "coverage",
        "from",
        "moreCallers",
        "moreTools",
        "series",
        "servers",
        "to",
        "tools",
        "totals",
      ]),
      bucket_seconds: value.bucketSeconds,
      callers: value.callers.map((item: any) => McpCallerUsageSerializer.serialize(item)),
      coverage: McpUsageCoverageSerializer.serialize(value.coverage),
      from: value.from,
      more_callers: value.moreCallers,
      more_tools: value.moreTools,
      series: value.series.map((item: any) => McpUsagePointSerializer.serialize(item)),
      servers: value.servers.map((item: any) => McpServerUsageSerializer.serialize(item)),
      to: value.to,
      tools: value.tools.map((item: any) => McpToolUsageSerializer.serialize(item)),
      totals: McpCallCountsSerializer.serialize(value.totals),
    };
  },
};
