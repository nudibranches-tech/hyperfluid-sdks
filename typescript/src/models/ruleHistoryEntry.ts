// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type RuleAction, RuleActionSerializer } from "./ruleAction.js";
import { type RuleSnapshot, RuleSnapshotSerializer } from "./ruleSnapshot.js";
/** One change of one rule: who, when, from what to what. */
export interface RuleHistoryEntry {
  action: RuleAction | (string & {});
  after?: RuleSnapshot | null | undefined;
  at: Date;
  before?: RuleSnapshot | null | undefined;
  /** Absent on a seeded rule. */
  by?: string | null | undefined;
  id: string;
  ruleId: string;
  /** The rule's version after the change; its last version on a delete. */
  version: number;
}

/** Converts `RuleHistoryEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const RuleHistoryEntrySerializer = {
  parse(json: any, path = "$"): RuleHistoryEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "action",
        "after",
        "at",
        "before",
        "by",
        "id",
        "rule_id",
        "version",
      ]),
      action: RuleActionSerializer.parse(json["action"], decodePath(path, "action")),
      after:
        json["after"] != null
          ? RuleSnapshotSerializer.parse(json["after"], decodePath(path, "after"))
          : json["after"],
      at: decodeDateTime(json["at"], path, "at"),
      before:
        json["before"] != null
          ? RuleSnapshotSerializer.parse(json["before"], decodePath(path, "before"))
          : json["before"],
      by: json["by"] != null ? decodeString(json["by"], path, "by") : json["by"],
      id: decodeString(json["id"], path, "id"),
      ruleId: decodeString(json["rule_id"], path, "rule_id"),
      version: decodeInteger(json["version"], path, "version"),
    };
  },

  serialize(value: RuleHistoryEntry): any {
    return {
      ...extraProperties(value, [
        "action",
        "after",
        "at",
        "before",
        "by",
        "id",
        "ruleId",
        "version",
      ]),
      action: RuleActionSerializer.serialize(value.action),
      after:
        value.after != null ? RuleSnapshotSerializer.serialize(value.after) : value.after,
      at: value.at,
      before:
        value.before != null
          ? RuleSnapshotSerializer.serialize(value.before)
          : value.before,
      by: value.by,
      id: value.id,
      rule_id: value.ruleId,
      version: value.version,
    };
  },
};
