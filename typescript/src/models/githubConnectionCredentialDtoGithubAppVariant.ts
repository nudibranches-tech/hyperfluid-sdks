// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * GitHub App installation — org scope needs only
 * `Self-hosted runners: read & write` + `Metadata: read`.
 */
export interface GithubConnectionCredentialDtoGithubAppVariant {
  /** App id (or client id) as shown on the App's settings page. */
  appId: string;
  /**
   * **Optional.** The installation this connection is pinned to.
   *
   * Left out, Hyperfluid asks GitHub (`GET /app/installations`, signed
   * with the key below) and fills it in — which is the whole point: the
   * installation id is otherwise a number the user has to dig out of
   * the tail of a `…/settings/installations/<id>` URL. It is only
   * required when the App is installed on more than one account, and
   * the 400 in that case names every candidate with its id.
   */
  installationId?: string | null | undefined;
  kind: "github_app";
  /** PEM-encoded App private key. */
  privateKey: string;
}

/** Converts `GithubConnectionCredentialDtoGithubAppVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const GithubConnectionCredentialDtoGithubAppVariantSerializer = {
  parse(json: any, path = "$"): GithubConnectionCredentialDtoGithubAppVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["app_id", "installation_id", "kind", "private_key"]),
      appId: decodeString(json["app_id"], path, "app_id"),
      installationId:
        json["installation_id"] != null
          ? decodeString(json["installation_id"], path, "installation_id")
          : json["installation_id"],
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "github_app")
          : "github_app",
      privateKey: decodeString(json["private_key"], path, "private_key"),
    };
  },

  serialize(value: GithubConnectionCredentialDtoGithubAppVariant): any {
    return {
      ...extraProperties(value, ["appId", "installationId", "kind", "privateKey"]),
      app_id: value.appId,
      installation_id: value.installationId,
      kind: value.kind ?? "github_app",
      private_key: value.privateKey,
    };
  },
};
