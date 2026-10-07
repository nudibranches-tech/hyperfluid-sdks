// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import {
  type RuntimeAlertPriority,
  RuntimeAlertPrioritySerializer,
} from "./runtimeAlertPriority.js";
/**
 * One Falco detection, after redaction, dedup and attribution — the shape
 * actually persisted. Fields Falco's `output_fields` may omit (rule
 * dependent — see falcosidekick's own docs) are `Option`; forcing them
 * non-optional would make ingestion brittle to Falco's own rule authoring.
 */
export interface RuntimeSecurityAlertLog {
  containerId?: string | null | undefined;
  containerImage?: string | null | undefined;
  falcoUuid?: string | null | undefined;
  firstSeen: Date;
  harborId?: string | null | undefined;
  /**
   * `true` when the namespace resolver (D3) placed this alert in a
   * platform namespace rather than a tenant one — distinct from
   * unattributed (no organization AND `is_platform_namespace == false`).
   */
  isPlatformNamespace: boolean;
  lastSeen: Date;
  namespace?: string | null | undefined;
  node: string;
  /** Repeats collapsed by the ingestion dedup window (D4). `1` when unique. */
  occurrences: number;
  /** Falco's rendered message, **after the D4 scrubber** — never verbatim. */
  output: string;
  pod?: string | null | undefined;
  priority: RuntimeAlertPriority;
  process?: string | null | undefined;
  /**
   * Scrubbed and length-capped before storage — see
   * `runtime_security::redact`. Never verbatim.
   */
  processCmdline?: string | null | undefined;
  rule: string;
  /** `"syscall"` today; `"k8s_audit"` once that plugin lands (phase 2). */
  source: string;
  tags: string[];
}

/** Converts `RuntimeSecurityAlertLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const RuntimeSecurityAlertLogSerializer = {
  parse(json: any): RuntimeSecurityAlertLog {
    return {
      ...extraProperties(json, [
        "container_id",
        "container_image",
        "falco_uuid",
        "first_seen",
        "harbor_id",
        "is_platform_namespace",
        "last_seen",
        "namespace",
        "node",
        "occurrences",
        "output",
        "pod",
        "priority",
        "process",
        "process_cmdline",
        "rule",
        "source",
        "tags",
      ]),
      containerId: json["container_id"],
      containerImage: json["container_image"],
      falcoUuid: json["falco_uuid"],
      firstSeen: parseDateTime(json["first_seen"]),
      harborId: json["harbor_id"],
      isPlatformNamespace: json["is_platform_namespace"],
      lastSeen: parseDateTime(json["last_seen"]),
      namespace: json["namespace"],
      node: json["node"],
      occurrences: json["occurrences"],
      output: json["output"],
      pod: json["pod"],
      priority: RuntimeAlertPrioritySerializer.parse(json["priority"]),
      process: json["process"],
      processCmdline: json["process_cmdline"],
      rule: json["rule"],
      source: json["source"],
      tags: json["tags"],
    };
  },

  serialize(value: RuntimeSecurityAlertLog): any {
    return {
      ...extraProperties(value, [
        "containerId",
        "containerImage",
        "falcoUuid",
        "firstSeen",
        "harborId",
        "isPlatformNamespace",
        "lastSeen",
        "namespace",
        "node",
        "occurrences",
        "output",
        "pod",
        "priority",
        "process",
        "processCmdline",
        "rule",
        "source",
        "tags",
      ]),
      container_id: value.containerId,
      container_image: value.containerImage,
      falco_uuid: value.falcoUuid,
      first_seen: value.firstSeen,
      harbor_id: value.harborId,
      is_platform_namespace: value.isPlatformNamespace,
      last_seen: value.lastSeen,
      namespace: value.namespace,
      node: value.node,
      occurrences: value.occurrences,
      output: value.output,
      pod: value.pod,
      priority: RuntimeAlertPrioritySerializer.serialize(value.priority),
      process: value.process,
      process_cmdline: value.processCmdline,
      rule: value.rule,
      source: value.source,
      tags: value.tags,
    };
  },
};
