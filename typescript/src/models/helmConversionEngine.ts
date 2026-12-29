// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Who converts. `openCode` is the opencode v2 runner with an OpenRouter key behind the key proxy.
 * `local` is reserved: the console and the platform both refuse it (`engine_not_available`).
 */
export const HelmConversionEngine = {
  OpenCode: "openCode",
  Local: "local",
} as const;
export type HelmConversionEngine =
  (typeof HelmConversionEngine)[keyof typeof HelmConversionEngine];

/** Converts `HelmConversionEngine` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionEngineSerializer = {
  parse(json: any, path = "$"): HelmConversionEngine {
    return decodeString(json, path) as HelmConversionEngine;
  },

  serialize(value: HelmConversionEngine | (string & {})): any {
    return value;
  },
};
