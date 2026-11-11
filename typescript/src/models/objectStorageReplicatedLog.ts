// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodeString,
} from "../decode.js";
/**
 * Audit payload for one bucket of one replication run: who read (the
 * Replication Manager's principal), which bucket, what reached the backup
 * target and when; never an object key, its content or a credential.
 */
export interface ObjectStorageReplicatedLog {
  /** `<namespace>/<HFBucket name>`, or the audit lakehouse bucket's name. */
  bucket: string;
  bytesCopied: number;
  /** Every step ran without a failure before the run's deadline. */
  complete: boolean;
  /** The copy holds every object written before this, when `complete`. */
  consistentAsOf?: Date | null | undefined;
  deleteMarkers: number;
  /** A failure was a 403: something denies the principal this bucket. */
  denied: boolean;
  failures: number;
  finishedAt: Date;
  objectsCopied: number;
  /** Always [`OBJECT_REPLICATION_PRINCIPAL`]. */
  principal: string;
  /** The run's Job name. */
  run: string;
  startedAt: Date;
  zone?: string | null | undefined;
}

/** Converts `ObjectStorageReplicatedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ObjectStorageReplicatedLogSerializer = {
  parse(json: any, path = "$"): ObjectStorageReplicatedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket",
        "bytes_copied",
        "complete",
        "consistent_as_of",
        "delete_markers",
        "denied",
        "failures",
        "finished_at",
        "objects_copied",
        "principal",
        "run",
        "started_at",
        "zone",
      ]),
      bucket: decodeString(json["bucket"], path, "bucket"),
      bytesCopied: decodeInteger(json["bytes_copied"], path, "bytes_copied"),
      complete: decodeBoolean(json["complete"], path, "complete"),
      consistentAsOf:
        json["consistent_as_of"] != null
          ? decodeDateTime(json["consistent_as_of"], path, "consistent_as_of")
          : json["consistent_as_of"],
      deleteMarkers: decodeInteger(json["delete_markers"], path, "delete_markers"),
      denied: decodeBoolean(json["denied"], path, "denied"),
      failures: decodeInteger(json["failures"], path, "failures"),
      finishedAt: decodeDateTime(json["finished_at"], path, "finished_at"),
      objectsCopied: decodeInteger(json["objects_copied"], path, "objects_copied"),
      principal: decodeString(json["principal"], path, "principal"),
      run: decodeString(json["run"], path, "run"),
      startedAt: decodeDateTime(json["started_at"], path, "started_at"),
      zone:
        json["zone"] != null ? decodeString(json["zone"], path, "zone") : json["zone"],
    };
  },

  serialize(value: ObjectStorageReplicatedLog): any {
    return {
      ...extraProperties(value, [
        "bucket",
        "bytesCopied",
        "complete",
        "consistentAsOf",
        "deleteMarkers",
        "denied",
        "failures",
        "finishedAt",
        "objectsCopied",
        "principal",
        "run",
        "startedAt",
        "zone",
      ]),
      bucket: value.bucket,
      bytes_copied: value.bytesCopied,
      complete: value.complete,
      consistent_as_of: value.consistentAsOf,
      delete_markers: value.deleteMarkers,
      denied: value.denied,
      failures: value.failures,
      finished_at: value.finishedAt,
      objects_copied: value.objectsCopied,
      principal: value.principal,
      run: value.run,
      started_at: value.startedAt,
      zone: value.zone,
    };
  },
};
