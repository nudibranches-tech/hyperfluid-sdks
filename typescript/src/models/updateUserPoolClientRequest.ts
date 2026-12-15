// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** The client's redirect addresses: what can change without a new client ID. */
export interface UpdateUserPoolClientRequest {
  postLogoutRedirectUris?: string[] | undefined;
  redirectUris: string[];
}

/** Converts `UpdateUserPoolClientRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateUserPoolClientRequestSerializer = {
  parse(json: any, path = "$"): UpdateUserPoolClientRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["post_logout_redirect_uris", "redirect_uris"]),
      postLogoutRedirectUris:
        json["post_logout_redirect_uris"] != null
          ? decodeList(
              json["post_logout_redirect_uris"],
              path,
              "post_logout_redirect_uris",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      redirectUris: decodeList(
        json["redirect_uris"],
        path,
        "redirect_uris",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: UpdateUserPoolClientRequest): any {
    return {
      ...extraProperties(value, ["postLogoutRedirectUris", "redirectUris"]),
      post_logout_redirect_uris: value.postLogoutRedirectUris,
      redirect_uris: value.redirectUris,
    };
  },
};
