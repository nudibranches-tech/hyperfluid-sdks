// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The migration of a cluster's brokers off the legacy `brokers` node pool. */
export interface KafkaNodePoolMigrationResponse {
  /** The legacy pool the brokers leave. */
  fromPool?: string | null | undefined;
  /** Why the migration failed or was refused, or what the current step waits for. */
  message?: string | null | undefined;
  /**
   * Step of the migration: `requested`, `pending` (the new pool is being created),
   * `newPoolReady`, `rebalancing` (the partitions move), `demotingOldPool` (the legacy pool
   * becomes a controller pool), `done`, or `failed` (see `message`).
   */
  phase: string;
  /** The pool the brokers move to. */
  toPool?: string | null | undefined;
}

/** Converts `KafkaNodePoolMigrationResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaNodePoolMigrationResponseSerializer = {
  parse(json: any, path = "$"): KafkaNodePoolMigrationResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["from_pool", "message", "phase", "to_pool"]),
      fromPool:
        json["from_pool"] != null
          ? decodeString(json["from_pool"], path, "from_pool")
          : json["from_pool"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      phase: decodeString(json["phase"], path, "phase"),
      toPool:
        json["to_pool"] != null
          ? decodeString(json["to_pool"], path, "to_pool")
          : json["to_pool"],
    };
  },

  serialize(value: KafkaNodePoolMigrationResponse): any {
    return {
      ...extraProperties(value, ["fromPool", "message", "phase", "toPool"]),
      from_pool: value.fromPool,
      message: value.message,
      phase: value.phase,
      to_pool: value.toPool,
    };
  },
};
