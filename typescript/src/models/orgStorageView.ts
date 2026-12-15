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
import { type StorageCheck, StorageCheckSerializer } from "./storageCheck.js";

export interface OrgStorageView {
  /**
   * The parts of the storage and whether each works; `ready` with a failing
   * check is degraded storage.
   */
  checks?: StorageCheck[] | undefined;
  defaultPerBucketQuotaGb: number;
  freezeWrites: boolean;
  name: string;
  namespace: string;
  organizationId?: string | null | undefined;
  ready: boolean;
  rgwInstances: number;
  /**
   * External HTTPS endpoint of the per-org s0 gateway — the org's only
   * path to object storage (ADR-0048 Amendment 1: s0 is mandatory). `None`
   * until the operator's first reconcile publishes it. Replaces the RGW
   * endpoint this field used to carry (`hfctl storage get`'s data source;
   * decommission PR 5e).
   */
  s3GatewayEndpoint?: string | null | undefined;
  storageQuotaGb: number;
}

/** Converts `OrgStorageView` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgStorageViewSerializer = {
  parse(json: any, path = "$"): OrgStorageView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "checks",
        "default_per_bucket_quota_gb",
        "freeze_writes",
        "name",
        "namespace",
        "organization_id",
        "ready",
        "rgw_instances",
        "s3_gateway_endpoint",
        "storage_quota_gb",
      ]),
      checks:
        json["checks"] != null
          ? decodeList(
              json["checks"],
              path,
              "checks",
              (item: any, p: string, i: number) =>
                StorageCheckSerializer.parse(item, decodePath(p, i))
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
      organizationId:
        json["organization_id"] != null
          ? decodeString(json["organization_id"], path, "organization_id")
          : json["organization_id"],
      ready: decodeBoolean(json["ready"], path, "ready"),
      rgwInstances: decodeInteger(json["rgw_instances"], path, "rgw_instances"),
      s3GatewayEndpoint:
        json["s3_gateway_endpoint"] != null
          ? decodeString(json["s3_gateway_endpoint"], path, "s3_gateway_endpoint")
          : json["s3_gateway_endpoint"],
      storageQuotaGb: decodeInteger(json["storage_quota_gb"], path, "storage_quota_gb"),
    };
  },

  serialize(value: OrgStorageView): any {
    return {
      ...extraProperties(value, [
        "checks",
        "defaultPerBucketQuotaGb",
        "freezeWrites",
        "name",
        "namespace",
        "organizationId",
        "ready",
        "rgwInstances",
        "s3GatewayEndpoint",
        "storageQuotaGb",
      ]),
      checks:
        value.checks != null
          ? value.checks.map((item: any) => StorageCheckSerializer.serialize(item))
          : undefined,
      default_per_bucket_quota_gb: value.defaultPerBucketQuotaGb,
      freeze_writes: value.freezeWrites,
      name: value.name,
      namespace: value.namespace,
      organization_id: value.organizationId,
      ready: value.ready,
      rgw_instances: value.rgwInstances,
      s3_gateway_endpoint: value.s3GatewayEndpoint,
      storage_quota_gb: value.storageQuotaGb,
    };
  },
};
