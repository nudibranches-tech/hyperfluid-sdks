// this file is @generated

export const AtlasVisibility = {
  Private: "private",
  Organization: "organization",
} as const;
export type AtlasVisibility =
  | (typeof AtlasVisibility)[keyof typeof AtlasVisibility]
  | (string & {});

/** Converts `AtlasVisibility` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasVisibilitySerializer = {
  parse(json: any): AtlasVisibility {
    return json;
  },

  serialize(value: AtlasVisibility): any {
    return value;
  },
};
