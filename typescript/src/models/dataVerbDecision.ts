// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import { type DataVerb, DataVerbSerializer } from "./dataVerb.js";
import { type RefusalReason, RefusalReasonSerializer } from "./refusalReason.js";
/** Whether the caller may exercise one verb on a table, and why not. */
export interface DataVerbDecision {
  allowed: boolean;
  reasons: (RefusalReason | (string & {}))[];
  verb: DataVerb | (string & {});
}

/** Converts `DataVerbDecision` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataVerbDecisionSerializer = {
  parse(json: any, path = "$"): DataVerbDecision {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["allowed", "reasons", "verb"]),
      allowed: decodeBoolean(json["allowed"], path, "allowed"),
      reasons: decodeList(
        json["reasons"],
        path,
        "reasons",
        (item: any, p: string, i: number) =>
          RefusalReasonSerializer.parse(item, decodePath(p, i))
      ),
      verb: DataVerbSerializer.parse(json["verb"], decodePath(path, "verb")),
    };
  },

  serialize(value: DataVerbDecision): any {
    return {
      ...extraProperties(value, ["allowed", "reasons", "verb"]),
      allowed: value.allowed,
      reasons: value.reasons.map((item: any) => RefusalReasonSerializer.serialize(item)),
      verb: DataVerbSerializer.serialize(value.verb),
    };
  },
};
