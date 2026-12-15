// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type DraftSpec, DraftSpecSerializer } from "./draftSpec.js";
import { type PlanView, PlanViewSerializer } from "./planView.js";
/**
 * The end: the assembled Spec (a draft) or the stored Plan (a Plan), the lines dropped and
 * what is still wrong.
 */
export interface DraftEventDoneVariant {
  dropped: number;
  issues: string[];
  plan?: PlanView | null | undefined;
  spec?: DraftSpec | null | undefined;
  type: "done";
}

/** Converts `DraftEventDoneVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftEventDoneVariantSerializer = {
  parse(json: any, path = "$"): DraftEventDoneVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["dropped", "issues", "plan", "spec", "type"]),
      dropped: decodeInteger(json["dropped"], path, "dropped"),
      issues: decodeList(
        json["issues"],
        path,
        "issues",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      plan:
        json["plan"] != null
          ? PlanViewSerializer.parse(json["plan"], decodePath(path, "plan"))
          : json["plan"],
      spec:
        json["spec"] != null
          ? DraftSpecSerializer.parse(json["spec"], decodePath(path, "spec"))
          : json["spec"],
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "done")
          : "done",
    };
  },

  serialize(value: DraftEventDoneVariant): any {
    return {
      ...extraProperties(value, ["dropped", "issues", "plan", "spec", "type"]),
      dropped: value.dropped,
      issues: value.issues,
      plan: value.plan != null ? PlanViewSerializer.serialize(value.plan) : value.plan,
      spec: value.spec != null ? DraftSpecSerializer.serialize(value.spec) : value.spec,
      type: value.type ?? "done",
    };
  },
};
