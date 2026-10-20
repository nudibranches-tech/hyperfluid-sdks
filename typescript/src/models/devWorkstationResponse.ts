// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type DevWorkstationStatusResponse,
  DevWorkstationStatusResponseSerializer,
} from "./devWorkstationStatusResponse.js";
import {
  type WorkstationRepositoryResponse,
  WorkstationRepositoryResponseSerializer,
} from "./workstationRepositoryResponse.js";

export interface DevWorkstationResponse {
  createdAt: Date;
  harborId: string;
  id: string;
  /**
   * Inference provider from the live CR (`sapience` | `openrouter` |
   * `claude`). Populated on the detail GET only (the CR read is per-resource);
   * `null` in list responses. Drives provider-dependent UI such as the
   * Agents tab surface (opencode chat vs Claude Code terminals).
   */
  inferenceProvider?: string | null | undefined;
  name: string;
  organizationId: string;
  ownerUserId: string;
  /**
   * Dev-server ports this workstation *declares* for preview
   * (`spec.preview.ports`; empty by default — nothing is declared unless a
   * template pins it). It is the picker's fallback while the live call is in
   * flight, not the allowed set: the live set — declared plus whatever is
   * actually listening — comes from `GET /api/dev/workstations/{id}/ports`.
   */
  previewPorts: number[];
  repoRef: string;
  /**
   * Primary repository. Kept as a flat field for existing clients; it is
   * always `repositories[0]`.
   */
  repoUrl: string;
  /** Every repository the workstation clones, primary first. */
  repositories: WorkstationRepositoryResponse[];
  /**
   * Secret reference used to browse repositories with the workstation's
   * SCM credential. The credential value is never exposed.
   */
  scmSecretId?: string | null | undefined;
  status: DevWorkstationStatusResponse;
}

/** Converts `DevWorkstationResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DevWorkstationResponseSerializer = {
  parse(json: any, path = "$"): DevWorkstationResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "harbor_id",
        "id",
        "inference_provider",
        "name",
        "organization_id",
        "owner_user_id",
        "preview_ports",
        "repo_ref",
        "repo_url",
        "repositories",
        "scm_secret_id",
        "status",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      inferenceProvider:
        json["inference_provider"] != null
          ? decodeString(json["inference_provider"], path, "inference_provider")
          : json["inference_provider"],
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      ownerUserId: decodeString(json["owner_user_id"], path, "owner_user_id"),
      previewPorts: decodeList(
        json["preview_ports"],
        path,
        "preview_ports",
        (item: any, p: string, i: number) => decodeInteger(item, p, i)
      ),
      repoRef: decodeString(json["repo_ref"], path, "repo_ref"),
      repoUrl: decodeString(json["repo_url"], path, "repo_url"),
      repositories: decodeList(
        json["repositories"],
        path,
        "repositories",
        (item: any, p: string, i: number) =>
          WorkstationRepositoryResponseSerializer.parse(item, decodePath(p, i))
      ),
      scmSecretId:
        json["scm_secret_id"] != null
          ? decodeString(json["scm_secret_id"], path, "scm_secret_id")
          : json["scm_secret_id"],
      status: DevWorkstationStatusResponseSerializer.parse(
        json["status"],
        decodePath(path, "status")
      ),
    };
  },

  serialize(value: DevWorkstationResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "harborId",
        "id",
        "inferenceProvider",
        "name",
        "organizationId",
        "ownerUserId",
        "previewPorts",
        "repoRef",
        "repoUrl",
        "repositories",
        "scmSecretId",
        "status",
      ]),
      created_at: value.createdAt,
      harbor_id: value.harborId,
      id: value.id,
      inference_provider: value.inferenceProvider,
      name: value.name,
      organization_id: value.organizationId,
      owner_user_id: value.ownerUserId,
      preview_ports: value.previewPorts,
      repo_ref: value.repoRef,
      repo_url: value.repoUrl,
      repositories: value.repositories.map((item: any) =>
        WorkstationRepositoryResponseSerializer.serialize(item)
      ),
      scm_secret_id: value.scmSecretId,
      status: DevWorkstationStatusResponseSerializer.serialize(value.status),
    };
  },
};
