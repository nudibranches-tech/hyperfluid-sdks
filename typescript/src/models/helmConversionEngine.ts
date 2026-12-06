// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Who converts (plan README, V6). `openCode` is the opencode v2 runner with
 * an OpenRouter key behind the key proxy. `local` is reserved: the console
 * and the operator both refuse it (`engine_not_available`).
 *
 * `claudeCode` (the Claude Code CLI) is retired with the `ws-base/default`
 * image (ADR-0074, #6032). It is read and never written: a request naming it
 * is refused, and a CR an earlier release created still parses, so the
 * controller keeps watching it and fails it at its next reconcile. It is in
 * no schema, the CRD's and the API's alike.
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
