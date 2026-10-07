// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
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
  parse(json: any): DevWorkstationResponse {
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
      createdAt: parseDateTime(json["created_at"]),
      harborId: json["harbor_id"],
      id: json["id"],
      inferenceProvider: json["inference_provider"],
      name: json["name"],
      organizationId: json["organization_id"],
      ownerUserId: json["owner_user_id"],
      previewPorts: json["preview_ports"],
      repoRef: json["repo_ref"],
      repoUrl: json["repo_url"],
      repositories: json["repositories"].map((item: any) =>
        WorkstationRepositoryResponseSerializer.parse(item)
      ),
      scmSecretId: json["scm_secret_id"],
      status: DevWorkstationStatusResponseSerializer.parse(json["status"]),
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
