// this file is @generated
import { extraProperties } from "../json.js";
import { type NodeTier, NodeTierSerializer } from "./nodeTier.js";

export interface CreateDagsterCrdRequestBody {
  /**
   * Image of the user-code (code location) gRPC server. When omitted, the
   * operator-default image is used.
   */
  codeLocationImage?: string | null | undefined;
  /** Name of an existing object-storage bucket for Dagster compute logs. */
  computeLogBucket?: string | null | undefined;
  /** Optional description (DB-only, not stored in the CRD). */
  description?: string | null | undefined;
  /** Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen. */
  name: string;
  nodeTier?: NodeTier | undefined;
  /**
   * Name of an existing `ManagedPostgreSQL` (in the Harbor namespace) to host
   * Dagster's run/event/schedule storage. When omitted, the operator
   * provisions a dedicated `ManagedPostgreSQL`.
   */
  postgresRef?: string | null | undefined;
  /** Sleep mode: scale webserver + daemon to 0 (schedules stop firing). */
  sleepMode?: boolean | undefined;
  /** User-defined tags (DB-only, not stored in the CRD). */
  tags?: string[] | undefined;
  /** Number of Dagster webserver replicas (0-10). */
  webserverReplicas?: number | undefined;
}

/** Converts `CreateDagsterCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateDagsterCrdRequestBodySerializer = {
  parse(json: any): CreateDagsterCrdRequestBody {
    return {
      ...extraProperties(json, [
        "code_location_image",
        "compute_log_bucket",
        "description",
        "name",
        "node_tier",
        "postgres_ref",
        "sleep_mode",
        "tags",
        "webserver_replicas",
      ]),
      codeLocationImage: json["code_location_image"],
      computeLogBucket: json["compute_log_bucket"],
      description: json["description"],
      name: json["name"],
      nodeTier:
        json["node_tier"] != null
          ? NodeTierSerializer.parse(json["node_tier"])
          : undefined,
      postgresRef: json["postgres_ref"],
      sleepMode: json["sleep_mode"],
      tags: json["tags"],
      webserverReplicas: json["webserver_replicas"],
    };
  },

  serialize(value: CreateDagsterCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "codeLocationImage",
        "computeLogBucket",
        "description",
        "name",
        "nodeTier",
        "postgresRef",
        "sleepMode",
        "tags",
        "webserverReplicas",
      ]),
      code_location_image: value.codeLocationImage,
      compute_log_bucket: value.computeLogBucket,
      description: value.description,
      name: value.name,
      node_tier:
        value.nodeTier != null ? NodeTierSerializer.serialize(value.nodeTier) : undefined,
      postgres_ref: value.postgresRef,
      sleep_mode: value.sleepMode,
      tags: value.tags,
      webserver_replicas: value.webserverReplicas,
    };
  },
};
