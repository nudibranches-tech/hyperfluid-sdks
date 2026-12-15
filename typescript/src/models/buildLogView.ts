// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type LogSection, LogSectionSerializer } from "./logSection.js";
/** A slice of a Build's kept log, by line. */
export interface BuildLogView {
  buildId: string;
  /** The first line given (from 1). */
  from: number;
  lines: string[];
  sections: LogSection[];
  /** The last line given; `from - 1` when none is. */
  to: number;
  /** How many lines the log has. */
  total: number;
}

/** Converts `BuildLogView` values from (`parse`) and to (`serialize`) their JSON form. */
export const BuildLogViewSerializer = {
  parse(json: any, path = "$"): BuildLogView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["build_id", "from", "lines", "sections", "to", "total"]),
      buildId: decodeString(json["build_id"], path, "build_id"),
      from: decodeInteger(json["from"], path, "from"),
      lines: decodeList(json["lines"], path, "lines", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      sections: decodeList(
        json["sections"],
        path,
        "sections",
        (item: any, p: string, i: number) =>
          LogSectionSerializer.parse(item, decodePath(p, i))
      ),
      to: decodeInteger(json["to"], path, "to"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: BuildLogView): any {
    return {
      ...extraProperties(value, ["buildId", "from", "lines", "sections", "to", "total"]),
      build_id: value.buildId,
      from: value.from,
      lines: value.lines,
      sections: value.sections.map((item: any) => LogSectionSerializer.serialize(item)),
      to: value.to,
      total: value.total,
    };
  },
};
