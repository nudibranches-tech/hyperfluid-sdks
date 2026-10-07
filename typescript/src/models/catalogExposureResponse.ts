// this file is @generated
import { extraProperties } from "../json.js";
import {
  type CatalogExposureTableEntry,
  CatalogExposureTableEntrySerializer,
} from "./catalogExposureTableEntry.js";
import { type ExposureMode, ExposureModeSerializer } from "./exposureMode.js";

export interface CatalogExposureResponse {
  exposedTables: number;
  exposureMode: ExposureMode;
  /** Tables known from the last Trino introspection (unfiltered). */
  tables: CatalogExposureTableEntry[];
  totalTables: number;
}

/** Converts `CatalogExposureResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CatalogExposureResponseSerializer = {
  parse(json: any): CatalogExposureResponse {
    return {
      ...extraProperties(json, [
        "exposed_tables",
        "exposure_mode",
        "tables",
        "total_tables",
      ]),
      exposedTables: json["exposed_tables"],
      exposureMode: ExposureModeSerializer.parse(json["exposure_mode"]),
      tables: json["tables"].map((item: any) =>
        CatalogExposureTableEntrySerializer.parse(item)
      ),
      totalTables: json["total_tables"],
    };
  },

  serialize(value: CatalogExposureResponse): any {
    return {
      ...extraProperties(value, [
        "exposedTables",
        "exposureMode",
        "tables",
        "totalTables",
      ]),
      exposed_tables: value.exposedTables,
      exposure_mode: ExposureModeSerializer.serialize(value.exposureMode),
      tables: value.tables.map((item: any) =>
        CatalogExposureTableEntrySerializer.serialize(item)
      ),
      total_tables: value.totalTables,
    };
  },
};
