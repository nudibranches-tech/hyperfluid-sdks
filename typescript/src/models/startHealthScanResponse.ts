// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): StartHealthScanResponse {
    return {
      ...extraProperties(json, ["scan"]),
      scan: IcebergHealthScanSerializer.parse(json["scan"]),
    };
  },

  serialize(value: StartHealthScanResponse): any {
    return {
      ...extraProperties(value, ["scan"]),
      scan: IcebergHealthScanSerializer.serialize(value.scan),
    };
  },
};
