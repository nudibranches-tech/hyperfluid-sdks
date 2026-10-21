// this file is @generated
import { decodeString } from "../decode.js";

export const AtlasAssistantStatus = {
  Answered: "answered",
  NoSources: "no_sources",
  Unavailable: "unavailable",
} as const;
export type AtlasAssistantStatus =
  | (typeof AtlasAssistantStatus)[keyof typeof AtlasAssistantStatus]
  | (string & {});

/** Converts `AtlasAssistantStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasAssistantStatusSerializer = {
  parse(json: any, path = "$"): AtlasAssistantStatus {
    return decodeString(json, path);
  },

  serialize(value: AtlasAssistantStatus): any {
    return value;
  },
};
