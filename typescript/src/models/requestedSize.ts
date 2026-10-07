// this file is @generated
/**
 * The trial tier requested on the public form; maps to the `trial-s` /
 * `trial-m` quota profiles (`quota_profile_slug`), prefilled as the default
 * in the admin approve dialog.
 */
export const RequestedSize = {
  S: "s",
  M: "m",
} as const;
export type RequestedSize =
  | (typeof RequestedSize)[keyof typeof RequestedSize]
  | (string & {});

/** Converts `RequestedSize` values from (`parse`) and to (`serialize`) their JSON form. */
export const RequestedSizeSerializer = {
  parse(json: any): RequestedSize {
    return json;
  },

  serialize(value: RequestedSize): any {
    return value;
  },
};
