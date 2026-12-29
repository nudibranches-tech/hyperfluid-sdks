// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type GithubConnectionTargetKind,
  GithubConnectionTargetKindSerializer,
} from "./githubConnectionTargetKind.js";
/**
 * One place a stored `GithubConnection` can register a runner pool, as GitHub
 * itself reports it.
 */
export interface GithubConnectionTarget {
  /** Whether the credential really carries runner-management rights here. */
  canManageRunners: boolean;
  /**
   * The App installation id backing this target. Always set for a
   * `github_app` connection (and always the one the connection is pinned
   * to); always `null` for a `pat` connection, which has no installation.
   */
  installationId?: number | null | undefined;
  kind: GithubConnectionTargetKind | (string & {});
  /**
   * Organization or user login, e.g. `nudibranches-tech`. Validated against
   * the GitHub login character set before being echoed.
   */
  login: string;
}

/** Converts `GithubConnectionTarget` values from (`parse`) and to (`serialize`) their JSON form. */
export const GithubConnectionTargetSerializer = {
  parse(json: any, path = "$"): GithubConnectionTarget {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "can_manage_runners",
        "installation_id",
        "kind",
        "login",
      ]),
      canManageRunners: decodeBoolean(
        json["can_manage_runners"],
        path,
        "can_manage_runners"
      ),
      installationId:
        json["installation_id"] != null
          ? decodeInteger(json["installation_id"], path, "installation_id")
          : json["installation_id"],
      kind: GithubConnectionTargetKindSerializer.parse(
        json["kind"],
        decodePath(path, "kind")
      ),
      login: decodeString(json["login"], path, "login"),
    };
  },

  serialize(value: GithubConnectionTarget): any {
    return {
      ...extraProperties(value, ["canManageRunners", "installationId", "kind", "login"]),
      can_manage_runners: value.canManageRunners,
      installation_id: value.installationId,
      kind: GithubConnectionTargetKindSerializer.serialize(value.kind),
      login: value.login,
    };
  },
};
