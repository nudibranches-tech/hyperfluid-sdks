// this file is @generated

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
  parse(json: any): AtlasAssistantStatus {
    return json;
  },

  serialize(value: AtlasAssistantStatus): any {
    return value;
  },
};
