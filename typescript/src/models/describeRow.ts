// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type DescribeArea, DescribeAreaSerializer } from "./describeArea.js";
import { type DescribeOrigin, DescribeOriginSerializer } from "./describeOrigin.js";
import { type DescribeProposal, DescribeProposalSerializer } from "./describeProposal.js";
import { type PageRender, PageRenderSerializer } from "./pageRender.js";
import { type RowStatus, RowStatusSerializer } from "./rowStatus.js";
/** One proposal of a describe Change, as stored and as shown. */
export interface DescribeRow {
  area: DescribeArea | (string & {});
  /** The Assistant wrote it (or named it, for a crawled page). */
  byAi: boolean;
  /** "6 fields", "web · :8000". */
  detail?: string | null | undefined;
  /** `d1`, `d2`… in the order they were proposed. */
  id: string;
  /** Why it cannot be kept as it is (it does not apply to the branch). */
  issue?: string | null | undefined;
  origin: DescribeOrigin;
  /** The page template a crawl found (`/batches/{id}`): what the Assistant names. */
  page?: string | null | undefined;
  proposal: DescribeProposal;
  render?: PageRender | null | undefined;
  status: RowStatus | (string & {});
  /** "Part app", "Entity batch", "QC lead", "/batches". */
  title: string;
}

/** Converts `DescribeRow` values from (`parse`) and to (`serialize`) their JSON form. */
export const DescribeRowSerializer = {
  parse(json: any, path = "$"): DescribeRow {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "area",
        "by_ai",
        "detail",
        "id",
        "issue",
        "origin",
        "page",
        "proposal",
        "render",
        "status",
        "title",
      ]),
      area: DescribeAreaSerializer.parse(json["area"], decodePath(path, "area")),
      byAi: decodeBoolean(json["by_ai"], path, "by_ai"),
      detail:
        json["detail"] != null
          ? decodeString(json["detail"], path, "detail")
          : json["detail"],
      id: decodeString(json["id"], path, "id"),
      issue:
        json["issue"] != null
          ? decodeString(json["issue"], path, "issue")
          : json["issue"],
      origin: DescribeOriginSerializer.parse(json["origin"], decodePath(path, "origin")),
      page:
        json["page"] != null ? decodeString(json["page"], path, "page") : json["page"],
      proposal: DescribeProposalSerializer.parse(
        json["proposal"],
        decodePath(path, "proposal")
      ),
      render:
        json["render"] != null
          ? PageRenderSerializer.parse(json["render"], decodePath(path, "render"))
          : json["render"],
      status: RowStatusSerializer.parse(json["status"], decodePath(path, "status")),
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: DescribeRow): any {
    return {
      ...extraProperties(value, [
        "area",
        "byAi",
        "detail",
        "id",
        "issue",
        "origin",
        "page",
        "proposal",
        "render",
        "status",
        "title",
      ]),
      area: DescribeAreaSerializer.serialize(value.area),
      by_ai: value.byAi,
      detail: value.detail,
      id: value.id,
      issue: value.issue,
      origin: DescribeOriginSerializer.serialize(value.origin),
      page: value.page,
      proposal: DescribeProposalSerializer.serialize(value.proposal),
      render:
        value.render != null
          ? PageRenderSerializer.serialize(value.render)
          : value.render,
      status: RowStatusSerializer.serialize(value.status),
      title: value.title,
    };
  },
};
