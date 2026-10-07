// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Editable Keycloak-client settings. `client_id` is not among them — the CRD
 * marks it immutable, since changing it would re-point the account's grants.
 */
export interface UpdateServiceAccountCrdRequestBody {
  description?: string | null | undefined;
  enabled: boolean;
  /**
   * `true` switches the client to browser flow: it authenticates without a
   * secret, and its stored credentials are dropped.
   */
  publicClient: boolean;
  redirectUris: string[];
  webOrigins: string[];
}

/** Converts `UpdateServiceAccountCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateServiceAccountCrdRequestBodySerializer = {
  parse(json: any): UpdateServiceAccountCrdRequestBody {
    return {
      ...extraProperties(json, [
        "description",
        "enabled",
        "public_client",
        "redirect_uris",
        "web_origins",
      ]),
      description: json["description"],
      enabled: json["enabled"],
      publicClient: json["public_client"],
      redirectUris: json["redirect_uris"],
      webOrigins: json["web_origins"],
    };
  },

  serialize(value: UpdateServiceAccountCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "description",
        "enabled",
        "publicClient",
        "redirectUris",
        "webOrigins",
      ]),
      description: value.description,
      enabled: value.enabled,
      public_client: value.publicClient,
      redirect_uris: value.redirectUris,
      web_origins: value.webOrigins,
    };
  },
};
