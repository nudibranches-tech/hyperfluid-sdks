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
  rgwInstances: number;
  /**
   * External HTTPS endpoint of the per-org s0 gateway — the org's only
   * path to object storage (ADR-0048 Amendment 1: s0 is mandatory). `None`
   * until the operator's first reconcile publishes it. Replaces the RGW
   * endpoint this field used to carry (`hfctl storage get`'s data source;
   * decommission PR 5e).
   */
  s3GatewayEndpoint?: string | null | undefined;
  storageNamespace?: string | null | undefined;
  storageQuotaGb: number;
}

/** Converts `OrgStorageView` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgStorageViewSerializer = {
  parse(json: any, path = "$"): OrgStorageView {
    decodeObject(json, path);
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
        "rgw_instances",
        "s3_gateway_endpoint",
        "storage_namespace",
        "storage_quota_gb",
      ]),
      bucketIndexMaxShards: decodeInteger(
        json["bucket_index_max_shards"],
        path,
        "bucket_index_max_shards"
      ),
      conditions:
        json["conditions"] != null
          ? decodeList(
              json["conditions"],
              path,
              "conditions",
              (item: any, p: string, i: number) =>
                ConditionViewSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      defaultPerBucketQuotaGb: decodeInteger(
        json["default_per_bucket_quota_gb"],
        path,
        "default_per_bucket_quota_gb"
      ),
      freezeWrites: decodeBoolean(json["freeze_writes"], path, "freeze_writes"),
      name: decodeString(json["name"], path, "name"),
      namespace: decodeString(json["namespace"], path, "namespace"),
      opaEndpoint:
        json["opa_endpoint"] != null
          ? decodeString(json["opa_endpoint"], path, "opa_endpoint")
          : json["opa_endpoint"],
      organizationId:
        json["organization_id"] != null
          ? decodeString(json["organization_id"], path, "organization_id")
          : json["organization_id"],
      ready: decodeBoolean(json["ready"], path, "ready"),
      replicationSize: decodeInteger(json["replication_size"], path, "replication_size"),
      rgwInstances: decodeInteger(json["rgw_instances"], path, "rgw_instances"),
      s3GatewayEndpoint:
        json["s3_gateway_endpoint"] != null
          ? decodeString(json["s3_gateway_endpoint"], path, "s3_gateway_endpoint")
          : json["s3_gateway_endpoint"],
      storageNamespace:
        json["storage_namespace"] != null
          ? decodeString(json["storage_namespace"], path, "storage_namespace")
          : json["storage_namespace"],
      storageQuotaGb: decodeInteger(json["storage_quota_gb"], path, "storage_quota_gb"),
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
        "rgwInstances",
        "s3GatewayEndpoint",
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
      rgw_instances: value.rgwInstances,
      s3_gateway_endpoint: value.s3GatewayEndpoint,
      storage_namespace: value.storageNamespace,
      storage_quota_gb: value.storageQuotaGb,
    };
  },
};
