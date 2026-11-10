// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type PrChecks, PrChecksSerializer } from "./prChecks.js";

export interface PrSummary {
  checks: PrChecks | (string & {});
  /**
   * Whether this PR was opened from a Hyperfluid workstation (branch prefix
   * `hf/`), so the UI can surface "your" PRs first.
   */
  fromWorkstation: boolean;
  /** Source branch (`headRefName`). */
  headRef: string;
  number: number;
  /**
   * `OPEN`, `MERGED`, or `CLOSED`: GitHub's uppercase state, which the other
   * providers' arms map onto so the UI reads one vocabulary. A GitLab merge
   * request GitLab is merging right now (`locked`) reports `OPEN`.
   */
  state: string;
  title: string;
  url: string;
}

/** Converts `PrSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const PrSummarySerializer = {
  parse(json: any, path = "$"): PrSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "checks",
        "from_workstation",
        "head_ref",
        "number",
        "state",
        "title",
        "url",
      ]),
      checks: PrChecksSerializer.parse(json["checks"], decodePath(path, "checks")),
      fromWorkstation: decodeBoolean(json["from_workstation"], path, "from_workstation"),
      headRef: decodeString(json["head_ref"], path, "head_ref"),
      number: decodeInteger(json["number"], path, "number"),
      state: decodeString(json["state"], path, "state"),
      title: decodeString(json["title"], path, "title"),
      url: decodeString(json["url"], path, "url"),
    };
  },

  serialize(value: PrSummary): any {
    return {
      ...extraProperties(value, [
        "checks",
        "fromWorkstation",
        "headRef",
        "number",
        "state",
        "title",
        "url",
      ]),
      checks: PrChecksSerializer.serialize(value.checks),
      from_workstation: value.fromWorkstation,
      head_ref: value.headRef,
      number: value.number,
      state: value.state,
      title: value.title,
      url: value.url,
    };
  },
};
