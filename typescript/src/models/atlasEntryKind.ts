// this file is @generated

export const AtlasEntryKind = {
  Bookmark: "bookmark",
  Note: "note",
  Progress: "progress",
  Collection: "collection",
  Procedure: "procedure",
} as const;
export type AtlasEntryKind =
  | (typeof AtlasEntryKind)[keyof typeof AtlasEntryKind]
  | (string & {});

/** Converts `AtlasEntryKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasEntryKindSerializer = {
  parse(json: any): AtlasEntryKind {
    return json;
  },

  serialize(value: AtlasEntryKind): any {
    return value;
  },
};
