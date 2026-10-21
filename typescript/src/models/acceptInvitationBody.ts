// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject } from "../decode.js";

export interface AcceptInvitationBody {}

/** Converts `AcceptInvitationBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const AcceptInvitationBodySerializer = {
  parse(json: any, path = "$"): AcceptInvitationBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, []),
    };
  },

  serialize(value: AcceptInvitationBody): any {
    return {
      ...extraProperties(value, []),
    };
  },
};
