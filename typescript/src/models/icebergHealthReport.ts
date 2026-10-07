// this file is @generated
import { extraProperties } from "../json.js";
import { type HealthThresholds, HealthThresholdsSerializer } from "./healthThresholds.js";
import {
  type IcebergHealthSummary,
  IcebergHealthSummarySerializer,
} from "./icebergHealthSummary.js";
import {
  type IcebergTableHealth,
  IcebergTableHealthSerializer,
} from "./icebergTableHealth.js";
/** The health list, plus the verdict of the catalog as a whole. */
export interface IcebergHealthReport {
  summary: IcebergHealthSummary;
  /** Worst first, then stalest — the order someone reading top-down wants. */
  tables: IcebergTableHealth[];
  thresholds: HealthThresholds;
}

/** Converts `IcebergHealthReport` values from (`parse`) and to (`serialize`) their JSON form. */
export const IcebergHealthReportSerializer = {
  parse(json: any): IcebergHealthReport {
    return {
      ...extraProperties(json, ["summary", "tables", "thresholds"]),
      summary: IcebergHealthSummarySerializer.parse(json["summary"]),
      tables: json["tables"].map((item: any) => IcebergTableHealthSerializer.parse(item)),
      thresholds: HealthThresholdsSerializer.parse(json["thresholds"]),
    };
  },

  serialize(value: IcebergHealthReport): any {
    return {
      ...extraProperties(value, ["summary", "tables", "thresholds"]),
      summary: IcebergHealthSummarySerializer.serialize(value.summary),
      tables: value.tables.map((item: any) =>
        IcebergTableHealthSerializer.serialize(item)
      ),
      thresholds: HealthThresholdsSerializer.serialize(value.thresholds),
    };
  },
};
