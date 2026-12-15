// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type GateItem, GateItemSerializer } from "./gateItem.js";
/** The gate of a version: each needed approval, met or not, on the subject they bind to. */
export interface RuleGate {
  items: GateItem[];
  /** What an approval binds to now: send it back with an approval. */
  subjectHash: string;
}

/** Converts `RuleGate` values from (`parse`) and to (`serialize`) their JSON form. */
export const RuleGateSerializer = {
  parse(json: any, path = "$"): RuleGate {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["items", "subject_hash"]),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        GateItemSerializer.parse(item, decodePath(p, i))
      ),
      subjectHash: decodeString(json["subject_hash"], path, "subject_hash"),
    };
  },

  serialize(value: RuleGate): any {
    return {
      ...extraProperties(value, ["items", "subjectHash"]),
      items: value.items.map((item: any) => GateItemSerializer.serialize(item)),
      subject_hash: value.subjectHash,
    };
  },
};
