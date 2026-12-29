// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ArchiveSelection, ArchiveSelectionSerializer } from "./archiveSelection.js";
import { type TransferConflict, TransferConflictSerializer } from "./transferConflict.js";
import {
  type TransferOperation,
  TransferOperationSerializer,
} from "./transferOperation.js";

export interface TransferObjectsRequest {
  /**
   * A bucket of the same environment and storage zone; may be the same
   * bucket.
   */
  destinationBucketName: string;
  /**
   * The folder the objects are written under: empty (the bucket's root) or
   * ending in `/`.
   */
  destinationPrefix?: string | undefined;
  onConflict?: TransferConflict | undefined;
  operation: TransferOperation;
  selection: ArchiveSelection;
}

/** Converts `TransferObjectsRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const TransferObjectsRequestSerializer = {
  parse(json: any, path = "$"): TransferObjectsRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "destination_bucket_name",
        "destination_prefix",
        "on_conflict",
        "operation",
        "selection",
      ]),
      destinationBucketName: decodeString(
        json["destination_bucket_name"],
        path,
        "destination_bucket_name"
      ),
      destinationPrefix:
        json["destination_prefix"] != null
          ? decodeString(json["destination_prefix"], path, "destination_prefix")
          : undefined,
      onConflict:
        json["on_conflict"] != null
          ? TransferConflictSerializer.parse(
              json["on_conflict"],
              decodePath(path, "on_conflict")
            )
          : undefined,
      operation: TransferOperationSerializer.parse(
        json["operation"],
        decodePath(path, "operation")
      ),
      selection: ArchiveSelectionSerializer.parse(
        json["selection"],
        decodePath(path, "selection")
      ),
    };
  },

  serialize(value: TransferObjectsRequest): any {
    return {
      ...extraProperties(value, [
        "destinationBucketName",
        "destinationPrefix",
        "onConflict",
        "operation",
        "selection",
      ]),
      destination_bucket_name: value.destinationBucketName,
      destination_prefix: value.destinationPrefix,
      on_conflict:
        value.onConflict != null
          ? TransferConflictSerializer.serialize(value.onConflict)
          : undefined,
      operation: TransferOperationSerializer.serialize(value.operation),
      selection: ArchiveSelectionSerializer.serialize(value.selection),
    };
  },
};
