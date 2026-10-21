// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The per-org sellable feature entitlements.
 *
 * Every variant maps 1:1 onto a [`ConsoleConfigFeatureFlag`] variant — the
 * deployment-wide Helm flag stays the kill switch and the org entitlement
 * decides within it (`effective = global AND org`). Deployment-posture flags
 * (`ShowMarketing`, `ShowDemoBanner`, `VaubanPreview`) deliberately have no
 * counterpart here: they are unauthenticated-bootstrap state, not
 * entitlements.
 */
export const OrgFeature = {
  AirflowEnabled: "airflow_enabled",
  SapienceAgentEnabled: "sapience_agent_enabled",
  SapienceResourcesEnabled: "sapience_resources_enabled",
  OntologyEnabled: "ontology_enabled",
  AlertingEnabled: "alerting_enabled",
  ModelServingEnabled: "model_serving_enabled",
  CiFarmEnabled: "ci_farm_enabled",
  KafkaEnabled: "kafka_enabled",
  ScheduledQueriesEnabled: "scheduled_queries_enabled",
  ComputeDocksEnabled: "compute_docks_enabled",
  ModelCatalogEnabled: "model_catalog_enabled",
  NextflowEnabled: "nextflow_enabled",
  VirtualMachinesEnabled: "virtual_machines_enabled",
  ContainerCommandOverrideEnabled: "container_command_override_enabled",
} as const;
export type OrgFeature = (typeof OrgFeature)[keyof typeof OrgFeature] | (string & {});

/** Converts `OrgFeature` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgFeatureSerializer = {
  parse(json: any, path = "$"): OrgFeature {
    return decodeString(json, path);
  },

  serialize(value: OrgFeature): any {
    return value;
  },
};
