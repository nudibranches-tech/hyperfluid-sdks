// this file is @generated
import { extraProperties } from "../json.js";
import { type PolicyPreset, PolicyPresetSerializer } from "./policyPreset.js";
import { type ToolPermission, ToolPermissionSerializer } from "./toolPermission.js";
/**
 * The current standing permission policy of a workstation's opencode agent,
 * read from `~/.config/opencode/opencode.json` via opencode's own config API.
 */
export interface PermissionPolicyView {
  /**
   * True when the global policy is the bare string `"allow"` — every tool
   * runs without a prompt. When true, `tools` is empty.
   */
  allowAll: boolean;
  preset: PolicyPreset;
  /**
   * Per-tool actions for the known tool set, sorted by tool name. Empty when
   * `allow_all` is true.
   */
  tools: ToolPermission[];
}

/** Converts `PermissionPolicyView` values from (`parse`) and to (`serialize`) their JSON form. */
export const PermissionPolicyViewSerializer = {
  parse(json: any): PermissionPolicyView {
    return {
      ...extraProperties(json, ["allow_all", "preset", "tools"]),
      allowAll: json["allow_all"],
      preset: PolicyPresetSerializer.parse(json["preset"]),
      tools: json["tools"].map((item: any) => ToolPermissionSerializer.parse(item)),
    };
  },

  serialize(value: PermissionPolicyView): any {
    return {
      ...extraProperties(value, ["allowAll", "preset", "tools"]),
      allow_all: value.allowAll,
      preset: PolicyPresetSerializer.serialize(value.preset),
      tools: value.tools.map((item: any) => ToolPermissionSerializer.serialize(item)),
    };
  },
};
