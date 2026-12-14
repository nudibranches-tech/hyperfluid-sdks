// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type BuildView, BuildViewSerializer } from "./buildView.js";
import { type LogSection, LogSectionSerializer } from "./logSection.js";
import { type TestedItem, TestedItemSerializer } from "./testedItem.js";
/**
 * A Build as the Code tab and the test drawer show it: its tests bound to the Spec items they
 * prove, and what of its log the console keeps.
 */
export interface BuildDetail {
  build: BuildView;
  /** What went wrong reading the Spec at the built commit (the tests then stay unbound). */
  issues: string[];
  /** The items the tests' names bind to. */
  items: TestedItem[];
  /** How many lines the kept log has; `None` when the console kept none. */
  logLines?: number | null | undefined;
  /** The kept log's sections; empty when the console kept no log of this Build. */
  logSections: LogSection[];
}

/** Converts `BuildDetail` values from (`parse`) and to (`serialize`) their JSON form. */
export const BuildDetailSerializer = {
  parse(json: any, path = "$"): BuildDetail {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["build", "issues", "items", "log_lines", "log_sections"]),
      build: BuildViewSerializer.parse(json["build"], decodePath(path, "build")),
      issues: decodeList(
        json["issues"],
        path,
        "issues",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        TestedItemSerializer.parse(item, decodePath(p, i))
      ),
      logLines:
        json["log_lines"] != null
          ? decodeInteger(json["log_lines"], path, "log_lines")
          : json["log_lines"],
      logSections: decodeList(
        json["log_sections"],
        path,
        "log_sections",
        (item: any, p: string, i: number) =>
          LogSectionSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: BuildDetail): any {
    return {
      ...extraProperties(value, ["build", "issues", "items", "logLines", "logSections"]),
      build: BuildViewSerializer.serialize(value.build),
      issues: value.issues,
      items: value.items.map((item: any) => TestedItemSerializer.serialize(item)),
      log_lines: value.logLines,
      log_sections: value.logSections.map((item: any) =>
        LogSectionSerializer.serialize(item)
      ),
    };
  },
};
