// this file is @generated
import { decodeString } from "../decode.js";
/** Who would decide the request, as a label: never a name. */
export const ApproverGroup = {
  EnvironmentAdmins: "environment_admins",
  OrganizationAdmins: "organization_admins",
  PlatformTeam: "platform_team",
} as const;
export type ApproverGroup = (typeof ApproverGroup)[keyof typeof ApproverGroup];

/** Converts `ApproverGroup` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApproverGroupSerializer = {
  parse(json: any, path = "$"): ApproverGroup {
    return decodeString(json, path) as ApproverGroup;
  },

  serialize(value: ApproverGroup | (string & {})): any {
    return value;
  },
};
