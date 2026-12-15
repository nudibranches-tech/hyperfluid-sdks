// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type DataNote, DataNoteSerializer } from "./dataNote.js";
import { type ReleaseSummary, ReleaseSummarySerializer } from "./releaseSummary.js";

export interface PinPlan {
  from?: ReleaseSummary | null | undefined;
  notes: DataNote[];
  to: ReleaseSummary;
}

/** Converts `PinPlan` values from (`parse`) and to (`serialize`) their JSON form. */
export const PinPlanSerializer = {
  parse(json: any, path = "$"): PinPlan {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["from", "notes", "to"]),
      from:
        json["from"] != null
          ? ReleaseSummarySerializer.parse(json["from"], decodePath(path, "from"))
          : json["from"],
      notes: decodeList(json["notes"], path, "notes", (item: any, p: string, i: number) =>
        DataNoteSerializer.parse(item, decodePath(p, i))
      ),
      to: ReleaseSummarySerializer.parse(json["to"], decodePath(path, "to")),
    };
  },

  serialize(value: PinPlan): any {
    return {
      ...extraProperties(value, ["from", "notes", "to"]),
      from:
        value.from != null ? ReleaseSummarySerializer.serialize(value.from) : value.from,
      notes: value.notes.map((item: any) => DataNoteSerializer.serialize(item)),
      to: ReleaseSummarySerializer.serialize(value.to),
    };
  },
};
