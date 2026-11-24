// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type BackendDriver, BackendDriverSerializer } from "./backendDriver.js";
import {
  type ZoneBucketOptions,
  ZoneBucketOptionsSerializer,
} from "./zoneBucketOptions.js";
/** A `cephZones` catalog entry joined with whether the org has enabled it. */
export interface StorageZoneView {
  bucketOptions?: ZoneBucketOptions | null | undefined;
  description?: string | null | undefined;
  driver: BackendDriver | (string & {});
  /** Whether an OrgStorage exists for this org in this zone. */
  enabled: boolean;
  /**
   * The backend's own declared endpoint, present only for an `s3`-driver
   * backend (its `spec.s3.endpoint`) — known even before the organization
   * enables it. A `cephRgw` backend has no endpoint of its own; once
   * enabled its per-organization endpoint is `external_endpoint`.
   */
  endpoint?: string | null | undefined;
  /**
   * External S3 endpoint of the zone's OrgStorage, once provisioned. s0's
   * own external endpoint (ADR-0048 Amendment 1 / decommission PR 7,
   * decision 7, 2026-09-30: RGW no longer has one at all).
   */
  externalEndpoint?: string | null | undefined;
  /**
   * The organization's `ObjectStorageGrant` on this zone marks it
   * `spec.primary` (ADR-0048, plan item 3.4a): the bucket-creation picker
   * defaults to it. Distinct from [`StorageZoneView::primary`], which
   * marks the platform's `default` zone, not an organization's choice.
   */
  grantPrimary: boolean;
  /**
   * Always `true`: this listing already excludes every zone the
   * organization's grant does not cover (ADR-0048 D4). Kept explicit so a
   * client never has to infer "granted" from list membership alone.
   */
  granted: boolean;
  name: string;
  /** The primary zone every org has; always enabled and never removable. */
  primary: boolean;
  /** Whether the zone's OrgStorage is Ready (only meaningful when enabled). */
  ready: boolean;
  /**
   * Whether this zone runs an S3 gateway (`spec.s3Gateway.enabled`, else the
   * cluster default). The console uses it to hide gateway affordances rather
   * than offer one that can only 409.
   */
  s3GatewayEnabled: boolean;
  /**
   * The fixed prefix every bucket's S3 name gets on this zone, present only
   * when its driver is `s3` (ADR-0048 D6): the console always prepends it,
   * so the create form shows it as a non-editable part of the name instead
   * of letting the tenant type a name the backend would refuse.
   */
  s3NamePrefix?: string | null | undefined;
  /**
   * The backend's free-form tier label (`standard`, `archive`, `nvme-hot`,
   * ...), presentation only (ADR-0048 decision 43). Absent when the backend
   * declares none: no default is resolved, and no tier is shown.
   */
  tier?: string | null | undefined;
  zoneId: string;
}

/** Converts `StorageZoneView` values from (`parse`) and to (`serialize`) their JSON form. */
export const StorageZoneViewSerializer = {
  parse(json: any, path = "$"): StorageZoneView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket_options",
        "description",
        "driver",
        "enabled",
        "endpoint",
        "external_endpoint",
        "grant_primary",
        "granted",
        "name",
        "primary",
        "ready",
        "s3_gateway_enabled",
        "s3_name_prefix",
        "tier",
        "zone_id",
      ]),
      bucketOptions:
        json["bucket_options"] != null
          ? ZoneBucketOptionsSerializer.parse(
              json["bucket_options"],
              decodePath(path, "bucket_options")
            )
          : json["bucket_options"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      driver: BackendDriverSerializer.parse(json["driver"], decodePath(path, "driver")),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      endpoint:
        json["endpoint"] != null
          ? decodeString(json["endpoint"], path, "endpoint")
          : json["endpoint"],
      externalEndpoint:
        json["external_endpoint"] != null
          ? decodeString(json["external_endpoint"], path, "external_endpoint")
          : json["external_endpoint"],
      grantPrimary: decodeBoolean(json["grant_primary"], path, "grant_primary"),
      granted: decodeBoolean(json["granted"], path, "granted"),
      name: decodeString(json["name"], path, "name"),
      primary: decodeBoolean(json["primary"], path, "primary"),
      ready: decodeBoolean(json["ready"], path, "ready"),
      s3GatewayEnabled: decodeBoolean(
        json["s3_gateway_enabled"],
        path,
        "s3_gateway_enabled"
      ),
      s3NamePrefix:
        json["s3_name_prefix"] != null
          ? decodeString(json["s3_name_prefix"], path, "s3_name_prefix")
          : json["s3_name_prefix"],
      tier:
        json["tier"] != null ? decodeString(json["tier"], path, "tier") : json["tier"],
      zoneId: decodeString(json["zone_id"], path, "zone_id"),
    };
  },

  serialize(value: StorageZoneView): any {
    return {
      ...extraProperties(value, [
        "bucketOptions",
        "description",
        "driver",
        "enabled",
        "endpoint",
        "externalEndpoint",
        "grantPrimary",
        "granted",
        "name",
        "primary",
        "ready",
        "s3GatewayEnabled",
        "s3NamePrefix",
        "tier",
        "zoneId",
      ]),
      bucket_options:
        value.bucketOptions != null
          ? ZoneBucketOptionsSerializer.serialize(value.bucketOptions)
          : value.bucketOptions,
      description: value.description,
      driver: BackendDriverSerializer.serialize(value.driver),
      enabled: value.enabled,
      endpoint: value.endpoint,
      external_endpoint: value.externalEndpoint,
      grant_primary: value.grantPrimary,
      granted: value.granted,
      name: value.name,
      primary: value.primary,
      ready: value.ready,
      s3_gateway_enabled: value.s3GatewayEnabled,
      s3_name_prefix: value.s3NamePrefix,
      tier: value.tier,
      zone_id: value.zoneId,
    };
  },
};
