// this file is @generated
import { extraProperties } from "../json.js";
import { type FixableCounts, FixableCountsSerializer } from "./fixableCounts.js";
import { type ImageRef, ImageRefSerializer } from "./imageRef.js";
import { type ScanState, ScanStateSerializer } from "./scanState.js";
import {
  type VulnerabilityCounts,
  VulnerabilityCountsSerializer,
} from "./vulnerabilityCounts.js";
import { type WorkloadKind, WorkloadKindSerializer } from "./workloadKind.js";
/**
 * One workload row — containers of a `(namespace, kind, name)` group rolled
 * up to the images they run and the worst-case posture across them.
 */
export interface WorkloadRow {
  containers: number;
  counts: VulnerabilityCounts;
  egressPolicy: boolean;
  exposed: boolean;
  exposureHosts: string[];
  fixable: FixableCounts;
  harborId?: string | null | undefined;
  harborSlug?: string | null | undefined;
  images: ImageRef[];
  ingressPolicy: boolean;
  kind: WorkloadKind;
  lastTerminationReason?: string | null | undefined;
  name: string;
  namespace: string;
  organizationId?: string | null | undefined;
  restartCount: number;
  riskTier: number;
  scanState: ScanState;
  severityMax?: string | null | undefined;
}

/** Converts `WorkloadRow` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkloadRowSerializer = {
  parse(json: any): WorkloadRow {
    return {
      ...extraProperties(json, [
        "containers",
        "counts",
        "egress_policy",
        "exposed",
        "exposure_hosts",
        "fixable",
        "harbor_id",
        "harbor_slug",
        "images",
        "ingress_policy",
        "kind",
        "last_termination_reason",
        "name",
        "namespace",
        "organization_id",
        "restart_count",
        "risk_tier",
        "scan_state",
        "severity_max",
      ]),
      containers: json["containers"],
      counts: VulnerabilityCountsSerializer.parse(json["counts"]),
      egressPolicy: json["egress_policy"],
      exposed: json["exposed"],
      exposureHosts: json["exposure_hosts"],
      fixable: FixableCountsSerializer.parse(json["fixable"]),
      harborId: json["harbor_id"],
      harborSlug: json["harbor_slug"],
      images: json["images"].map((item: any) => ImageRefSerializer.parse(item)),
      ingressPolicy: json["ingress_policy"],
      kind: WorkloadKindSerializer.parse(json["kind"]),
      lastTerminationReason: json["last_termination_reason"],
      name: json["name"],
      namespace: json["namespace"],
      organizationId: json["organization_id"],
      restartCount: json["restart_count"],
      riskTier: json["risk_tier"],
      scanState: ScanStateSerializer.parse(json["scan_state"]),
      severityMax: json["severity_max"],
    };
  },

  serialize(value: WorkloadRow): any {
    return {
      ...extraProperties(value, [
        "containers",
        "counts",
        "egressPolicy",
        "exposed",
        "exposureHosts",
        "fixable",
        "harborId",
        "harborSlug",
        "images",
        "ingressPolicy",
        "kind",
        "lastTerminationReason",
        "name",
        "namespace",
        "organizationId",
        "restartCount",
        "riskTier",
        "scanState",
        "severityMax",
      ]),
      containers: value.containers,
      counts: VulnerabilityCountsSerializer.serialize(value.counts),
      egress_policy: value.egressPolicy,
      exposed: value.exposed,
      exposure_hosts: value.exposureHosts,
      fixable: FixableCountsSerializer.serialize(value.fixable),
      harbor_id: value.harborId,
      harbor_slug: value.harborSlug,
      images: value.images.map((item: any) => ImageRefSerializer.serialize(item)),
      ingress_policy: value.ingressPolicy,
      kind: WorkloadKindSerializer.serialize(value.kind),
      last_termination_reason: value.lastTerminationReason,
      name: value.name,
      namespace: value.namespace,
      organization_id: value.organizationId,
      restart_count: value.restartCount,
      risk_tier: value.riskTier,
      scan_state: ScanStateSerializer.serialize(value.scanState),
      severity_max: value.severityMax,
    };
  },
};
