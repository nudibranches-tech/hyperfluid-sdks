// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type TransferConflict, TransferConflictSerializer } from "./transferConflict.js";
/** The part of an operation only a copy or a move has. */
export interface BucketTransfer {
  /**
   * The folder of the destination bucket the objects are written under:
   * `""` or a value ending in `/`.
   */
  destinationPrefix: string;
  /**
   * The verified copies that exist at the destination, once the operation
   * ended, failed or not.
   */
  objectsCopied: number;
  /** The objects left alone because one exists at the destination. */
  objectsSkipped: number;
  /**
   * The objects a copy or a move wrote without the storage ever confirming it: their
   * copies may disappear, and count in no other field. The originals were
   * kept, and are to be copied or moved again.
   */
  objectsUnconfirmed: number;
  onConflict: TransferConflict | (string & {});
  /** The originals a move deleted. */
  sourcesDeleted: number;
  /**
   * The originals a move could not delete, or kept because they or their
   * copy changed since. Their copies were verified, and count in
   * `objects_copied`.
   */
  sourcesKept: number;
}

/** Converts `BucketTransfer` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketTransferSerializer = {
  parse(json: any, path = "$"): BucketTransfer {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "destination_prefix",
        "objects_copied",
        "objects_skipped",
        "objects_unconfirmed",
        "on_conflict",
        "sources_deleted",
        "sources_kept",
      ]),
      destinationPrefix: decodeString(
        json["destination_prefix"],
        path,
        "destination_prefix"
      ),
      objectsCopied: decodeInteger(json["objects_copied"], path, "objects_copied"),
      objectsSkipped: decodeInteger(json["objects_skipped"], path, "objects_skipped"),
      objectsUnconfirmed: decodeInteger(
        json["objects_unconfirmed"],
        path,
        "objects_unconfirmed"
      ),
      onConflict: TransferConflictSerializer.parse(
        json["on_conflict"],
        decodePath(path, "on_conflict")
      ),
      sourcesDeleted: decodeInteger(json["sources_deleted"], path, "sources_deleted"),
      sourcesKept: decodeInteger(json["sources_kept"], path, "sources_kept"),
    };
  },

  serialize(value: BucketTransfer): any {
    return {
      ...extraProperties(value, [
        "destinationPrefix",
        "objectsCopied",
        "objectsSkipped",
        "objectsUnconfirmed",
        "onConflict",
        "sourcesDeleted",
        "sourcesKept",
      ]),
      destination_prefix: value.destinationPrefix,
      objects_copied: value.objectsCopied,
      objects_skipped: value.objectsSkipped,
      objects_unconfirmed: value.objectsUnconfirmed,
      on_conflict: TransferConflictSerializer.serialize(value.onConflict),
      sources_deleted: value.sourcesDeleted,
      sources_kept: value.sourcesKept,
    };
  },
};
