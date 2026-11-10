// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  /**
   * Every container of this workload is platform machinery (the per-org
   * OPA, the DataDock's Trino, Strimzi's entity operator…). Only ever
   * `true` in a cockpit ([`Audience::Platform`]) response — an
   * organization never sees such a workload at all.
   */
  internal: boolean;
  kind: WorkloadKind | (string & {});
  lastTerminationReason?: string | null | undefined;
  name: string;
  namespace: string;
  organizationId?: string | null | undefined;
  restartCount: number;
  riskTier: number;
  scanState: ScanState | (string & {});
  severityMax?: string | null | undefined;
}

/** Converts `WorkloadRow` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkloadRowSerializer = {
  parse(json: any, path = "$"): WorkloadRow {
    decodeObject(json, path);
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
        "internal",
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
      containers: decodeInteger(json["containers"], path, "containers"),
      counts: VulnerabilityCountsSerializer.parse(
        json["counts"],
        decodePath(path, "counts")
      ),
      egressPolicy: decodeBoolean(json["egress_policy"], path, "egress_policy"),
      exposed: decodeBoolean(json["exposed"], path, "exposed"),
      exposureHosts: decodeList(
        json["exposure_hosts"],
        path,
        "exposure_hosts",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      fixable: FixableCountsSerializer.parse(
        json["fixable"],
        decodePath(path, "fixable")
      ),
      harborId:
        json["harbor_id"] != null
          ? decodeString(json["harbor_id"], path, "harbor_id")
          : json["harbor_id"],
      harborSlug:
        json["harbor_slug"] != null
          ? decodeString(json["harbor_slug"], path, "harbor_slug")
          : json["harbor_slug"],
      images: decodeList(
        json["images"],
        path,
        "images",
        (item: any, p: string, i: number) =>
          ImageRefSerializer.parse(item, decodePath(p, i))
      ),
      ingressPolicy: decodeBoolean(json["ingress_policy"], path, "ingress_policy"),
      internal: decodeBoolean(json["internal"], path, "internal"),
      kind: WorkloadKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      lastTerminationReason:
        json["last_termination_reason"] != null
          ? decodeString(json["last_termination_reason"], path, "last_termination_reason")
          : json["last_termination_reason"],
      name: decodeString(json["name"], path, "name"),
      namespace: decodeString(json["namespace"], path, "namespace"),
      organizationId:
        json["organization_id"] != null
          ? decodeString(json["organization_id"], path, "organization_id")
          : json["organization_id"],
      restartCount: decodeInteger(json["restart_count"], path, "restart_count"),
      riskTier: decodeInteger(json["risk_tier"], path, "risk_tier"),
      scanState: ScanStateSerializer.parse(
        json["scan_state"],
        decodePath(path, "scan_state")
      ),
      severityMax:
        json["severity_max"] != null
          ? decodeString(json["severity_max"], path, "severity_max")
          : json["severity_max"],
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
        "internal",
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
      internal: value.internal,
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
