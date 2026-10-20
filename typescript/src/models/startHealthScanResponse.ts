// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type IcebergHealthScan,
  IcebergHealthScanSerializer,
} from "./icebergHealthScan.js";
/** Result of asking for a sweep. */
export interface StartHealthScanResponse {
  scan: IcebergHealthScan;
}

/** Converts `StartHealthScanResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const StartHealthScanResponseSerializer = {
  parse(json: any, path = "$"): StartHealthScanResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["scan"]),
      scan: IcebergHealthScanSerializer.parse(json["scan"], decodePath(path, "scan")),
    };
  },

  serialize(value: StartHealthScanResponse): any {
    return {
      ...extraProperties(value, ["scan"]),
      scan: IcebergHealthScanSerializer.serialize(value.scan),
    };
  },
};
