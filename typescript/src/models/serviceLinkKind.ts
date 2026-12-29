// this file is @generated
import { decodeString } from "../decode.js";
/** The kind of a service participating in a link. */
export const ServiceLinkKind = {
  /**
   * An Airflow environment's task and selected component pods — **consumer
   * only**.
   */
  Airflow: "Airflow",
  /**
   * A CaaS workload — consumer or target (target port comes from the
   * target ContainerApp's `spec.network.port`).
   */
  ContainerApp: "ContainerApp",
  /** A managed Valkey/Redis cache (`:6379`). */
  HfKeyValueCache: "HfKeyValueCache",
  /** A managed RabbitMQ broker (`:5672`, AMQP). */
  HfRabbitMq: "HfRabbitMq",
  /** A managed PostgreSQL database (`:5432`). */
  ManagedPostgreSql: "ManagedPostgreSQL",
  /** A Trino coordinator for a named DataDock instance (`:8443`, HTTPS). */
  Trino: "Trino",
  /**
   * A managed Kafka cluster, by the name of its KafkaHFService (`:9092`, the in-cluster
   * plaintext listener).
   */
  Kafka: "Kafka",
  /**
   * A harbor-scoped Pipeline — **consumer only**. A pipeline initiates connections (to Trino,
   * ModelServing, object storage, …); nothing ever connects to a pipeline over the network, so
   * it can never be a link target. A link naming `Pipeline` as its target is refused.
   */
  Pipeline: "Pipeline",
  /**
   * A virtual machine (`HfVirtualMachine`), consumer or target. As a target it opens only the
   * ports the VM declares in `spec.network.ports`, named by `targetPortNames` or `targetPorts`;
   * the link never opens a port the VM does not currently declare.
   */
  HfVirtualMachine: "HfVirtualMachine",
  /**
   * A personal dev workstation — **consumer only**. Nothing ever connects
   * into a workstation over the network, so a link naming one as its target is refused.
   */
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
