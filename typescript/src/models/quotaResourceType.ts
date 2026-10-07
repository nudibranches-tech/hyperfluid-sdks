// this file is @generated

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
} as const;
export type QuotaResourceType =
  | (typeof QuotaResourceType)[keyof typeof QuotaResourceType]
  | (string & {});

/** Converts `QuotaResourceType` values from (`parse`) and to (`serialize`) their JSON form. */
export const QuotaResourceTypeSerializer = {
  parse(json: any): QuotaResourceType {
    return json;
  },

  serialize(value: QuotaResourceType): any {
    return value;
  },
};
