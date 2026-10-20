// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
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
  parse(json: any, path = "$"): SecuritySummaryResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allowed",
        "denied",
        "top_denied_resources",
        "top_denied_users",
        "total_attempts",
      ]),
      allowed: decodeInteger(json["allowed"], path, "allowed"),
      denied: decodeInteger(json["denied"], path, "denied"),
      topDeniedResources: decodeList(
        json["top_denied_resources"],
        path,
        "top_denied_resources",
        (item: any, p: string, i: number) =>
          ResourceDenialCountSerializer.parse(item, decodePath(p, i))
      ),
      topDeniedUsers: decodeList(
        json["top_denied_users"],
        path,
        "top_denied_users",
        (item: any, p: string, i: number) =>
          UserDenialCountSerializer.parse(item, decodePath(p, i))
      ),
      totalAttempts: decodeInteger(json["total_attempts"], path, "total_attempts"),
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
