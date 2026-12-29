// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** An Iceberg catalog of a data dock of the same harbor. */
export interface FlinkIcebergCatalogDto {
  catalogName: string;
  dataDockId: string;
}

/** Converts `FlinkIcebergCatalogDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkIcebergCatalogDtoSerializer = {
  parse(json: any, path = "$"): FlinkIcebergCatalogDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["catalog_name", "data_dock_id"]),
      catalogName: decodeString(json["catalog_name"], path, "catalog_name"),
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
    };
  },

  serialize(value: FlinkIcebergCatalogDto): any {
    return {
      ...extraProperties(value, ["catalogName", "dataDockId"]),
      catalog_name: value.catalogName,
      data_dock_id: value.dataDockId,
    };
  },
};
