// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type SftpClientAddress,
  SftpClientAddressSerializer,
} from "./sftpClientAddress.js";
/**
 * A bucket of the environment, as a home for an SFTP account: whether the
 * SFTP front of its storage zone can check a source restriction. What the
 * account form needs, readable by whoever may list the environment's SFTP
 * accounts without the organization's storage settings.
 */
export interface SftpBucketView {
  /** The bucket's name in the environment (its `HFBucket` name). */
  bucket: string;
  clientAddress?: (SftpClientAddress | (string & {})) | null | undefined;
  /**
   * Whether an account homed in this bucket may carry a source restriction:
   * the create and patch routes accept one exactly when this is `true`.
   */
  sourceRestrictionsEnforceable: boolean;
  /** Catalog id of the bucket's storage zone. */
  zoneId: string;
}

/** Converts `SftpBucketView` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpBucketViewSerializer = {
  parse(json: any, path = "$"): SftpBucketView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket",
        "client_address",
        "source_restrictions_enforceable",
        "zone_id",
      ]),
      bucket: decodeString(json["bucket"], path, "bucket"),
      clientAddress:
        json["client_address"] != null
          ? SftpClientAddressSerializer.parse(
              json["client_address"],
              decodePath(path, "client_address")
            )
          : json["client_address"],
      sourceRestrictionsEnforceable: decodeBoolean(
        json["source_restrictions_enforceable"],
        path,
        "source_restrictions_enforceable"
      ),
      zoneId: decodeString(json["zone_id"], path, "zone_id"),
    };
  },

  serialize(value: SftpBucketView): any {
    return {
      ...extraProperties(value, [
        "bucket",
        "clientAddress",
        "sourceRestrictionsEnforceable",
        "zoneId",
      ]),
      bucket: value.bucket,
      client_address:
        value.clientAddress != null
          ? SftpClientAddressSerializer.serialize(value.clientAddress)
          : value.clientAddress,
      source_restrictions_enforceable: value.sourceRestrictionsEnforceable,
      zone_id: value.zoneId,
    };
  },
};
