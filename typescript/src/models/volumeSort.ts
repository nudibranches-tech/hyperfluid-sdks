// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Sortable columns of an environment's volume list. A closed vocabulary: the
 * repository maps each variant to a fixed `ORDER BY` fragment, so caller
 * input never reaches the SQL.
 */
export const VolumeSort = {
  Name: "name",
  SizeGib: "size_gib",
  Phase: "phase",
  CreatedAt: "created_at",
} as const;
export type VolumeSort = (typeof VolumeSort)[keyof typeof VolumeSort];

/** Converts `VolumeSort` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeSortSerializer = {
  parse(json: any, path = "$"): VolumeSort {
    return decodeString(json, path) as VolumeSort;
  },

  serialize(value: VolumeSort | (string & {})): any {
    return value;
  },
};
