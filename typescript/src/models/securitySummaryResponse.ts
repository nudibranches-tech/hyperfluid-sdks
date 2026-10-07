// this file is @generated
import { extraProperties } from "../json.js";
import {
  type ResourceDenialCount,
  ResourceDenialCountSerializer,
} from "./resourceDenialCount.js";
import { type UserDenialCount, UserDenialCountSerializer } from "./userDenialCount.js";

export interface SecuritySummaryResponse {
  allowed: number;
  denied: number;
  topDeniedResources: ResourceDenialCount[];
  topDeniedUsers: UserDenialCount[];
  totalAttempts: number;
}

/** Converts `SecuritySummaryResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecuritySummaryResponseSerializer = {
  parse(json: any): SecuritySummaryResponse {
    return {
      ...extraProperties(json, [
        "allowed",
        "denied",
        "top_denied_resources",
        "top_denied_users",
        "total_attempts",
      ]),
      allowed: json["allowed"],
      denied: json["denied"],
      topDeniedResources: json["top_denied_resources"].map((item: any) =>
        ResourceDenialCountSerializer.parse(item)
      ),
      topDeniedUsers: json["top_denied_users"].map((item: any) =>
        UserDenialCountSerializer.parse(item)
      ),
      totalAttempts: json["total_attempts"],
    };
  },

  serialize(value: SecuritySummaryResponse): any {
    return {
      ...extraProperties(value, [
        "allowed",
        "denied",
        "topDeniedResources",
        "topDeniedUsers",
        "totalAttempts",
      ]),
      allowed: value.allowed,
      denied: value.denied,
      top_denied_resources: value.topDeniedResources.map((item: any) =>
        ResourceDenialCountSerializer.serialize(item)
      ),
      top_denied_users: value.topDeniedUsers.map((item: any) =>
        UserDenialCountSerializer.serialize(item)
      ),
      total_attempts: value.totalAttempts,
    };
  },
};
