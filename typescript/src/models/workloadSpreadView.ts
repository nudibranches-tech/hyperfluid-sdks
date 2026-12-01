// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodePath } from "../decode.js";
import { type SpreadLevel, SpreadLevelSerializer } from "./spreadLevel.js";
/**
 * How the instances of a workload are spread over the machines of its
 * placement (ADR-0070 D12), as the operator observed it. Never names a
 * machine.
 */
export interface WorkloadSpreadView {
  /** Instances running on a machine. */
  instances: number;
  level?: (SpreadLevel | (string & {})) | null | undefined;
  /** Distinct machines they run on. */
  machines: number;
  pendingLevel?: (SpreadLevel | (string & {})) | null | undefined;
  /**
   * Two instances or more share a machine: "both instances run on the
   * same machine".
   */
  shareMachine: boolean;
  /** Instances waiting for a machine of their own (the required level). */
  waiting: number;
}

/** Converts `WorkloadSpreadView` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkloadSpreadViewSerializer = {
  parse(json: any, path = "$"): WorkloadSpreadView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "instances",
        "level",
        "machines",
        "pending_level",
        "share_machine",
        "waiting",
      ]),
      instances: decodeInteger(json["instances"], path, "instances"),
      level:
        json["level"] != null
          ? SpreadLevelSerializer.parse(json["level"], decodePath(path, "level"))
          : json["level"],
      machines: decodeInteger(json["machines"], path, "machines"),
      pendingLevel:
        json["pending_level"] != null
          ? SpreadLevelSerializer.parse(
              json["pending_level"],
              decodePath(path, "pending_level")
            )
          : json["pending_level"],
      shareMachine: decodeBoolean(json["share_machine"], path, "share_machine"),
      waiting: decodeInteger(json["waiting"], path, "waiting"),
    };
  },

  serialize(value: WorkloadSpreadView): any {
    return {
      ...extraProperties(value, [
        "instances",
        "level",
        "machines",
        "pendingLevel",
        "shareMachine",
        "waiting",
      ]),
      instances: value.instances,
      level:
        value.level != null ? SpreadLevelSerializer.serialize(value.level) : value.level,
      machines: value.machines,
      pending_level:
        value.pendingLevel != null
          ? SpreadLevelSerializer.serialize(value.pendingLevel)
          : value.pendingLevel,
      share_machine: value.shareMachine,
      waiting: value.waiting,
    };
  },
};
