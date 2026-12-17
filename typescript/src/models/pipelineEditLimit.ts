// this file is @generated
import { decodeString } from "../decode.js";
/** Why a pipeline can only be rescheduled. */
export const PipelineEditLimit = {
  FileRouter: "file_router",
  ImportApiCopy: "import_api_copy",
  UnrecognizedDefinition: "unrecognized_definition",
} as const;
export type PipelineEditLimit =
  (typeof PipelineEditLimit)[keyof typeof PipelineEditLimit];

/** Converts `PipelineEditLimit` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineEditLimitSerializer = {
  parse(json: any, path = "$"): PipelineEditLimit {
    return decodeString(json, path) as PipelineEditLimit;
  },

  serialize(value: PipelineEditLimit | (string & {})): any {
    return value;
  },
};
