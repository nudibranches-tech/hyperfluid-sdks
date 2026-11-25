// this file is @generated
import { decodeString } from "../decode.js";
/** The Matrix account kind: which homeserver rules apply to the bot. */
export const MatrixBotPreset = {
  Tchap: "tchap",
  Generic: "generic",
} as const;
export type MatrixBotPreset = (typeof MatrixBotPreset)[keyof typeof MatrixBotPreset];

/** Converts `MatrixBotPreset` values from (`parse`) and to (`serialize`) their JSON form. */
export const MatrixBotPresetSerializer = {
  parse(json: any, path = "$"): MatrixBotPreset {
    return decodeString(json, path) as MatrixBotPreset;
  },

  serialize(value: MatrixBotPreset | (string & {})): any {
    return value;
  },
};
