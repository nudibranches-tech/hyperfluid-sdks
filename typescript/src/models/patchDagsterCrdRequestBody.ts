// this file is @generated
import { extraProperties } from "../json.js";
import { type NodeTier, NodeTierSerializer } from "./nodeTier.js";

export interface PatchDagsterCrdRequestBody {
  /** Image of the user-code (code location) gRPC server. */
  codeLocationImage?: string | null | undefined;
  /** Optional description (DB-only, not stored in the CRD). */
  description?: string | null | undefined;
  nodeTier?: NodeTier | null | undefined;
  /** Sleep mode: scale webserver + daemon to 0. */
  sleepMode?: boolean | null | undefined;
  /** User-defined tags (DB-only, not stored in the CRD). */
  tags?: string[] | null | undefined;
  /** Number of Dagster webserver replicas (0-10). */
  webserverReplicas?: number | null | undefined;
}

/** Converts `PatchDagsterCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchDagsterCrdRequestBodySerializer = {
  parse(json: any): PatchDagsterCrdRequestBody {
    return {
      ...extraProperties(json, [
        "code_location_image",
        "description",
        "node_tier",
        "sleep_mode",
        "tags",
        "webserver_replicas",
      ]),
      codeLocationImage: json["code_location_image"],
      description: json["description"],
      nodeTier:
        json["node_tier"] != null
          ? NodeTierSerializer.parse(json["node_tier"])
          : json["node_tier"],
      sleepMode: json["sleep_mode"],
      tags: json["tags"],
      webserverReplicas: json["webserver_replicas"],
    };
  },

  serialize(value: PatchDagsterCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "codeLocationImage",
        "description",
        "nodeTier",
        "sleepMode",
        "tags",
        "webserverReplicas",
      ]),
      code_location_image: value.codeLocationImage,
      description: value.description,
      node_tier:
        value.nodeTier != null
          ? NodeTierSerializer.serialize(value.nodeTier)
          : value.nodeTier,
      sleep_mode: value.sleepMode,
      tags: value.tags,
      webserver_replicas: value.webserverReplicas,
    };
  },
};
