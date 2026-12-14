// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
import { type RuleDraft, RuleDraftSerializer } from "./ruleDraft.js";
/** A rule's new content, with the version the editor saw: a rule saved since is a conflict. */
export interface UpdateRuleRequest extends RuleDraft {
  version: number;
}

/** Converts `UpdateRuleRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateRuleRequestSerializer = {
  parse(json: any, path = "$"): UpdateRuleRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["version", "approver", "enabled", "reason", "when"]),
      ...pickProperties(RuleDraftSerializer.parse(json, path), [
        "approver",
        "enabled",
        "reason",
        "when",
      ]),
      version: decodeInteger(json["version"], path, "version"),
    };
  },

  serialize(value: UpdateRuleRequest): any {
    return {
      ...extraProperties(value, ["version", "approver", "enabled", "reason", "when"]),
      ...pickProperties(RuleDraftSerializer.serialize(value), [
        "approver",
        "enabled",
        "reason",
        "when",
      ]),
      version: value.version,
    };
  },
};
