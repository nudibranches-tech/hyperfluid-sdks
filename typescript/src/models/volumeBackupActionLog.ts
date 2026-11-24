// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for a volume backup action that gives up data: a restore's hold released, or an
 * app or workstation deleted without its final point. The actor is the enclosing request's
 * `oauth_id`.
 */
export interface VolumeBackupActionLog {
  /** `release_restore_hold` or `skip_final_backup`. */
  action: string;
  harborId: string;
  /** `VolumeRestore`, `ContainerApp` or `DevWorkstation`. */
  resourceKind: string;
  resourceName: string;
}

/** Converts `VolumeBackupActionLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeBackupActionLogSerializer = {
  parse(json: any, path = "$"): VolumeBackupActionLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["action", "harbor_id", "resource_kind", "resource_name"]),
      action: decodeString(json["action"], path, "action"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      resourceKind: decodeString(json["resource_kind"], path, "resource_kind"),
      resourceName: decodeString(json["resource_name"], path, "resource_name"),
    };
  },

  serialize(value: VolumeBackupActionLog): any {
    return {
      ...extraProperties(value, ["action", "harborId", "resourceKind", "resourceName"]),
      action: value.action,
      harbor_id: value.harborId,
      resource_kind: value.resourceKind,
      resource_name: value.resourceName,
    };
  },
};
