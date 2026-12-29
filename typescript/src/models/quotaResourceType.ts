// this file is @generated
import { decodeString } from "../decode.js";

export const QuotaResourceType = {
  Harbor: "harbor",
  DataDock: "data_dock",
  Pipeline: "pipeline",
  ModelServing: "model_serving",
  User: "user",
  ApiKey: "api_key",
  ServiceAccount: "service_account",
  KafkaService: "kafka_service",
  NextflowEnvironment: "nextflow_environment",
  VirtualMachine: "virtual_machine",
  KafkaClient: "kafka_client",
  StreamConnector: "stream_connector",
  KafkaReplication: "kafka_replication",
  FlinkDeployment: "flink_deployment",
  KafkaGatewayPort: "kafka_gateway_port",
} as const;
export type QuotaResourceType =
  (typeof QuotaResourceType)[keyof typeof QuotaResourceType];

/** Converts `QuotaResourceType` values from (`parse`) and to (`serialize`) their JSON form. */
export const QuotaResourceTypeSerializer = {
  parse(json: any, path = "$"): QuotaResourceType {
    return decodeString(json, path) as QuotaResourceType;
  },

  serialize(value: QuotaResourceType | (string & {})): any {
    return value;
  },
};
