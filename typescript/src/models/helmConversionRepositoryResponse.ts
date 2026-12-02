// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type RedTeamScmProvider,
  RedTeamScmProviderSerializer,
} from "./redTeamScmProvider.js";

export interface HelmConversionRepositoryResponse {
  /** A run in flight on this repository, if any. */
  activeRunId?: string | null | undefined;
  /**
   * The customer's consent to pull requests, on top of the organization's
   * `helm_conversion_pull_requests` rule.
   */
  allowPullRequests: boolean;
  attestedAt: Date;
  attestedBy: string;
  cloneSecretId: string;
  createdAt: Date;
  defaultRef: string;
  harborId: string;
  id: string;
  organizationId: string;
  provider: RedTeamScmProvider | (string & {});
  pullRequestsConsentedAt?: Date | null | undefined;
  pullRequestsConsentedBy?: string | null | undefined;
  /**
   * `verified`: the forge said the write token reaches this repository
   * only. `unverified`: the forge could not say.
   */
  tokenScope?: string | null | undefined;
  url: string;
  writeSecretId?: string | null | undefined;
}

/** Converts `HelmConversionRepositoryResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionRepositoryResponseSerializer = {
  parse(json: any, path = "$"): HelmConversionRepositoryResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "active_run_id",
        "allow_pull_requests",
        "attested_at",
        "attested_by",
        "clone_secret_id",
        "created_at",
        "default_ref",
        "harbor_id",
        "id",
        "organization_id",
        "provider",
        "pull_requests_consented_at",
        "pull_requests_consented_by",
        "token_scope",
        "url",
        "write_secret_id",
      ]),
      activeRunId:
        json["active_run_id"] != null
          ? decodeString(json["active_run_id"], path, "active_run_id")
          : json["active_run_id"],
      allowPullRequests: decodeBoolean(
        json["allow_pull_requests"],
        path,
        "allow_pull_requests"
      ),
      attestedAt: decodeDateTime(json["attested_at"], path, "attested_at"),
      attestedBy: decodeString(json["attested_by"], path, "attested_by"),
      cloneSecretId: decodeString(json["clone_secret_id"], path, "clone_secret_id"),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      defaultRef: decodeString(json["default_ref"], path, "default_ref"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      provider: RedTeamScmProviderSerializer.parse(
        json["provider"],
        decodePath(path, "provider")
      ),
      pullRequestsConsentedAt:
        json["pull_requests_consented_at"] != null
          ? decodeDateTime(
              json["pull_requests_consented_at"],
              path,
              "pull_requests_consented_at"
            )
          : json["pull_requests_consented_at"],
      pullRequestsConsentedBy:
        json["pull_requests_consented_by"] != null
          ? decodeString(
              json["pull_requests_consented_by"],
              path,
              "pull_requests_consented_by"
            )
          : json["pull_requests_consented_by"],
      tokenScope:
        json["token_scope"] != null
          ? decodeString(json["token_scope"], path, "token_scope")
          : json["token_scope"],
      url: decodeString(json["url"], path, "url"),
      writeSecretId:
        json["write_secret_id"] != null
          ? decodeString(json["write_secret_id"], path, "write_secret_id")
          : json["write_secret_id"],
    };
  },

  serialize(value: HelmConversionRepositoryResponse): any {
    return {
      ...extraProperties(value, [
        "activeRunId",
        "allowPullRequests",
        "attestedAt",
        "attestedBy",
        "cloneSecretId",
        "createdAt",
        "defaultRef",
        "harborId",
        "id",
        "organizationId",
        "provider",
        "pullRequestsConsentedAt",
        "pullRequestsConsentedBy",
        "tokenScope",
        "url",
        "writeSecretId",
      ]),
      active_run_id: value.activeRunId,
      allow_pull_requests: value.allowPullRequests,
      attested_at: value.attestedAt,
      attested_by: value.attestedBy,
      clone_secret_id: value.cloneSecretId,
      created_at: value.createdAt,
      default_ref: value.defaultRef,
      harbor_id: value.harborId,
      id: value.id,
      organization_id: value.organizationId,
      provider: RedTeamScmProviderSerializer.serialize(value.provider),
      pull_requests_consented_at: value.pullRequestsConsentedAt,
      pull_requests_consented_by: value.pullRequestsConsentedBy,
      token_scope: value.tokenScope,
      url: value.url,
      write_secret_id: value.writeSecretId,
    };
  },
};
