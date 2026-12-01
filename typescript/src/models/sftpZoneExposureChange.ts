// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type SftpExposureSetting,
  SftpExposureSettingSerializer,
} from "./sftpExposureSetting.js";
/** One storage zone whose exposure the change moves. */
export interface SftpZoneExposureChange {
  previousExposure?: (SftpExposureSetting | (string & {})) | null | undefined;
  /** Catalog id of the storage zone (`default` for the primary). */
  zoneId: string;
}

/** Converts `SftpZoneExposureChange` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpZoneExposureChangeSerializer = {
  parse(json: any, path = "$"): SftpZoneExposureChange {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["previous_exposure", "zone_id"]),
      previousExposure:
        json["previous_exposure"] != null
          ? SftpExposureSettingSerializer.parse(
              json["previous_exposure"],
              decodePath(path, "previous_exposure")
            )
          : json["previous_exposure"],
      zoneId: decodeString(json["zone_id"], path, "zone_id"),
    };
  },

  serialize(value: SftpZoneExposureChange): any {
    return {
      ...extraProperties(value, ["previousExposure", "zoneId"]),
      previous_exposure:
        value.previousExposure != null
          ? SftpExposureSettingSerializer.serialize(value.previousExposure)
          : value.previousExposure,
      zone_id: value.zoneId,
    };
  },
};
