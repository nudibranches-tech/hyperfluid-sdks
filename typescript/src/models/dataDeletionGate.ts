// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** Who may delete the data of a decommissioned place, and what still stands in the way. */
export interface DataDeletionGate {
  /** `data_deleted`, `backup_not_completed: <cluster>`. */
  blockers: string[];
  /** The team that deletes: the owner team, alone. */
  deleterTeam?: string | null | undefined;
}

/** Converts `DataDeletionGate` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDeletionGateSerializer = {
  parse(json: any, path = "$"): DataDeletionGate {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["blockers", "deleter_team"]),
      blockers: decodeList(
        json["blockers"],
        path,
        "blockers",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      deleterTeam:
        json["deleter_team"] != null
          ? decodeString(json["deleter_team"], path, "deleter_team")
          : json["deleter_team"],
    };
  },

  serialize(value: DataDeletionGate): any {
    return {
      ...extraProperties(value, ["blockers", "deleterTeam"]),
      blockers: value.blockers,
      deleter_team: value.deleterTeam,
    };
  },
};
