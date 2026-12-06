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
   * Whether the partner's client must pin 32 KiB reads (`sftp -B 32768`):
   * an SFTP s0 below 0.8.0 stalls a download past about 25 MB at OpenSSH's
   * default read size. True while the operator has not stamped the zone's
   * SFTP release (`status.sftpRelease`), since the console cannot tell.
   */
  downloadsNeedSmallReads: boolean;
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
  /**
   * Whether `ssh-keyscan` reads this zone's host keys: an SFTP s0 below
   * 0.8.0 closes its connection before sending one. False while the
   * release is not stamped.
   */
  hostKeysScannable: boolean;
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
        "downloads_need_small_reads",
        "enabled",
        "endpoint",
        "exposure",
        "host_key_fingerprints",
        "host_keys_scannable",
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
      downloadsNeedSmallReads: decodeBoolean(
        json["downloads_need_small_reads"],
        path,
        "downloads_need_small_reads"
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
      hostKeysScannable: decodeBoolean(
        json["host_keys_scannable"],
        path,
        "host_keys_scannable"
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
        "downloadsNeedSmallReads",
        "enabled",
        "endpoint",
        "exposure",
        "hostKeyFingerprints",
        "hostKeysScannable",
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
      downloads_need_small_reads: value.downloadsNeedSmallReads,
      enabled: value.enabled,
      endpoint: value.endpoint,
      exposure:
        value.exposure != null
          ? SftpExposureSerializer.serialize(value.exposure)
          : value.exposure,
      host_key_fingerprints: value.hostKeyFingerprints,
      host_keys_scannable: value.hostKeysScannable,
      internal_endpoint: value.internalEndpoint,
      public_port: value.publicPort,
      source_restrictions_enforceable: value.sourceRestrictionsEnforceable,
      zone_id: value.zoneId,
    };
  },
};
