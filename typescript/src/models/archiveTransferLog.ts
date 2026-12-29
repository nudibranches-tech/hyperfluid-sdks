// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type ArchiveTransferAction,
  ArchiveTransferActionSerializer,
} from "./archiveTransferAction.js";
/** An archive transfer of a bucket. It never carries an object key. */
export interface ArchiveTransferLog {
  action: ArchiveTransferAction | (string & {});
  /**
   * The principal behind the transfer as `<kind>:<console id>`
   * (`user:<uuid>`, `service_account:<uuid>`), as `VolumeLifecycleLog.actor`.
   */
  actor: string;
  /** The bucket the transfer exports from or imports into. */
  bucketName: string;
  /** Whether the archive object lives in the environment's transit bucket. */
  destinationIsTransit: boolean;
  /**
   * The number of entries the transfer names, when it names them (a
   * selection); absent for a prefix or a whole bucket.
   */
  entryCount?: number | null | undefined;
  harborId: string;
  operationId: string;
  organizationId: string;
}

/** Converts `ArchiveTransferLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchiveTransferLogSerializer = {
  parse(json: any, path = "$"): ArchiveTransferLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "action",
        "actor",
        "bucket_name",
        "destination_is_transit",
        "entry_count",
        "harbor_id",
        "operation_id",
        "organization_id",
      ]),
      action: ArchiveTransferActionSerializer.parse(
        json["action"],
        decodePath(path, "action")
      ),
      actor: decodeString(json["actor"], path, "actor"),
      bucketName: decodeString(json["bucket_name"], path, "bucket_name"),
      destinationIsTransit: decodeBoolean(
        json["destination_is_transit"],
        path,
        "destination_is_transit"
      ),
      entryCount:
        json["entry_count"] != null
          ? decodeInteger(json["entry_count"], path, "entry_count")
          : json["entry_count"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      operationId: decodeString(json["operation_id"], path, "operation_id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
    };
  },

  serialize(value: ArchiveTransferLog): any {
    return {
      ...extraProperties(value, [
        "action",
        "actor",
        "bucketName",
        "destinationIsTransit",
        "entryCount",
        "harborId",
        "operationId",
        "organizationId",
      ]),
      action: ArchiveTransferActionSerializer.serialize(value.action),
      actor: value.actor,
      bucket_name: value.bucketName,
      destination_is_transit: value.destinationIsTransit,
      entry_count: value.entryCount,
      harbor_id: value.harborId,
      operation_id: value.operationId,
      organization_id: value.organizationId,
    };
  },
};
