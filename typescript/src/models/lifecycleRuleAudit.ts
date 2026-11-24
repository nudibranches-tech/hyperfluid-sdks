// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodeString } from "../decode.js";
/** One lifecycle rule as the audit records it: its id and what it does. */
export interface LifecycleRuleAudit {
  /**
   * `expiration`, `expired_object_delete_marker`, `transition`,
   * `noncurrent_version_expiration`, `noncurrent_version_transition`,
   * `abort_incomplete_multipart_upload`.
   */
  actions: string[];
  enabled: boolean;
  id: string;
}

/** Converts `LifecycleRuleAudit` values from (`parse`) and to (`serialize`) their JSON form. */
export const LifecycleRuleAuditSerializer = {
  parse(json: any, path = "$"): LifecycleRuleAudit {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["actions", "enabled", "id"]),
      actions: decodeList(
        json["actions"],
        path,
        "actions",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      id: decodeString(json["id"], path, "id"),
    };
  },

  serialize(value: LifecycleRuleAudit): any {
    return {
      ...extraProperties(value, ["actions", "enabled", "id"]),
      actions: value.actions,
      enabled: value.enabled,
      id: value.id,
    };
  },
};
