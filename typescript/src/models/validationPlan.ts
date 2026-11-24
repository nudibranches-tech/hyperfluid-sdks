// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ValidationPlan {
  deployment?: string | null | undefined;
  local?: string | null | undefined;
}

/** Converts `ValidationPlan` values from (`parse`) and to (`serialize`) their JSON form. */
export const ValidationPlanSerializer = {
  parse(json: any, path = "$"): ValidationPlan {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["deployment", "local"]),
      deployment:
        json["deployment"] != null
          ? decodeString(json["deployment"], path, "deployment")
          : json["deployment"],
      local:
        json["local"] != null
          ? decodeString(json["local"], path, "local")
          : json["local"],
    };
  },

  serialize(value: ValidationPlan): any {
    return {
      ...extraProperties(value, ["deployment", "local"]),
      deployment: value.deployment,
      local: value.local,
    };
  },
};
