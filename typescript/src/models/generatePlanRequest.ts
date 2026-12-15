// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface GeneratePlanRequest {
  /** A hint for the AI that writes the Tasks. */
  guidance?: string | null | undefined;
}

/** Converts `GeneratePlanRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const GeneratePlanRequestSerializer = {
  parse(json: any, path = "$"): GeneratePlanRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["guidance"]),
      guidance:
        json["guidance"] != null
          ? decodeString(json["guidance"], path, "guidance")
          : json["guidance"],
    };
  },

  serialize(value: GeneratePlanRequest): any {
    return {
      ...extraProperties(value, ["guidance"]),
      guidance: value.guidance,
    };
  },
};
