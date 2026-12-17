// this file is @generated
import { decodeString } from "../decode.js";
/** What an edit can change on a pipeline. */
export const PipelineEditScope = {
  Full: "full",
  ScheduleOnly: "schedule_only",
} as const;
export type PipelineEditScope =
  (typeof PipelineEditScope)[keyof typeof PipelineEditScope];

/** Converts `PipelineEditScope` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineEditScopeSerializer = {
  parse(json: any, path = "$"): PipelineEditScope {
    return decodeString(json, path) as PipelineEditScope;
  },

  serialize(value: PipelineEditScope | (string & {})): any {
    return value;
  },
};
