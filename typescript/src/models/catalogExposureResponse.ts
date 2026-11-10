// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type CatalogExposureTableEntry,
  CatalogExposureTableEntrySerializer,
} from "./catalogExposureTableEntry.js";
import { type ExposureMode, ExposureModeSerializer } from "./exposureMode.js";

export interface CatalogExposureResponse {
  exposedTables: number;
  exposureMode: ExposureMode | (string & {});
  /** Tables known from the last Trino introspection (unfiltered). */
  tables: CatalogExposureTableEntry[];
  totalTables: number;
}

/** Converts `CatalogExposureResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CatalogExposureResponseSerializer = {
  parse(json: any, path = "$"): CatalogExposureResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "exposed_tables",
        "exposure_mode",
        "tables",
        "total_tables",
      ]),
      exposedTables: decodeInteger(json["exposed_tables"], path, "exposed_tables"),
      exposureMode: ExposureModeSerializer.parse(
        json["exposure_mode"],
        decodePath(path, "exposure_mode")
      ),
      tables: decodeList(
        json["tables"],
        path,
        "tables",
        (item: any, p: string, i: number) =>
          CatalogExposureTableEntrySerializer.parse(item, decodePath(p, i))
      ),
      totalTables: decodeInteger(json["total_tables"], path, "total_tables"),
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
