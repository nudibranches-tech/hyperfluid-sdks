// this file is @generated
import { extraProperties } from "../json.js";
import { type ConditionView, ConditionViewSerializer } from "./conditionView.js";

export interface OrgStorageView {
  bucketIndexMaxShards: number;
  /**
   * Full set of `.status.conditions` from the OrgStorage CRD, surfaced
   * to the UI so operators can see per-subsystem state
   * (CephObjectStore, OPA, organization, STS role).
   */
  conditions?: ConditionView[] | undefined;
  defaultPerBucketQuotaGb: number;
  freezeWrites: boolean;
  name: string;
  namespace: string;
  opaEndpoint?: string | null | undefined;
  organizationId?: string | null | undefined;
  ready: boolean;
  replicationSize: number;
  rgwEndpoint?: string | null | undefined;
  rgwInstances: number;
  storageNamespace?: string | null | undefined;
  storageQuotaGb: number;
}

/** Converts `OrgStorageView` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgStorageViewSerializer = {
  parse(json: any): OrgStorageView {
    return {
      ...extraProperties(json, [
        "bucket_index_max_shards",
        "conditions",
        "default_per_bucket_quota_gb",
        "freeze_writes",
        "name",
        "namespace",
        "opa_endpoint",
        "organization_id",
        "ready",
        "replication_size",
        "rgw_endpoint",
        "rgw_instances",
        "storage_namespace",
        "storage_quota_gb",
      ]),
      bucketIndexMaxShards: json["bucket_index_max_shards"],
      conditions:
        json["conditions"] != null
          ? json["conditions"].map((item: any) => ConditionViewSerializer.parse(item))
          : undefined,
      defaultPerBucketQuotaGb: json["default_per_bucket_quota_gb"],
      freezeWrites: json["freeze_writes"],
      name: json["name"],
      namespace: json["namespace"],
      opaEndpoint: json["opa_endpoint"],
      organizationId: json["organization_id"],
      ready: json["ready"],
      replicationSize: json["replication_size"],
      rgwEndpoint: json["rgw_endpoint"],
      rgwInstances: json["rgw_instances"],
      storageNamespace: json["storage_namespace"],
      storageQuotaGb: json["storage_quota_gb"],
    };
  },

  serialize(value: OrgStorageView): any {
    return {
      ...extraProperties(value, [
        "bucketIndexMaxShards",
        "conditions",
        "defaultPerBucketQuotaGb",
        "freezeWrites",
        "name",
        "namespace",
        "opaEndpoint",
        "organizationId",
        "ready",
        "replicationSize",
        "rgwEndpoint",
        "rgwInstances",
        "storageNamespace",
        "storageQuotaGb",
      ]),
      bucket_index_max_shards: value.bucketIndexMaxShards,
      conditions:
        value.conditions != null
          ? value.conditions.map((item: any) => ConditionViewSerializer.serialize(item))
          : undefined,
      default_per_bucket_quota_gb: value.defaultPerBucketQuotaGb,
      freeze_writes: value.freezeWrites,
      name: value.name,
      namespace: value.namespace,
      opa_endpoint: value.opaEndpoint,
      organization_id: value.organizationId,
      ready: value.ready,
      replication_size: value.replicationSize,
      rgw_endpoint: value.rgwEndpoint,
      rgw_instances: value.rgwInstances,
      storage_namespace: value.storageNamespace,
      storage_quota_gb: value.storageQuotaGb,
    };
  },
};
