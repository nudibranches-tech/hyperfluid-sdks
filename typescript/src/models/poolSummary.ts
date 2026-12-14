// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface PoolSummary {
  failedSignIns24h: number;
  monthlyActiveUsers: number;
  passkeySignIns24h: number;
  signIns24h: number;
  users: number;
}

/** Converts `PoolSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const PoolSummarySerializer = {
  parse(json: any, path = "$"): PoolSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "failed_sign_ins_24h",
        "monthly_active_users",
        "passkey_sign_ins_24h",
        "sign_ins_24h",
        "users",
      ]),
      failedSignIns24h: decodeInteger(
        json["failed_sign_ins_24h"],
        path,
        "failed_sign_ins_24h"
      ),
      monthlyActiveUsers: decodeInteger(
        json["monthly_active_users"],
        path,
        "monthly_active_users"
      ),
      passkeySignIns24h: decodeInteger(
        json["passkey_sign_ins_24h"],
        path,
        "passkey_sign_ins_24h"
      ),
      signIns24h: decodeInteger(json["sign_ins_24h"], path, "sign_ins_24h"),
      users: decodeInteger(json["users"], path, "users"),
    };
  },

  serialize(value: PoolSummary): any {
    return {
      ...extraProperties(value, [
        "failedSignIns24h",
        "monthlyActiveUsers",
        "passkeySignIns24h",
        "signIns24h",
        "users",
      ]),
      failed_sign_ins_24h: value.failedSignIns24h,
      monthly_active_users: value.monthlyActiveUsers,
      passkey_sign_ins_24h: value.passkeySignIns24h,
      sign_ins_24h: value.signIns24h,
      users: value.users,
    };
  },
};
