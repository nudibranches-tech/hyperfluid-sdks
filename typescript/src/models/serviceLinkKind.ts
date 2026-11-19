// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The kind of a service participating in a link. Constrained to the kinds the
 * ServiceLink controller knows how to resolve into a pod selector + port.
 *
 * Object storage (shared Ceph/RGW) and the Hyperfluid platform control plane
 * are deliberately NOT link kinds: both are effectively always-reachable
 * (object storage is internet-exposed; the platform is a hard runtime
 * dependency), so their egress lives unconditionally in every workload's
 * baseline policy rather than being declared per-link (ADR-0021 §6–§7).
 */
export const ServiceLinkKind = {
  Airflow: "Airflow",
  ContainerApp: "ContainerApp",
  HfKeyValueCache: "HfKeyValueCache",
  HfRabbitMq: "HfRabbitMq",
  ManagedPostgreSql: "ManagedPostgreSQL",
  Trino: "Trino",
  Kafka: "Kafka",
  Pipeline: "Pipeline",
  HfVirtualMachine: "HfVirtualMachine",
  DevWorkstation: "DevWorkstation",
} as const;
export type ServiceLinkKind = (typeof ServiceLinkKind)[keyof typeof ServiceLinkKind];

/** Converts `ServiceLinkKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const ServiceLinkKindSerializer = {
  parse(json: any, path = "$"): ServiceLinkKind {
    return decodeString(json, path) as ServiceLinkKind;
  },

  serialize(value: ServiceLinkKind | (string & {})): any {
    return value;
  },
};
