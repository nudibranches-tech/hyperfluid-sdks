// this file is @generated
import { extraProperties } from "../json.js";
/** Head pod sizing. `None` fields resolve to the platform default. */
export interface NextflowHeadRequest {
  cpu?: string | null | undefined;
  memory?: string | null | undefined;
}

/** Converts `NextflowHeadRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextflowHeadRequestSerializer = {
  parse(json: any): NextflowHeadRequest {
    return {
      ...extraProperties(json, ["cpu", "memory"]),
      cpu: json["cpu"],
      memory: json["memory"],
    };
  },

  serialize(value: NextflowHeadRequest): any {
    return {
      ...extraProperties(value, ["cpu", "memory"]),
      cpu: value.cpu,
      memory: value.memory,
    };
  },
};
