// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * The Keycloak client settings that can be chosen up front.
 *
 * All of them are optional and fall back to the confidential-machine-account
 * defaults this endpoint has always applied, so a caller that only sends
 * `client_id` gets exactly the account it used to get.
 *
 * `public_client` is worth setting here rather than editing afterwards:
 * switching a confidential client to public later destroys its stored secret
 * and there is no way to recover the old one.
 */
export interface CreateServiceAccountCrdRequestBody {
  /**
   * The Keycloak client id, also the name of the `ServiceAccount` resource:
   * lowercase letters, digits and hyphens. Clients usually derive it from
   * `display_name` as a slug.
   */
  clientId: string;
  description?: string | null | undefined;
  /**
   * Human-readable name shown in the console; any characters. Defaults to
   * `client_id`.
   */
  displayName?: string | null | undefined;
  enabled?: boolean | null | undefined;
  publicClient?: boolean | null | undefined;
  redirectUris?: string[] | null | undefined;
  webOrigins?: string[] | null | undefined;
}

/** Converts `CreateServiceAccountCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateServiceAccountCrdRequestBodySerializer = {
  parse(json: any, path = "$"): CreateServiceAccountCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "client_id",
        "description",
        "display_name",
        "enabled",
        "public_client",
        "redirect_uris",
        "web_origins",
      ]),
      clientId: decodeString(json["client_id"], path, "client_id"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName:
        json["display_name"] != null
          ? decodeString(json["display_name"], path, "display_name")
          : json["display_name"],
      enabled:
        json["enabled"] != null
          ? decodeBoolean(json["enabled"], path, "enabled")
          : json["enabled"],
      publicClient:
        json["public_client"] != null
          ? decodeBoolean(json["public_client"], path, "public_client")
          : json["public_client"],
      redirectUris:
        json["redirect_uris"] != null
          ? decodeList(
              json["redirect_uris"],
              path,
              "redirect_uris",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["redirect_uris"],
      webOrigins:
        json["web_origins"] != null
          ? decodeList(
              json["web_origins"],
              path,
              "web_origins",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["web_origins"],
    };
  },

  serialize(value: CreateServiceAccountCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "clientId",
        "description",
        "displayName",
        "enabled",
        "publicClient",
        "redirectUris",
        "webOrigins",
      ]),
      client_id: value.clientId,
      description: value.description,
      display_name: value.displayName,
      enabled: value.enabled,
      public_client: value.publicClient,
      redirect_uris: value.redirectUris,
      web_origins: value.webOrigins,
    };
  },
};
