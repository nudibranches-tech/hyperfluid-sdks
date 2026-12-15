// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type UserPoolClientKind,
  UserPoolClientKindSerializer,
} from "./userPoolClientKind.js";

export interface UserPoolClientSpec {
  kind: UserPoolClientKind | (string & {});
  /** `Public` only: a native app (RFC 8252 private-use schemes and loopback). */
  native?: boolean | null | undefined;
  /** Name of a `UserPool` in the same namespace. */
  poolRef: string;
  postLogoutRedirectUris?: string[] | undefined;
  /** Exact redirect URIs. */
  redirectUris?: string[] | undefined;
  /**
   * `Machine` only: `management:read` / `management:write` grant access to
   * the pool's Management API.
   */
  scopes?: string[] | undefined;
}

/** Converts `UserPoolClientSpec` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserPoolClientSpecSerializer = {
  parse(json: any, path = "$"): UserPoolClientSpec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "kind",
        "native",
        "poolRef",
        "postLogoutRedirectUris",
        "redirectUris",
        "scopes",
      ]),
      kind: UserPoolClientKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      native:
        json["native"] != null
          ? decodeBoolean(json["native"], path, "native")
          : json["native"],
      poolRef: decodeString(json["poolRef"], path, "poolRef"),
      postLogoutRedirectUris:
        json["postLogoutRedirectUris"] != null
          ? decodeList(
              json["postLogoutRedirectUris"],
              path,
              "postLogoutRedirectUris",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      redirectUris:
        json["redirectUris"] != null
          ? decodeList(
              json["redirectUris"],
              path,
              "redirectUris",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      scopes:
        json["scopes"] != null
          ? decodeList(
              json["scopes"],
              path,
              "scopes",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
    };
  },

  serialize(value: UserPoolClientSpec): any {
    return {
      ...extraProperties(value, [
        "kind",
        "native",
        "poolRef",
        "postLogoutRedirectUris",
        "redirectUris",
        "scopes",
      ]),
      kind: UserPoolClientKindSerializer.serialize(value.kind),
      native: value.native,
      poolRef: value.poolRef,
      postLogoutRedirectUris: value.postLogoutRedirectUris,
      redirectUris: value.redirectUris,
      scopes: value.scopes,
    };
  },
};
