// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Who converts (plan README, V6). `claudeCode` is the Claude Code CLI behind
 * the key proxy, `openCode` the opencode runner with an OpenRouter key.
 * `local` is reserved: the console and the operator both refuse it in v1
 * (`engine_not_available`).
 */
export const HelmConversionEngine = {
  ClaudeCode: "claudeCode",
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
