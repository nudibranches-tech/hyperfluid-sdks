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
