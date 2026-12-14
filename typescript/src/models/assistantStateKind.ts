// this file is @generated
import { decodeString } from "../decode.js";

export const AssistantStateKind = {
  NotAsked: "not_asked",
  WaitingCrawl: "waiting_crawl",
  Reading: "reading",
  Done: "done",
  Failed: "failed",
  Stopped: "stopped",
} as const;
export type AssistantStateKind =
  (typeof AssistantStateKind)[keyof typeof AssistantStateKind];

/** Converts `AssistantStateKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const AssistantStateKindSerializer = {
  parse(json: any, path = "$"): AssistantStateKind {
    return decodeString(json, path) as AssistantStateKind;
  },

  serialize(value: AssistantStateKind | (string & {})): any {
    return value;
  },
};
