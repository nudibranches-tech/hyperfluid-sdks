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
} as const;
export type QuotaResourceType =
  | (typeof QuotaResourceType)[keyof typeof QuotaResourceType]
  | (string & {});

/** Converts `QuotaResourceType` values from (`parse`) and to (`serialize`) their JSON form. */
export const QuotaResourceTypeSerializer = {
  parse(json: any, path = "$"): QuotaResourceType {
    return decodeString(json, path);
  },

  serialize(value: QuotaResourceType): any {
    return value;
  },
};
