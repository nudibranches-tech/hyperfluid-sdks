// this file is @generated
import { extraProperties } from "../json.js";
/** Open Data connector source configuration */
export interface OpenDataSourceConfig {
  /** Dataset identifier from the open data catalog (e.g., "rnic") */
  datasetId: string;
}

/** Converts `OpenDataSourceConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const OpenDataSourceConfigSerializer = {
  parse(json: any): OpenDataSourceConfig {
    return {
      ...extraProperties(json, ["dataset_id"]),
      datasetId: json["dataset_id"],
    };
  },

  serialize(value: OpenDataSourceConfig): any {
    return {
      ...extraProperties(value, ["datasetId"]),
      dataset_id: value.datasetId,
    };
  },
};
