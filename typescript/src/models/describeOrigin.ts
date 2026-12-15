// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type OriginSource, OriginSourceSerializer } from "./originSource.js";
/**
 * The origin chip of a proposal: "yggdrasil.yaml l.4", "migrations/…_batches.sql l.3",
 * "Template Internal web app (Python) 1", "A-2 role 'QC lead'", "Crawled /batches · Build b-…",
 * "AI · app/routes.py l.12–40".
 */
export interface DescribeOrigin {
  /** The Build a crawled page was rendered from. */
  buildId?: string | null | undefined;
  /** What the source says: the role's words, the crawled page, the template's name. */
  detail?: string | null | undefined;
  /** The item it was read from (`a2`). */
  item?: string | null | undefined;
  /** The first line (1-based). */
  line?: number | null | undefined;
  /** The last line, when it spans several. */
  lineEnd?: number | null | undefined;
  /** The file (from the repository root), or the template's id. */
  path?: string | null | undefined;
  source: OriginSource | (string & {});
}

/** Converts `DescribeOrigin` values from (`parse`) and to (`serialize`) their JSON form. */
export const DescribeOriginSerializer = {
  parse(json: any, path = "$"): DescribeOrigin {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "build_id",
        "detail",
        "item",
        "line",
        "line_end",
        "path",
        "source",
      ]),
      buildId:
        json["build_id"] != null
          ? decodeString(json["build_id"], path, "build_id")
          : json["build_id"],
      detail:
        json["detail"] != null
          ? decodeString(json["detail"], path, "detail")
          : json["detail"],
      item:
        json["item"] != null ? decodeString(json["item"], path, "item") : json["item"],
      line:
        json["line"] != null ? decodeInteger(json["line"], path, "line") : json["line"],
      lineEnd:
        json["line_end"] != null
          ? decodeInteger(json["line_end"], path, "line_end")
          : json["line_end"],
      path:
        json["path"] != null ? decodeString(json["path"], path, "path") : json["path"],
      source: OriginSourceSerializer.parse(json["source"], decodePath(path, "source")),
    };
  },

  serialize(value: DescribeOrigin): any {
    return {
      ...extraProperties(value, [
        "buildId",
        "detail",
        "item",
        "line",
        "lineEnd",
        "path",
        "source",
      ]),
      build_id: value.buildId,
      detail: value.detail,
      item: value.item,
      line: value.line,
      line_end: value.lineEnd,
      path: value.path,
      source: OriginSourceSerializer.serialize(value.source),
    };
  },
};
