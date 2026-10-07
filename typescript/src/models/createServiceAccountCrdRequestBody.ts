// this file is @generated
import { extraProperties } from "../json.js";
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
  clientId: string;
  description?: string | null | undefined;
  enabled?: boolean | null | undefined;
  publicClient?: boolean | null | undefined;
  redirectUris?: string[] | null | undefined;
  webOrigins?: string[] | null | undefined;
}

/** Converts `CreateServiceAccountCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateServiceAccountCrdRequestBodySerializer = {
  parse(json: any): CreateServiceAccountCrdRequestBody {
    return {
      ...extraProperties(json, [
        "client_id",
        "description",
        "enabled",
        "public_client",
        "redirect_uris",
        "web_origins",
      ]),
      clientId: json["client_id"],
      description: json["description"],
      enabled: json["enabled"],
      publicClient: json["public_client"],
      redirectUris: json["redirect_uris"],
      webOrigins: json["web_origins"],
    };
  },

  serialize(value: CreateServiceAccountCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "clientId",
        "description",
        "enabled",
        "publicClient",
        "redirectUris",
        "webOrigins",
      ]),
      client_id: value.clientId,
      description: value.description,
      enabled: value.enabled,
      public_client: value.publicClient,
      redirect_uris: value.redirectUris,
      web_origins: value.webOrigins,
    };
  },
};
