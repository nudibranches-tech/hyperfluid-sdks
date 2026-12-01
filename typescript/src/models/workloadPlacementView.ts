// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath } from "../decode.js";
import {
  type WorkloadPlacementGroupRef,
  WorkloadPlacementGroupRefSerializer,
} from "./workloadPlacementGroupRef.js";
import {
  type WorkloadSpreadView,
  WorkloadSpreadViewSerializer,
} from "./workloadSpreadView.js";
/** The placement of a workload. */
export interface WorkloadPlacementView {
  current: WorkloadPlacementGroupRef;
  pending?: WorkloadPlacementGroupRef | null | undefined;
  /**
   * The organization may no longer aim at the current group (its grant
   * was revoked, D4). The workload keeps running and healing; a new
   * workload cannot be placed there.
   */
  revoked: boolean;
  spread?: WorkloadSpreadView | null | undefined;
}

/** Converts `WorkloadPlacementView` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkloadPlacementViewSerializer = {
  parse(json: any, path = "$"): WorkloadPlacementView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["current", "pending", "revoked", "spread"]),
      current: WorkloadPlacementGroupRefSerializer.parse(
        json["current"],
        decodePath(path, "current")
      ),
      pending:
        json["pending"] != null
          ? WorkloadPlacementGroupRefSerializer.parse(
              json["pending"],
              decodePath(path, "pending")
            )
          : json["pending"],
      revoked: decodeBoolean(json["revoked"], path, "revoked"),
      spread:
        json["spread"] != null
          ? WorkloadSpreadViewSerializer.parse(json["spread"], decodePath(path, "spread"))
          : json["spread"],
    };
  },

  serialize(value: WorkloadPlacementView): any {
    return {
      ...extraProperties(value, ["current", "pending", "revoked", "spread"]),
      current: WorkloadPlacementGroupRefSerializer.serialize(value.current),
      pending:
        value.pending != null
          ? WorkloadPlacementGroupRefSerializer.serialize(value.pending)
          : value.pending,
      revoked: value.revoked,
      spread:
        value.spread != null
          ? WorkloadSpreadViewSerializer.serialize(value.spread)
          : value.spread,
    };
  },
};
