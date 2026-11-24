// this file is @generated
import { decodeString } from "../decode.js";

export const ConditionKind = {
  AuthenticationLevel: "authentication_level",
  AuthorizationRole: "authorization_role",
  UserInteraction: "user_interaction",
  SystemConfiguration: "system_configuration",
  NetworkRouting: "network_routing",
  EnvironmentalDependency: "environmental_dependency",
  DataState: "data_state",
  TimingDependency: "timing_dependency",
  ThirdPartyDependency: "third_party_dependency",
} as const;
export type ConditionKind = (typeof ConditionKind)[keyof typeof ConditionKind];

/** Converts `ConditionKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConditionKindSerializer = {
  parse(json: any, path = "$"): ConditionKind {
    return decodeString(json, path) as ConditionKind;
  },

  serialize(value: ConditionKind | (string & {})): any {
    return value;
  },
};
