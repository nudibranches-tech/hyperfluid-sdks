// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface HelmConversionDeliveryFailedLog {
  /** The closed delivery error code. */
  code: string;
  harborId: string;
  runId: string;
}

/** Converts `HelmConversionDeliveryFailedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionDeliveryFailedLogSerializer = {
  parse(json: any, path = "$"): HelmConversionDeliveryFailedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["code", "harbor_id", "run_id"]),
      code: decodeString(json["code"], path, "code"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      runId: decodeString(json["run_id"], path, "run_id"),
    };
  },

  serialize(value: HelmConversionDeliveryFailedLog): any {
    return {
      ...extraProperties(value, ["code", "harborId", "runId"]),
      code: value.code,
      harbor_id: value.harborId,
      run_id: value.runId,
    };
  },
};
