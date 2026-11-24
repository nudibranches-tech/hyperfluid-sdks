// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** `POST /volume-backups`. */
export interface CreateVolumeBackupRequest {
  /** The volume to back up now. */
  claimName: string;
}

/** Converts `CreateVolumeBackupRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateVolumeBackupRequestSerializer = {
  parse(json: any, path = "$"): CreateVolumeBackupRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["claim_name"]),
      claimName: decodeString(json["claim_name"], path, "claim_name"),
    };
  },

  serialize(value: CreateVolumeBackupRequest): any {
    return {
      ...extraProperties(value, ["claimName"]),
      claim_name: value.claimName,
    };
  },
};
