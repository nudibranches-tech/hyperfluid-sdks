// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for a Red Team repository registration (ADR-0066). The actor
 * is the enclosing request's `oauth_id`; ids and the tracked ref only.
 */
export interface RedTeamRepositoryRegisteredLog {
  /** The registrant attested the organization is authorised to audit it. */
  attested: boolean;
  harborId: string;
  repositoryId: string;
  /**
   * The organization SCM secret registered with it; absent for an
   * anonymous public clone.
   */
  scmSecretId?: string | null | undefined;
  trackedRef: string;
}

/** Converts `RedTeamRepositoryRegisteredLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamRepositoryRegisteredLogSerializer = {
  parse(json: any, path = "$"): RedTeamRepositoryRegisteredLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "attested",
        "harbor_id",
        "repository_id",
        "scm_secret_id",
        "tracked_ref",
      ]),
      attested: decodeBoolean(json["attested"], path, "attested"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      repositoryId: decodeString(json["repository_id"], path, "repository_id"),
      scmSecretId:
        json["scm_secret_id"] != null
          ? decodeString(json["scm_secret_id"], path, "scm_secret_id")
          : json["scm_secret_id"],
      trackedRef: decodeString(json["tracked_ref"], path, "tracked_ref"),
    };
  },

  serialize(value: RedTeamRepositoryRegisteredLog): any {
    return {
      ...extraProperties(value, [
        "attested",
        "harborId",
        "repositoryId",
        "scmSecretId",
        "trackedRef",
      ]),
      attested: value.attested,
      harbor_id: value.harborId,
      repository_id: value.repositoryId,
      scm_secret_id: value.scmSecretId,
      tracked_ref: value.trackedRef,
    };
  },
};
