// this file is @generated

export const AtlasStatus = {
  Draft: "draft",
  Published: "published",
  InProgress: "in_progress",
  Completed: "completed",
} as const;
export type AtlasStatus = (typeof AtlasStatus)[keyof typeof AtlasStatus] | (string & {});

/** Converts `AtlasStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasStatusSerializer = {
  parse(json: any): AtlasStatus {
    return json;
  },

  serialize(value: AtlasStatus): any {
    return value;
  },
};
