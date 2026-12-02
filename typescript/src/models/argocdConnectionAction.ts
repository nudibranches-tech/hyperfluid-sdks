// this file is @generated
import { decodeString } from "../decode.js";
/** What happened to an organization's Argo CD connection. */
export const ArgocdConnectionAction = {
  Created: "created",
  Updated: "updated",
  Deleted: "deleted",
} as const;
export type ArgocdConnectionAction =
  (typeof ArgocdConnectionAction)[keyof typeof ArgocdConnectionAction];

/** Converts `ArgocdConnectionAction` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdConnectionActionSerializer = {
  parse(json: any, path = "$"): ArgocdConnectionAction {
    return decodeString(json, path) as ArgocdConnectionAction;
  },

  serialize(value: ArgocdConnectionAction | (string & {})): any {
    return value;
  },
};
