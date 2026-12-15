// this file is @generated
import { decodeString } from "../decode.js";
/** The two presets of a catalog: they choose its default approval rules and release mode. */
export const Preset = {
  Organisation: "organisation",
  Solo: "solo",
} as const;
export type Preset = (typeof Preset)[keyof typeof Preset];

/** Converts `Preset` values from (`parse`) and to (`serialize`) their JSON form. */
export const PresetSerializer = {
  parse(json: any, path = "$"): Preset {
    return decodeString(json, path) as Preset;
  },

  serialize(value: Preset | (string & {})): any {
    return value;
  },
};
