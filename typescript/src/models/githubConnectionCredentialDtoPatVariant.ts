// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Fine-grained or classic PAT. Escape hatch — GitHub App installs are
 * preferred (narrower permissions).
 */
export interface GithubConnectionCredentialDtoPatVariant {
  kind: "pat";
  /**
   * The token. Org-scoped pools need `manage_runners:org` (classic:
   * `admin:org`); repo-scoped pools need repo admin.
   */
  token: string;
}

/** Converts `GithubConnectionCredentialDtoPatVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const GithubConnectionCredentialDtoPatVariantSerializer = {
  parse(json: any): GithubConnectionCredentialDtoPatVariant {
    return {
      ...extraProperties(json, ["kind", "token"]),
      kind: json["kind"] ?? "pat",
      token: json["token"],
    };
  },

  serialize(value: GithubConnectionCredentialDtoPatVariant): any {
    return {
      ...extraProperties(value, ["kind", "token"]),
      kind: value.kind ?? "pat",
      token: value.token,
    };
  },
};
