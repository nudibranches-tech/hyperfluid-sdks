// this file is @generated
import { extraProperties } from "../json.js";
/** A `cephZones` catalog entry joined with whether the org has enabled it. */
export interface StorageZoneView {
  description?: string | null | undefined;
  /** Whether an OrgStorage exists for this org in this zone. */
  enabled: boolean;
  /** External S3 endpoint of the zone's OrgStorage, once provisioned. */
  externalEndpoint?: string | null | undefined;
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
  zoneId: string;
}

/** Converts `StorageZoneView` values from (`parse`) and to (`serialize`) their JSON form. */
export const StorageZoneViewSerializer = {
  parse(json: any): StorageZoneView {
    return {
      ...extraProperties(json, [
        "description",
        "enabled",
        "external_endpoint",
        "name",
        "primary",
        "ready",
        "s3_gateway_enabled",
        "zone_id",
      ]),
      description: json["description"],
      enabled: json["enabled"],
      externalEndpoint: json["external_endpoint"],
      name: json["name"],
      primary: json["primary"],
      ready: json["ready"],
      s3GatewayEnabled: json["s3_gateway_enabled"],
      zoneId: json["zone_id"],
    };
  },

  serialize(value: StorageZoneView): any {
    return {
      ...extraProperties(value, [
        "description",
        "enabled",
        "externalEndpoint",
        "name",
        "primary",
        "ready",
        "s3GatewayEnabled",
        "zoneId",
      ]),
      description: value.description,
      enabled: value.enabled,
      external_endpoint: value.externalEndpoint,
      name: value.name,
      primary: value.primary,
      ready: value.ready,
      s3_gateway_enabled: value.s3GatewayEnabled,
      zone_id: value.zoneId,
    };
  },
};
