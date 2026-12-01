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
import {
  type SftpClientAddress,
  SftpClientAddressSerializer,
} from "./sftpClientAddress.js";
import {
  type SftpConditionView,
  SftpConditionViewSerializer,
} from "./sftpConditionView.js";
import { type SftpExposure, SftpExposureSerializer } from "./sftpExposure.js";
/** A storage zone's SFTP front. */
export interface SftpZoneView {
  clientAddress?: (SftpClientAddress | (string & {})) | null | undefined;
  /** `SftpReady` and `SftpExposed`, when the operator has set them. */
  conditions: SftpConditionView[];
  /**
   * Whether SFTP is on for this zone. Follows the organization's feature;
   * `false` until the console's feature sync has reached the zone.
   */
  enabled: boolean;
  /** Public `sftp://host:port`, once the front is published. */
  endpoint?: string | null | undefined;
  exposure?: (SftpExposure | (string & {})) | null | undefined;
  /** `SHA256:…` host-key fingerprints, for partners to pin. */
  hostKeyFingerprints: string[];
  /** In-cluster `host:port`, while SFTP is on. */
  internalEndpoint?: string | null | undefined;
  /** The port allocated on the SFTP gateway, while the exposure exists. */
  publicPort?: number | null | undefined;
  /**
   * Whether an account of this zone may carry a source restriction: only
   * when the published mode is `preserved` or `proxy_protocol`.
   */
  sourceRestrictionsEnforceable: boolean;
  /** Catalog id of the storage zone (`default` for the primary). */
  zoneId: string;
}

/** Converts `SftpZoneView` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpZoneViewSerializer = {
  parse(json: any, path = "$"): SftpZoneView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "client_address",
        "conditions",
        "enabled",
        "endpoint",
        "exposure",
        "host_key_fingerprints",
        "internal_endpoint",
        "public_port",
        "source_restrictions_enforceable",
        "zone_id",
      ]),
      clientAddress:
        json["client_address"] != null
          ? SftpClientAddressSerializer.parse(
              json["client_address"],
              decodePath(path, "client_address")
            )
          : json["client_address"],
      conditions: decodeList(
        json["conditions"],
        path,
        "conditions",
        (item: any, p: string, i: number) =>
          SftpConditionViewSerializer.parse(item, decodePath(p, i))
      ),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      endpoint:
        json["endpoint"] != null
          ? decodeString(json["endpoint"], path, "endpoint")
          : json["endpoint"],
      exposure:
        json["exposure"] != null
          ? SftpExposureSerializer.parse(json["exposure"], decodePath(path, "exposure"))
          : json["exposure"],
      hostKeyFingerprints: decodeList(
        json["host_key_fingerprints"],
        path,
        "host_key_fingerprints",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      internalEndpoint:
        json["internal_endpoint"] != null
          ? decodeString(json["internal_endpoint"], path, "internal_endpoint")
          : json["internal_endpoint"],
      publicPort:
        json["public_port"] != null
          ? decodeInteger(json["public_port"], path, "public_port")
          : json["public_port"],
      sourceRestrictionsEnforceable: decodeBoolean(
        json["source_restrictions_enforceable"],
        path,
        "source_restrictions_enforceable"
      ),
      zoneId: decodeString(json["zone_id"], path, "zone_id"),
    };
  },

  serialize(value: SftpZoneView): any {
    return {
      ...extraProperties(value, [
        "clientAddress",
        "conditions",
        "enabled",
        "endpoint",
        "exposure",
        "hostKeyFingerprints",
        "internalEndpoint",
        "publicPort",
        "sourceRestrictionsEnforceable",
        "zoneId",
      ]),
      client_address:
        value.clientAddress != null
          ? SftpClientAddressSerializer.serialize(value.clientAddress)
          : value.clientAddress,
      conditions: value.conditions.map((item: any) =>
        SftpConditionViewSerializer.serialize(item)
      ),
      enabled: value.enabled,
      endpoint: value.endpoint,
      exposure:
        value.exposure != null
          ? SftpExposureSerializer.serialize(value.exposure)
          : value.exposure,
      host_key_fingerprints: value.hostKeyFingerprints,
      internal_endpoint: value.internalEndpoint,
      public_port: value.publicPort,
      source_restrictions_enforceable: value.sourceRestrictionsEnforceable,
      zone_id: value.zoneId,
    };
  },
};
