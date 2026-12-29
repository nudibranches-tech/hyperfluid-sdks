// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type EgressReviewDecision,
  EgressReviewDecisionSerializer,
} from "./egressReviewDecision.js";
/**
 * A reviewer of the organization accepted, refused or escalated an item, or
 * the cockpit accepted or refused an escalated one.
 */
export interface EgressItemReviewedLog {
  comment?: string | null | undefined;
  decision: EgressReviewDecision | (string & {});
  /** Display form of the item (`example.com:443/TCP`). */
  destination: string;
  harborId: string;
  itemKey: string;
  list: string;
}

/** Converts `EgressItemReviewedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressItemReviewedLogSerializer = {
  parse(json: any, path = "$"): EgressItemReviewedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "comment",
        "decision",
        "destination",
        "harbor_id",
        "item_key",
        "list",
      ]),
      comment:
        json["comment"] != null
          ? decodeString(json["comment"], path, "comment")
          : json["comment"],
      decision: EgressReviewDecisionSerializer.parse(
        json["decision"],
        decodePath(path, "decision")
      ),
      destination: decodeString(json["destination"], path, "destination"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      itemKey: decodeString(json["item_key"], path, "item_key"),
      list: decodeString(json["list"], path, "list"),
    };
  },

  serialize(value: EgressItemReviewedLog): any {
    return {
      ...extraProperties(value, [
        "comment",
        "decision",
        "destination",
        "harborId",
        "itemKey",
        "list",
      ]),
      comment: value.comment,
      decision: EgressReviewDecisionSerializer.serialize(value.decision),
      destination: value.destination,
      harbor_id: value.harborId,
      item_key: value.itemKey,
      list: value.list,
    };
  },
};
