// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type ExposedTableRef, ExposedTableRefSerializer } from "./exposedTableRef.js";
import { type ExposureMode, ExposureModeSerializer } from "./exposureMode.js";

export interface UpdateCatalogExposureRequestBody {
  exposureMode: ExposureMode;
  /**
   * Allowlist applied when `exposure_mode` is `selected`; ignored (and
   * cleared) when `all`.
   */
  tables?: ExposedTableRef[] | undefined;
}

/** Converts `UpdateCatalogExposureRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateCatalogExposureRequestBodySerializer = {
  parse(json: any, path = "$"): UpdateCatalogExposureRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["exposure_mode", "tables"]),
      exposureMode: ExposureModeSerializer.parse(
        json["exposure_mode"],
        decodePath(path, "exposure_mode")
      ),
      tables:
        json["tables"] != null
          ? decodeList(
              json["tables"],
              path,
              "tables",
              (item: any, p: string, i: number) =>
                ExposedTableRefSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
    };
  },

  serialize(value: UpdateCatalogExposureRequestBody): any {
    return {
      ...extraProperties(value, ["exposureMode", "tables"]),
      exposure_mode: ExposureModeSerializer.serialize(value.exposureMode),
      tables:
        value.tables != null
          ? value.tables.map((item: any) => ExposedTableRefSerializer.serialize(item))
          : undefined,
    };
  },
};
