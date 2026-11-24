// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type RedTeamScmProvider,
  RedTeamScmProviderSerializer,
} from "./redTeamScmProvider.js";

export interface RedTeamRepositoryResponse {
  /** The run in flight on this repository, if any (one at a time, D7). */
  activeRunId?: string | null | undefined;
  attestedAt: Date;
  attestedBy: string;
  createdAt: Date;
  harborId: string;
  id: string;
  organizationId: string;
  provider: RedTeamScmProvider | (string & {});
  scmSecretId?: string | null | undefined;
  trackedRef: string;
  url: string;
}

/** Converts `RedTeamRepositoryResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamRepositoryResponseSerializer = {
  parse(json: any, path = "$"): RedTeamRepositoryResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "active_run_id",
        "attested_at",
        "attested_by",
        "created_at",
        "harbor_id",
        "id",
        "organization_id",
        "provider",
        "scm_secret_id",
        "tracked_ref",
        "url",
      ]),
      activeRunId:
        json["active_run_id"] != null
          ? decodeString(json["active_run_id"], path, "active_run_id")
          : json["active_run_id"],
      attestedAt: decodeDateTime(json["attested_at"], path, "attested_at"),
      attestedBy: decodeString(json["attested_by"], path, "attested_by"),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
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

  serialize(value: RedTeamRepositoryResponse): any {
    return {
      ...extraProperties(value, [
        "activeRunId",
        "attestedAt",
        "attestedBy",
        "createdAt",
        "harborId",
        "id",
        "organizationId",
        "provider",
        "scmSecretId",
        "trackedRef",
        "url",
      ]),
      active_run_id: value.activeRunId,
      attested_at: value.attestedAt,
      attested_by: value.attestedBy,
      created_at: value.createdAt,
      harbor_id: value.harborId,
      id: value.id,
      organization_id: value.organizationId,
      provider: RedTeamScmProviderSerializer.serialize(value.provider),
      scm_secret_id: value.scmSecretId,
      tracked_ref: value.trackedRef,
      url: value.url,
    };
  },
};
