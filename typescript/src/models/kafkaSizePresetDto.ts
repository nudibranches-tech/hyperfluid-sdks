// this file is @generated
import { decodeString } from "../decode.js";
/** A sizing preset: brokers, replication, storage and resources chosen together. */
export const KafkaSizePresetDto = {
  Dev: "dev",
  Standard: "standard",
  Ha: "ha",
} as const;
export type KafkaSizePresetDto =
  (typeof KafkaSizePresetDto)[keyof typeof KafkaSizePresetDto];

/** Converts `KafkaSizePresetDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaSizePresetDtoSerializer = {
  parse(json: any, path = "$"): KafkaSizePresetDto {
    return decodeString(json, path) as KafkaSizePresetDto;
  },

  serialize(value: KafkaSizePresetDto | (string & {})): any {
    return value;
  },
};
