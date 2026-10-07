// this file is @generated
import { extraProperties } from "../json.js";

export interface AcceptInvitationBody {}

/** Converts `AcceptInvitationBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const AcceptInvitationBodySerializer = {
  parse(json: any): AcceptInvitationBody {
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
