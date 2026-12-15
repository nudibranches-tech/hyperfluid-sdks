// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Sortable columns of the pipeline list (`sort` on `GET .../pipelines`). A
 * closed vocabulary: the repository maps each variant to a fixed `ORDER BY`
 * fragment, so caller input never reaches the SQL.
 */
export const PipelineSort = {
  Name: "name",
  Suspended: "suspended",
  CreatedAt: "created_at",
} as const;
export type PipelineSort = (typeof PipelineSort)[keyof typeof PipelineSort];

/** Converts `PipelineSort` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineSortSerializer = {
  parse(json: any, path = "$"): PipelineSort {
    return decodeString(json, path) as PipelineSort;
  },

  serialize(value: PipelineSort | (string & {})): any {
    return value;
  },
};
