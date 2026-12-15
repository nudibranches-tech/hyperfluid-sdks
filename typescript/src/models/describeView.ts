// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type AssistantState, AssistantStateSerializer } from "./assistantState.js";
import { type CrawlState, CrawlStateSerializer } from "./crawlState.js";
import { type DescribeCounts, DescribeCountsSerializer } from "./describeCounts.js";
import { type DescribeRow, DescribeRowSerializer } from "./describeRow.js";
/** A describe Change's proposals as the Spec tab reads them (`GET …/changes/{id}/describe`). */
export interface DescribeView {
  assistant: AssistantState;
  changeId: string;
  counts: DescribeCounts;
  crawl: CrawlState;
  rows: DescribeRow[];
}

/** Converts `DescribeView` values from (`parse`) and to (`serialize`) their JSON form. */
export const DescribeViewSerializer = {
  parse(json: any, path = "$"): DescribeView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["assistant", "change_id", "counts", "crawl", "rows"]),
      assistant: AssistantStateSerializer.parse(
        json["assistant"],
        decodePath(path, "assistant")
      ),
      changeId: decodeString(json["change_id"], path, "change_id"),
      counts: DescribeCountsSerializer.parse(json["counts"], decodePath(path, "counts")),
      crawl: CrawlStateSerializer.parse(json["crawl"], decodePath(path, "crawl")),
      rows: decodeList(json["rows"], path, "rows", (item: any, p: string, i: number) =>
        DescribeRowSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: DescribeView): any {
    return {
      ...extraProperties(value, ["assistant", "changeId", "counts", "crawl", "rows"]),
      assistant: AssistantStateSerializer.serialize(value.assistant),
      change_id: value.changeId,
      counts: DescribeCountsSerializer.serialize(value.counts),
      crawl: CrawlStateSerializer.serialize(value.crawl),
      rows: value.rows.map((item: any) => DescribeRowSerializer.serialize(item)),
    };
  },
};
