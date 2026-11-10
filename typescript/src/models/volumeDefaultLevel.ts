// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The catalogue level a default comes from (ADR-0056 D5 levels 2-4). Levels
 * 5-6 (Helm fallback, cluster default) are reported as no default: the
 * platform chooses.
 */
export const VolumeDefaultLevel = {
  Harbor: "Harbor",
  Organization: "Organization",
  Platform: "Platform",
} as const;
export type VolumeDefaultLevel =
  (typeof VolumeDefaultLevel)[keyof typeof VolumeDefaultLevel];

/** Converts `VolumeDefaultLevel` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeDefaultLevelSerializer = {
  parse(json: any, path = "$"): VolumeDefaultLevel {
    return decodeString(json, path) as VolumeDefaultLevel;
  },

  serialize(value: VolumeDefaultLevel | (string & {})): any {
    return value;
  },
};
