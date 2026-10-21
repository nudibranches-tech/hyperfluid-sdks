// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type GithubConnectionCredentialDtoGithubAppVariant,
  GithubConnectionCredentialDtoGithubAppVariantSerializer,
} from "./githubConnectionCredentialDtoGithubAppVariant.js";
import {
  type GithubConnectionCredentialDtoPatVariant,
  GithubConnectionCredentialDtoPatVariantSerializer,
} from "./githubConnectionCredentialDtoPatVariant.js";

export interface GithubConnectionCredentialDtoPat
  extends GithubConnectionCredentialDtoPatVariant {
  kind: "pat";
}
export interface GithubConnectionCredentialDtoGithubApp
  extends GithubConnectionCredentialDtoGithubAppVariant {
  kind: "github_app";
}

/**
 * Credential payload for a new `GithubConnection`. Stored as an org-scoped
 * user-secret in the platform secret store; never returned by any read
 * endpoint.
 *
 * Deliberately **not** `Serialize` (nothing serializes an inbound credential —
 * the stored document is built from the domain type) and its [`fmt::Debug`] is
 * hand-written to redact the secret material: a derived `Debug` puts the raw
 * PAT or App private key one `{:?}` — an axum rejection log, a `dbg!`, a
 * `tracing` field — away from the log pipeline.
 */
export type GithubConnectionCredentialDto =
  | GithubConnectionCredentialDtoPat
  | GithubConnectionCredentialDtoGithubApp;

/** Converts `GithubConnectionCredentialDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const GithubConnectionCredentialDtoSerializer = {
  parse(json: any, path = "$"): GithubConnectionCredentialDto {
    decodeObject(json, path);
    switch (json["kind"]) {
      case "pat":
        return {
          ...GithubConnectionCredentialDtoPatVariantSerializer.parse(json, path),
          kind: "pat",
        };
      case "github_app":
        return {
          ...GithubConnectionCredentialDtoGithubAppVariantSerializer.parse(json, path),
          kind: "github_app",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: GithubConnectionCredentialDto): any {
    switch (value.kind) {
      case "pat":
        return {
          ...GithubConnectionCredentialDtoPatVariantSerializer.serialize(value),
          kind: "pat",
        };
      case "github_app":
        return {
          ...GithubConnectionCredentialDtoGithubAppVariantSerializer.serialize(value),
          kind: "github_app",
        };
      default:
        return value;
    }
  },
};
