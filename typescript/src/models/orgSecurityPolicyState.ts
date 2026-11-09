// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type SecurityPolicy, SecurityPolicySerializer } from "./securityPolicy.js";
import {
  type SecurityPolicyValue,
  SecurityPolicyValueSerializer,
} from "./securityPolicyValue.js";

export interface OrgSecurityPolicyState {
  policy: SecurityPolicy | (string & {});
  value: SecurityPolicyValue;
}

/** Converts `OrgSecurityPolicyState` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgSecurityPolicyStateSerializer = {
  parse(json: any, path = "$"): OrgSecurityPolicyState {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["policy", "value"]),
      policy: SecurityPolicySerializer.parse(json["policy"], decodePath(path, "policy")),
      value: SecurityPolicyValueSerializer.parse(
        json["value"],
        decodePath(path, "value")
      ),
    };
  },

  serialize(value: OrgSecurityPolicyState): any {
    return {
      ...extraProperties(value, ["policy", "value"]),
      policy: SecurityPolicySerializer.serialize(value.policy),
      value: SecurityPolicyValueSerializer.serialize(value.value),
    };
  },
};
