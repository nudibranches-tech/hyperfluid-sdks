// this file is @generated
import { decodeString } from "../decode.js";
/**
 * How a Trino catalog is surfaced through Bifrost and the unified catalog.
 *
 * No `catalog_exposures` row for a catalog is equivalent to [`ExposureMode::All`]
 * — the historical "everything is visible" behavior — so only catalogs that
 * opt into curation pay the lookup.
 */
export const ExposureMode = {
  All: "all",
  Selected: "selected",
} as const;
export type ExposureMode = (typeof ExposureMode)[keyof typeof ExposureMode];

/** Converts `ExposureMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExposureModeSerializer = {
  parse(json: any, path = "$"): ExposureMode {
    return decodeString(json, path) as ExposureMode;
  },

  serialize(value: ExposureMode | (string & {})): any {
    return value;
  },
};
