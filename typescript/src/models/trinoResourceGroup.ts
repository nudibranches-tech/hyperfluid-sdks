// this file is @generated
import { extraProperties } from "../json.js";
/**
 * One resource group.
 *
 * `hard_concurrency_limit` and `max_queued` are required by Trino itself, so
 * they are required here rather than defaulted — a default would be a number
 * the platform invented and then froze into the user's configuration.
 */
export interface TrinoResourceGroup {
  /** Queries this group may run at once. */
  hardConcurrencyLimit: number;
  /**
   * Queries that may wait. Beyond it, Trino rejects with
   * `QUERY_QUEUE_FULL` rather than queueing further.
   */
  maxQueued: number;
  /** Dotted path, e.g. `global` or `global.batch`. */
  name: string;
  /**
   * `fair`, `weighted`, `weighted_fair` or `query_priority`. Absent means
   * Trino's own default.
   */
  schedulingPolicy?: string | null | undefined;
  /**
   * Share of cluster memory, as a percentage (`"50%"`) or an absolute size
   * (`"10GB"`). Absent means Trino's own default.
   */
  softMemoryLimit?: string | null | undefined;
}

/** Converts `TrinoResourceGroup` values from (`parse`) and to (`serialize`) their JSON form. */
export const TrinoResourceGroupSerializer = {
  parse(json: any): TrinoResourceGroup {
    return {
      ...extraProperties(json, [
        "hardConcurrencyLimit",
        "maxQueued",
        "name",
        "schedulingPolicy",
        "softMemoryLimit",
      ]),
      hardConcurrencyLimit: json["hardConcurrencyLimit"],
      maxQueued: json["maxQueued"],
      name: json["name"],
      schedulingPolicy: json["schedulingPolicy"],
      softMemoryLimit: json["softMemoryLimit"],
    };
  },

  serialize(value: TrinoResourceGroup): any {
    return {
      ...extraProperties(value, [
        "hardConcurrencyLimit",
        "maxQueued",
        "name",
        "schedulingPolicy",
        "softMemoryLimit",
      ]),
      hardConcurrencyLimit: value.hardConcurrencyLimit,
      maxQueued: value.maxQueued,
      name: value.name,
      schedulingPolicy: value.schedulingPolicy,
      softMemoryLimit: value.softMemoryLimit,
    };
  },
};
