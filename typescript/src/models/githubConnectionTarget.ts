// this file is @generated
import { extraProperties } from "../json.js";
import {
  type GithubConnectionTargetKind,
  GithubConnectionTargetKindSerializer,
} from "./githubConnectionTargetKind.js";
/**
 * One place a stored `GithubConnection` can register a runner pool, as GitHub
 * itself reports it.
 *
 * This is what makes the pool-create form self-filling: `login` is the value
 * `scope` needs, and `installation_id` is the number the user used to copy out
 * of an installation settings URL by hand.
 */
export interface GithubConnectionTarget {
  /**
   * Whether the credential really carries runner-management rights here.
   *
   * For an App, derived from the installation's permissions
   * (`organization_self_hosted_runners: write`, or the broader
   * `administration: write`) — a `false` here is why a pool would otherwise
   * come up and then fail to register. For a PAT this is `true` by
   * assumption: GitHub does not report a token's scopes on these endpoints.
   */
  canManageRunners: boolean;
  /**
   * The App installation id backing this target. Always set for a
   * `github_app` connection (and always the one the connection is pinned
   * to); always `null` for a `pat` connection, which has no installation.
   */
  installationId?: number | null | undefined;
  kind: GithubConnectionTargetKind;
  /**
   * Organization or user login, e.g. `nudibranches-tech`. Validated against
   * the GitHub login character set before being echoed.
   */
  login: string;
}

/** Converts `GithubConnectionTarget` values from (`parse`) and to (`serialize`) their JSON form. */
export const GithubConnectionTargetSerializer = {
  parse(json: any): GithubConnectionTarget {
    return {
      ...extraProperties(json, [
        "can_manage_runners",
        "installation_id",
        "kind",
        "login",
      ]),
      canManageRunners: json["can_manage_runners"],
      installationId: json["installation_id"],
      kind: GithubConnectionTargetKindSerializer.parse(json["kind"]),
      login: json["login"],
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
