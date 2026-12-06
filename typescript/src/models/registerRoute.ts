// this file is @generated
import { decodeString } from "../decode.js";
/** Which side of the evidence an entry comes from. */
export const RegisterRoute = {
  Request: "request",
  Direct: "direct",
} as const;
export type RegisterRoute = (typeof RegisterRoute)[keyof typeof RegisterRoute];

/** Converts `RegisterRoute` values from (`parse`) and to (`serialize`) their JSON form. */
export const RegisterRouteSerializer = {
  parse(json: any, path = "$"): RegisterRoute {
    return decodeString(json, path) as RegisterRoute;
  },

  serialize(value: RegisterRoute | (string & {})): any {
    return value;
  },
};
