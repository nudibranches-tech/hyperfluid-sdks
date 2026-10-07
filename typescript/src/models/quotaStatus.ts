// this file is @generated

export const QuotaStatus = {
  Ok: "ok",
  Warning: "warning",
  Exceeded: "exceeded",
} as const;
export type QuotaStatus = (typeof QuotaStatus)[keyof typeof QuotaStatus] | (string & {});

/** Converts `QuotaStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const QuotaStatusSerializer = {
  parse(json: any): QuotaStatus {
    return json;
  },

  serialize(value: QuotaStatus): any {
    return value;
  },
};
