// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type MatchingTag, MatchingTagSerializer } from "./matchingTag.js";
/** How a tag pattern read the repository's tags. */
export interface TagReport {
  /** Tags the pattern does not read (at most 50). */
  ignored: string[];
  ignoredCount: number;
  /** Matching tags, highest version first (at most 50). */
  matching: MatchingTag[];
  matchingCount: number;
  /** The tag that would be deployed. */
  selected?: string | null | undefined;
}

/** Converts `TagReport` values from (`parse`) and to (`serialize`) their JSON form. */
export const TagReportSerializer = {
  parse(json: any, path = "$"): TagReport {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "ignored",
        "ignored_count",
        "matching",
        "matching_count",
        "selected",
      ]),
      ignored: decodeList(
        json["ignored"],
        path,
        "ignored",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      ignoredCount: decodeInteger(json["ignored_count"], path, "ignored_count"),
      matching: decodeList(
        json["matching"],
        path,
        "matching",
        (item: any, p: string, i: number) =>
          MatchingTagSerializer.parse(item, decodePath(p, i))
      ),
      matchingCount: decodeInteger(json["matching_count"], path, "matching_count"),
      selected:
        json["selected"] != null
          ? decodeString(json["selected"], path, "selected")
          : json["selected"],
    };
  },

  serialize(value: TagReport): any {
    return {
      ...extraProperties(value, [
        "ignored",
        "ignoredCount",
        "matching",
        "matchingCount",
        "selected",
      ]),
      ignored: value.ignored,
      ignored_count: value.ignoredCount,
      matching: value.matching.map((item: any) => MatchingTagSerializer.serialize(item)),
      matching_count: value.matchingCount,
      selected: value.selected,
    };
  },
};
