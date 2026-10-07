// this file is @generated
/**
 * Server-side status filter for `GET .../pipelines`, over the `suspended`
 * column (persisted from the CRD — see the `pipelines.suspended` migration).
 */
export const PipelineStatusFilter = {
  Active: "active",
  Suspended: "suspended",
  All: "all",
} as const;
export type PipelineStatusFilter =
  | (typeof PipelineStatusFilter)[keyof typeof PipelineStatusFilter]
  | (string & {});

/** Converts `PipelineStatusFilter` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineStatusFilterSerializer = {
  parse(json: any): PipelineStatusFilter {
    return json;
  },

  serialize(value: PipelineStatusFilter): any {
    return value;
  },
};
