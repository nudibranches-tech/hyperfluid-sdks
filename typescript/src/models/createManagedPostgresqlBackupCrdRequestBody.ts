// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type BackupTargetInstance,
  BackupTargetInstanceSerializer,
} from "./backupTargetInstance.js";

export interface CreateManagedPostgresqlBackupCrdRequestBody {
  target?: BackupTargetInstance | undefined;
}

/** Converts `CreateManagedPostgresqlBackupCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateManagedPostgresqlBackupCrdRequestBodySerializer = {
  parse(json: any, path = "$"): CreateManagedPostgresqlBackupCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["target"]),
      target:
        json["target"] != null
          ? BackupTargetInstanceSerializer.parse(
              json["target"],
              decodePath(path, "target")
            )
          : undefined,
    };
  },

  serialize(value: CreateManagedPostgresqlBackupCrdRequestBody): any {
    return {
      ...extraProperties(value, ["target"]),
      target:
        value.target != null
          ? BackupTargetInstanceSerializer.serialize(value.target)
          : undefined,
    };
  },
};
