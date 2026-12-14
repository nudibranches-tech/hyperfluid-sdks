// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ChangeRef, ChangeRefSerializer } from "./changeRef.js";
/** The draft chore Change "Preview upgrade" opened, and the run of its one Task. */
export interface DesignUpgrade {
  change: ChangeRef;
  from: string;
  runId: string;
  to: string;
}

/** Converts `DesignUpgrade` values from (`parse`) and to (`serialize`) their JSON form. */
export const DesignUpgradeSerializer = {
  parse(json: any, path = "$"): DesignUpgrade {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["change", "from", "run_id", "to"]),
      change: ChangeRefSerializer.parse(json["change"], decodePath(path, "change")),
      from: decodeString(json["from"], path, "from"),
      runId: decodeString(json["run_id"], path, "run_id"),
      to: decodeString(json["to"], path, "to"),
    };
  },

  serialize(value: DesignUpgrade): any {
    return {
      ...extraProperties(value, ["change", "from", "runId", "to"]),
      change: ChangeRefSerializer.serialize(value.change),
      from: value.from,
      run_id: value.runId,
      to: value.to,
    };
  },
};
