// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type BluewarpGrant, BluewarpGrantSerializer } from "./bluewarpGrant.js";
/**
 * The answer of a renewal: a `use: renew` token with the same `sid`, `cnf`,
 * `send` and `hid`. `Debug` never prints the token.
 */
export interface RenewVirtualDesktopBluewarpSessionResponse {
  expiresAt: Date;
  grants: (BluewarpGrant | (string & {}))[];
  token: string;
}

/** Converts `RenewVirtualDesktopBluewarpSessionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RenewVirtualDesktopBluewarpSessionResponseSerializer = {
  parse(json: any, path = "$"): RenewVirtualDesktopBluewarpSessionResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["expires_at", "grants", "token"]),
      expiresAt: decodeDateTime(json["expires_at"], path, "expires_at"),
      grants: decodeList(
        json["grants"],
        path,
        "grants",
        (item: any, p: string, i: number) =>
          BluewarpGrantSerializer.parse(item, decodePath(p, i))
      ),
      token: decodeString(json["token"], path, "token"),
    };
  },

  serialize(value: RenewVirtualDesktopBluewarpSessionResponse): any {
    return {
      ...extraProperties(value, ["expiresAt", "grants", "token"]),
      expires_at: value.expiresAt,
      grants: value.grants.map((item: any) => BluewarpGrantSerializer.serialize(item)),
      token: value.token,
    };
  },
};
