// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type CvePolicyPreset, CvePolicyPresetSerializer } from "./cvePolicyPreset.js";
/** Platform-wide switches (cockpit). */
export interface CvePlatformPolicy {
  /** Off: every rule acts at most as `warn` (global dry run). */
  enforcementEnabled: boolean;
  /** "No run without scan" for images of a Hyperfluid registry. */
  internalRegistryRequiresScan: boolean;
  /**
   * Circuit breaker: quarantines applied in the last hour beyond this are
   * suppressed and the platform is alerted.
   */
  maxEnforcementsPerHour: number;
  preset: CvePolicyPreset | (string & {});
  updatedAt?: Date | null | undefined;
  updatedBy?: string | null | undefined;
}

/** Converts `CvePlatformPolicy` values from (`parse`) and to (`serialize`) their JSON form. */
export const CvePlatformPolicySerializer = {
  parse(json: any, path = "$"): CvePlatformPolicy {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "enforcement_enabled",
        "internal_registry_requires_scan",
        "max_enforcements_per_hour",
        "preset",
        "updated_at",
        "updated_by",
      ]),
      enforcementEnabled: decodeBoolean(
        json["enforcement_enabled"],
        path,
        "enforcement_enabled"
      ),
      internalRegistryRequiresScan: decodeBoolean(
        json["internal_registry_requires_scan"],
        path,
        "internal_registry_requires_scan"
      ),
      maxEnforcementsPerHour: decodeInteger(
        json["max_enforcements_per_hour"],
        path,
        "max_enforcements_per_hour"
      ),
      preset: CvePolicyPresetSerializer.parse(json["preset"], decodePath(path, "preset")),
      updatedAt:
        json["updated_at"] != null
          ? decodeDateTime(json["updated_at"], path, "updated_at")
          : json["updated_at"],
      updatedBy:
        json["updated_by"] != null
          ? decodeString(json["updated_by"], path, "updated_by")
          : json["updated_by"],
    };
  },

  serialize(value: CvePlatformPolicy): any {
    return {
      ...extraProperties(value, [
        "enforcementEnabled",
        "internalRegistryRequiresScan",
        "maxEnforcementsPerHour",
        "preset",
        "updatedAt",
        "updatedBy",
      ]),
      enforcement_enabled: value.enforcementEnabled,
      internal_registry_requires_scan: value.internalRegistryRequiresScan,
      max_enforcements_per_hour: value.maxEnforcementsPerHour,
      preset: CvePolicyPresetSerializer.serialize(value.preset),
      updated_at: value.updatedAt,
      updated_by: value.updatedBy,
    };
  },
};
