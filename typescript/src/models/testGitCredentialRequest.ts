// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type GitProvider, GitProviderSerializer } from "./gitProvider.js";

export interface TestGitCredentialRequest {
  /**
   * The instance, as the source would name it. Absent means the provider's
   * public instance, or the environment's own Forgejo.
   */
  baseUrl?: string | null | undefined;
  /** Name of the Git Credential secret. */
  credential: string;
  provider: GitProvider;
}

/** Converts `TestGitCredentialRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestGitCredentialRequestSerializer = {
  parse(json: any, path = "$"): TestGitCredentialRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["base_url", "credential", "provider"]),
      baseUrl:
        json["base_url"] != null
          ? decodeString(json["base_url"], path, "base_url")
          : json["base_url"],
      credential: decodeString(json["credential"], path, "credential"),
      provider: GitProviderSerializer.parse(
        json["provider"],
        decodePath(path, "provider")
      ),
    };
  },

  serialize(value: TestGitCredentialRequest): any {
    return {
      ...extraProperties(value, ["baseUrl", "credential", "provider"]),
      base_url: value.baseUrl,
      credential: value.credential,
      provider: GitProviderSerializer.serialize(value.provider),
    };
  },
};
