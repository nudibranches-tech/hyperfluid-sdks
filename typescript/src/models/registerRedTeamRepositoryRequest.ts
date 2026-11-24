// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type RedTeamScmProvider,
  RedTeamScmProviderSerializer,
} from "./redTeamScmProvider.js";
/** `POST /repositories`: register a repository with its tracked branch. */
export interface RegisterRedTeamRepositoryRequest {
  /**
   * The registrant attests the organization is authorised to audit this
   * repository. Must be `true`; recorded in the audit log.
   */
  attestation: boolean;
  provider: RedTeamScmProvider;
  /**
   * An organization-scoped `scm_credential` secret that reads the
   * repository. Required unless the `red_team_public_repositories` rule
   * allows an anonymous clone; always required on the in-cluster forge.
   */
  scmSecretId?: string | null | undefined;
  /** The branch whose runs build the environment's findings (D9). */
  trackedRef: string;
  /**
   * The clone URL: `https://…` with no userinfo, query or fragment
   * (`http://` only for the in-cluster forge).
   */
  url: string;
}

/** Converts `RegisterRedTeamRepositoryRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const RegisterRedTeamRepositoryRequestSerializer = {
  parse(json: any, path = "$"): RegisterRedTeamRepositoryRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "attestation",
        "provider",
        "scm_secret_id",
        "tracked_ref",
        "url",
      ]),
      attestation: decodeBoolean(json["attestation"], path, "attestation"),
      provider: RedTeamScmProviderSerializer.parse(
        json["provider"],
        decodePath(path, "provider")
      ),
      scmSecretId:
        json["scm_secret_id"] != null
          ? decodeString(json["scm_secret_id"], path, "scm_secret_id")
          : json["scm_secret_id"],
      trackedRef: decodeString(json["tracked_ref"], path, "tracked_ref"),
      url: decodeString(json["url"], path, "url"),
    };
  },

  serialize(value: RegisterRedTeamRepositoryRequest): any {
    return {
      ...extraProperties(value, [
        "attestation",
        "provider",
        "scmSecretId",
        "trackedRef",
        "url",
      ]),
      attestation: value.attestation,
      provider: RedTeamScmProviderSerializer.serialize(value.provider),
      scm_secret_id: value.scmSecretId,
      tracked_ref: value.trackedRef,
      url: value.url,
    };
  },
};
