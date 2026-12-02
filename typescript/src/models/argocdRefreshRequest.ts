// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";
/** Asks Argo CD to compare the application with Git. */
export interface ArgocdRefreshRequest {
  /** Drop Argo CD's caches for the application first. */
  hard?: boolean | undefined;
}

/** Converts `ArgocdRefreshRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdRefreshRequestSerializer = {
  parse(json: any, path = "$"): ArgocdRefreshRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["hard"]),
      hard: json["hard"] != null ? decodeBoolean(json["hard"], path, "hard") : undefined,
    };
  },

  serialize(value: ArgocdRefreshRequest): any {
    return {
      ...extraProperties(value, ["hard"]),
      hard: value.hard,
    };
  },
};
