// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type PolicyPreset, PolicyPresetSerializer } from "./policyPreset.js";
import { type ToolPermission, ToolPermissionSerializer } from "./toolPermission.js";
/**
 * Update the standing permission policy. Either pass a `preset` (applied as a
 * whole, `tools` ignored) or an explicit per-tool `tools` list. `Custom` is not
 * a valid input preset — send `tools` instead.
 */
export interface UpdatePermissionPolicyRequest {
  preset?: PolicyPreset | null | undefined;
  /** Explicit per-tool policy. Used when `preset` is absent. */
  tools?: ToolPermission[] | null | undefined;
}

/** Converts `UpdatePermissionPolicyRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdatePermissionPolicyRequestSerializer = {
  parse(json: any, path = "$"): UpdatePermissionPolicyRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["preset", "tools"]),
      preset:
        json["preset"] != null
          ? PolicyPresetSerializer.parse(json["preset"], decodePath(path, "preset"))
          : json["preset"],
      tools:
        json["tools"] != null
          ? decodeList(json["tools"], path, "tools", (item: any, p: string, i: number) =>
              ToolPermissionSerializer.parse(item, decodePath(p, i))
            )
          : json["tools"],
    };
  },

  serialize(value: UpdatePermissionPolicyRequest): any {
    return {
      ...extraProperties(value, ["preset", "tools"]),
      preset:
        value.preset != null
          ? PolicyPresetSerializer.serialize(value.preset)
          : value.preset,
      tools:
        value.tools != null
          ? value.tools.map((item: any) => ToolPermissionSerializer.serialize(item))
          : value.tools,
    };
  },
};
