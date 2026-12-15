// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type ChangeRef, ChangeRefSerializer } from "./changeRef.js";
import { type DesignDiffRow, DesignDiffRowSerializer } from "./designDiffRow.js";
import { type DesignScreenRef, DesignScreenRefSerializer } from "./designScreenRef.js";
import { type DesignSide, DesignSideSerializer } from "./designSide.js";
/** Change › Design (`GET …/changes/{id}/design`). */
export interface ChangeDesignView {
  after: DesignSide;
  before: DesignSide;
  change: ChangeRef;
  rows: DesignDiffRow[];
  screens: DesignScreenRef[];
}

/** Converts `ChangeDesignView` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChangeDesignViewSerializer = {
  parse(json: any, path = "$"): ChangeDesignView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["after", "before", "change", "rows", "screens"]),
      after: DesignSideSerializer.parse(json["after"], decodePath(path, "after")),
      before: DesignSideSerializer.parse(json["before"], decodePath(path, "before")),
      change: ChangeRefSerializer.parse(json["change"], decodePath(path, "change")),
      rows: decodeList(json["rows"], path, "rows", (item: any, p: string, i: number) =>
        DesignDiffRowSerializer.parse(item, decodePath(p, i))
      ),
      screens: decodeList(
        json["screens"],
        path,
        "screens",
        (item: any, p: string, i: number) =>
          DesignScreenRefSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ChangeDesignView): any {
    return {
      ...extraProperties(value, ["after", "before", "change", "rows", "screens"]),
      after: DesignSideSerializer.serialize(value.after),
      before: DesignSideSerializer.serialize(value.before),
      change: ChangeRefSerializer.serialize(value.change),
      rows: value.rows.map((item: any) => DesignDiffRowSerializer.serialize(item)),
      screens: value.screens.map((item: any) =>
        DesignScreenRefSerializer.serialize(item)
      ),
    };
  },
};
