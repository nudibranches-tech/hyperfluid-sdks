// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type SftpExposure, SftpExposureSerializer } from "./sftpExposure.js";
/**
 * The organization admin's SFTP choice. The exposure is required: the
 * console never picks one on the caller's behalf.
 */
export interface PatchSftpSettingsRequest {
  exposure: SftpExposure;
}

/** Converts `PatchSftpSettingsRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchSftpSettingsRequestSerializer = {
  parse(json: any, path = "$"): PatchSftpSettingsRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["exposure"]),
      exposure: SftpExposureSerializer.parse(
        json["exposure"],
        decodePath(path, "exposure")
      ),
    };
  },

  serialize(value: PatchSftpSettingsRequest): any {
    return {
      ...extraProperties(value, ["exposure"]),
      exposure: SftpExposureSerializer.serialize(value.exposure),
    };
  },
};
