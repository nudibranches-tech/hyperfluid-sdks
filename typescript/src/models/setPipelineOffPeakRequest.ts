// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type OffPeakMode, OffPeakModeSerializer } from "./offPeakMode.js";
/** Request body for PUT /organizations/{org_id}/pipelines/{pipeline_id}/off-peak */
export interface SetPipelineOffPeakRequest {
  offPeak?: OffPeakMode | null | undefined;
}

/** Converts `SetPipelineOffPeakRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetPipelineOffPeakRequestSerializer = {
  parse(json: any, path = "$"): SetPipelineOffPeakRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["off_peak"]),
      offPeak:
        json["off_peak"] != null
          ? OffPeakModeSerializer.parse(json["off_peak"], decodePath(path, "off_peak"))
          : json["off_peak"],
    };
  },

  serialize(value: SetPipelineOffPeakRequest): any {
    return {
      ...extraProperties(value, ["offPeak"]),
      off_peak:
        value.offPeak != null
          ? OffPeakModeSerializer.serialize(value.offPeak)
          : value.offPeak,
    };
  },
};
