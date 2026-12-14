// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type VersionNeed, VersionNeedSerializer } from "./versionNeed.js";
/**
 * One version of the app the Assistant suggests: what it is for, what it does, the capabilities
 * it adds and what it needs on top of the versions before it.
 */
export interface DraftVersion {
  /** The slugs of the capabilities it adds. */
  capabilities: string[];
  /** What a person can do with it: two or three short phrases. */
  does?: string[] | undefined;
  /** 1, 2 or 3. */
  n: number;
  /** What it needs that the versions before it do not have. */
  needs?: VersionNeed[] | undefined;
  summary?: string | undefined;
  /** What it is for, in a few words. */
  title: string;
}

/** Converts `DraftVersion` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftVersionSerializer = {
  parse(json: any, path = "$"): DraftVersion {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "capabilities",
        "does",
        "n",
        "needs",
        "summary",
        "title",
      ]),
      capabilities: decodeList(
        json["capabilities"],
        path,
        "capabilities",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      does:
        json["does"] != null
          ? decodeList(json["does"], path, "does", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
      n: decodeInteger(json["n"], path, "n"),
      needs:
        json["needs"] != null
          ? decodeList(json["needs"], path, "needs", (item: any, p: string, i: number) =>
              VersionNeedSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      summary:
        json["summary"] != null
          ? decodeString(json["summary"], path, "summary")
          : undefined,
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: DraftVersion): any {
    return {
      ...extraProperties(value, [
        "capabilities",
        "does",
        "n",
        "needs",
        "summary",
        "title",
      ]),
      capabilities: value.capabilities,
      does: value.does,
      n: value.n,
      needs:
        value.needs != null
          ? value.needs.map((item: any) => VersionNeedSerializer.serialize(item))
          : undefined,
      summary: value.summary,
      title: value.title,
    };
  },
};
