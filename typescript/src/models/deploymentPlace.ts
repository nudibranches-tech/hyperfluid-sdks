// this file is @generated
import { decodeString } from "../decode.js";

export const DeploymentPlace = {
  Preview: "preview",
  Staging: "staging",
  Production: "production",
} as const;
export type DeploymentPlace = (typeof DeploymentPlace)[keyof typeof DeploymentPlace];

/** Converts `DeploymentPlace` values from (`parse`) and to (`serialize`) their JSON form. */
export const DeploymentPlaceSerializer = {
  parse(json: any, path = "$"): DeploymentPlace {
    return decodeString(json, path) as DeploymentPlace;
  },

  serialize(value: DeploymentPlace | (string & {})): any {
    return value;
  },
};
