// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type GitProvider, GitProviderSerializer } from "./gitProvider.js";
import { type GitRef, GitRefSerializer } from "./gitRef.js";
import { type SecretManagerRef, SecretManagerRefSerializer } from "./secretManagerRef.js";
import { type SyncPolicy, SyncPolicySerializer } from "./syncPolicy.js";
/**
 * A repository file (`hyperfluid.toml`) that declares the app's image.
 *
 * Every optional field is a platform default when absent, resolved at
 * reconcile and never written into the spec.
 */
export interface GitImageSource {
  /**
   * API base URL of a self-hosted provider (GitHub Enterprise, self-managed
   * GitLab, external Forgejo). Absent means the provider's public host, or
   * the organization's own Forgejo.
   */
  baseUrl?: string | null | undefined;
  /**
   * Key of the `[containers.<key>]` entry this app reads. Absent means the
   * ContainerApp's name.
   */
  container?: string | null | undefined;
  credential: SecretManagerRef;
  /** Seconds between two checks, at least 300. Absent means 300. */
  intervalSeconds?: number | null | undefined;
  /** Path of the file in the repository. Absent means `hyperfluid.toml`. */
  path?: string | null | undefined;
  provider: GitProvider;
  ref?: GitRef | null | undefined;
  /**
   * Repository path on the provider, e.g. `acme/orders-api` (GitLab: the
   * full group path).
   */
  repository: string;
  syncPolicy?: SyncPolicy | null | undefined;
}

/** Converts `GitImageSource` values from (`parse`) and to (`serialize`) their JSON form. */
export const GitImageSourceSerializer = {
  parse(json: any, path = "$"): GitImageSource {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "baseUrl",
        "container",
        "credential",
        "intervalSeconds",
        "path",
        "provider",
        "ref",
        "repository",
        "syncPolicy",
      ]),
      baseUrl:
        json["baseUrl"] != null
          ? decodeString(json["baseUrl"], path, "baseUrl")
          : json["baseUrl"],
      container:
        json["container"] != null
          ? decodeString(json["container"], path, "container")
          : json["container"],
      credential: SecretManagerRefSerializer.parse(
        json["credential"],
        decodePath(path, "credential")
      ),
      intervalSeconds:
        json["intervalSeconds"] != null
          ? decodeInteger(json["intervalSeconds"], path, "intervalSeconds")
          : json["intervalSeconds"],
      path:
        json["path"] != null ? decodeString(json["path"], path, "path") : json["path"],
      provider: GitProviderSerializer.parse(
        json["provider"],
        decodePath(path, "provider")
      ),
      ref:
        json["ref"] != null
          ? GitRefSerializer.parse(json["ref"], decodePath(path, "ref"))
          : json["ref"],
      repository: decodeString(json["repository"], path, "repository"),
      syncPolicy:
        json["syncPolicy"] != null
          ? SyncPolicySerializer.parse(json["syncPolicy"], decodePath(path, "syncPolicy"))
          : json["syncPolicy"],
    };
  },

  serialize(value: GitImageSource): any {
    return {
      ...extraProperties(value, [
        "baseUrl",
        "container",
        "credential",
        "intervalSeconds",
        "path",
        "provider",
        "ref",
        "repository",
        "syncPolicy",
      ]),
      baseUrl: value.baseUrl,
      container: value.container,
      credential: SecretManagerRefSerializer.serialize(value.credential),
      intervalSeconds: value.intervalSeconds,
      path: value.path,
      provider: GitProviderSerializer.serialize(value.provider),
      ref: value.ref != null ? GitRefSerializer.serialize(value.ref) : value.ref,
      repository: value.repository,
      syncPolicy:
        value.syncPolicy != null
          ? SyncPolicySerializer.serialize(value.syncPolicy)
          : value.syncPolicy,
    };
  },
};
