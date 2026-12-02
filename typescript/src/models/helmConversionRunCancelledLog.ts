// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface HelmConversionRunCancelledLog {
  harborId: string;
  runId: string;
}

/** Converts `HelmConversionRunCancelledLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionRunCancelledLogSerializer = {
  parse(json: any, path = "$"): HelmConversionRunCancelledLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["harbor_id", "run_id"]),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      runId: decodeString(json["run_id"], path, "run_id"),
    };
  },

  serialize(value: HelmConversionRunCancelledLog): any {
    return {
      ...extraProperties(value, ["harborId", "runId"]),
      harbor_id: value.harborId,
      run_id: value.runId,
    };
  },
};
