// this file is @generated
import { decodeString } from "../decode.js";
/** What was done to a workstation's git credential. */
export const ScmCredentialChangeAction = {
  Rotate: "rotate",
  Replace: "replace",
  Refresh: "refresh",
  Remint: "remint",
  Restart: "restart",
} as const;
export type ScmCredentialChangeAction =
  (typeof ScmCredentialChangeAction)[keyof typeof ScmCredentialChangeAction];

/** Converts `ScmCredentialChangeAction` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScmCredentialChangeActionSerializer = {
  parse(json: any, path = "$"): ScmCredentialChangeAction {
    return decodeString(json, path) as ScmCredentialChangeAction;
  },

  serialize(value: ScmCredentialChangeAction | (string & {})): any {
    return value;
  },
};
