// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type Blocker, BlockerSerializer } from "./blocker.js";
import { type ChangeView, ChangeViewSerializer } from "./changeView.js";
import { type NextStep, NextStepSerializer } from "./nextStep.js";
/** `POST changes/{change_id}/ship`: how far Ship took the Change, and what stopped it. */
export interface ShipResult {
  change: ChangeView;
  reached: NextStep | (string & {});
  stoppedBy?: Blocker | null | undefined;
}

/** Converts `ShipResult` values from (`parse`) and to (`serialize`) their JSON form. */
export const ShipResultSerializer = {
  parse(json: any, path = "$"): ShipResult {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["change", "reached", "stopped_by"]),
      change: ChangeViewSerializer.parse(json["change"], decodePath(path, "change")),
      reached: NextStepSerializer.parse(json["reached"], decodePath(path, "reached")),
      stoppedBy:
        json["stopped_by"] != null
          ? BlockerSerializer.parse(json["stopped_by"], decodePath(path, "stopped_by"))
          : json["stopped_by"],
    };
  },

  serialize(value: ShipResult): any {
    return {
      ...extraProperties(value, ["change", "reached", "stoppedBy"]),
      change: ChangeViewSerializer.serialize(value.change),
      reached: NextStepSerializer.serialize(value.reached),
      stopped_by:
        value.stoppedBy != null
          ? BlockerSerializer.serialize(value.stoppedBy)
          : value.stoppedBy,
    };
  },
};
