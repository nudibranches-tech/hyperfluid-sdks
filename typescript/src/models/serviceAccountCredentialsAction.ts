// this file is @generated
import { decodeString } from "../decode.js";
/** How a service account's credentials left the console. */
export const ServiceAccountCredentialsAction = {
  Download: "download",
  Rotate: "rotate",
} as const;
export type ServiceAccountCredentialsAction =
  (typeof ServiceAccountCredentialsAction)[keyof typeof ServiceAccountCredentialsAction];

/** Converts `ServiceAccountCredentialsAction` values from (`parse`) and to (`serialize`) their JSON form. */
export const ServiceAccountCredentialsActionSerializer = {
  parse(json: any, path = "$"): ServiceAccountCredentialsAction {
    return decodeString(json, path) as ServiceAccountCredentialsAction;
  },

  serialize(value: ServiceAccountCredentialsAction | (string & {})): any {
    return value;
  },
};
