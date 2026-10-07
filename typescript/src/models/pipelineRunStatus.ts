// this file is @generated

export const PipelineRunStatus = {
  Pending: "pending",
  Running: "running",
  Completed: "completed",
  Failed: "failed",
} as const;
export type PipelineRunStatus =
  | (typeof PipelineRunStatus)[keyof typeof PipelineRunStatus]
  | (string & {});

/** Converts `PipelineRunStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineRunStatusSerializer = {
  parse(json: any): PipelineRunStatus {
    return json;
  },

  serialize(value: PipelineRunStatus): any {
    return value;
  },
};
