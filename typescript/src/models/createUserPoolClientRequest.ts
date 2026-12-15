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

export interface CreateUserPoolClientRequest {
  kind: UserPoolClientKind;
  name: string;
  native?: boolean | null | undefined;
  postLogoutRedirectUris?: string[] | undefined;
  redirectUris?: string[] | undefined;
  scopes?: string[] | undefined;
}

/** Converts `CreateUserPoolClientRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateUserPoolClientRequestSerializer = {
  parse(json: any, path = "$"): CreateUserPoolClientRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "kind",
        "name",
        "native",
        "post_logout_redirect_uris",
        "redirect_uris",
        "scopes",
      ]),
      kind: UserPoolClientKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      name: decodeString(json["name"], path, "name"),
      native:
        json["native"] != null
          ? decodeBoolean(json["native"], path, "native")
          : json["native"],
      postLogoutRedirectUris:
        json["post_logout_redirect_uris"] != null
          ? decodeList(
              json["post_logout_redirect_uris"],
              path,
              "post_logout_redirect_uris",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      redirectUris:
        json["redirect_uris"] != null
          ? decodeList(
              json["redirect_uris"],
              path,
              "redirect_uris",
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

  serialize(value: CreateUserPoolClientRequest): any {
    return {
      ...extraProperties(value, [
        "kind",
        "name",
        "native",
        "postLogoutRedirectUris",
        "redirectUris",
        "scopes",
      ]),
      kind: UserPoolClientKindSerializer.serialize(value.kind),
      name: value.name,
      native: value.native,
      post_logout_redirect_uris: value.postLogoutRedirectUris,
      redirect_uris: value.redirectUris,
      scopes: value.scopes,
    };
  },
};
