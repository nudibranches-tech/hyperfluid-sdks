// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The Yggdrasil UI design tokens a catalog Style may set. Declaration order is the order of
 * `tokens.css`. `--ygg-focus` and `--ygg-shadow` are not editable in S1.
 */
export const StyleToken = {
  Surface: "surface",
  SurfaceMuted: "surface-muted",
  Border: "border",
  Text: "text",
  TextMuted: "text-muted",
  Accent: "accent",
  AccentStrong: "accent-strong",
  OnAccent: "on-accent",
  Success: "success",
  SuccessSurface: "success-surface",
  Warning: "warning",
  WarningSurface: "warning-surface",
  Danger: "danger",
  DangerSurface: "danger-surface",
  Info: "info",
  InfoSurface: "info-surface",
} as const;
export type StyleToken = (typeof StyleToken)[keyof typeof StyleToken];

/** Converts `StyleToken` values from (`parse`) and to (`serialize`) their JSON form. */
export const StyleTokenSerializer = {
  parse(json: any, path = "$"): StyleToken {
    return decodeString(json, path) as StyleToken;
  },

  serialize(value: StyleToken | (string & {})): any {
    return value;
  },
};
