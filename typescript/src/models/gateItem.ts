// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import { type GateApprover, GateApproverSerializer } from "./gateApprover.js";
import { type NeededApproval, NeededApprovalSerializer } from "./neededApproval.js";
/** One approval a version needs, with the approvals that answer it. */
export interface GateItem {
  /** The approvals that count, oldest first. */
  approvedBy: GateApprover[];
  met: boolean;
  needed: NeededApproval;
}

/** Converts `GateItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const GateItemSerializer = {
  parse(json: any, path = "$"): GateItem {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["approved_by", "met", "needed"]),
      approvedBy: decodeList(
        json["approved_by"],
        path,
        "approved_by",
        (item: any, p: string, i: number) =>
          GateApproverSerializer.parse(item, decodePath(p, i))
      ),
      met: decodeBoolean(json["met"], path, "met"),
      needed: NeededApprovalSerializer.parse(json["needed"], decodePath(path, "needed")),
    };
  },

  serialize(value: GateItem): any {
    return {
      ...extraProperties(value, ["approvedBy", "met", "needed"]),
      approved_by: value.approvedBy.map((item: any) =>
        GateApproverSerializer.serialize(item)
      ),
      met: value.met,
      needed: NeededApprovalSerializer.serialize(value.needed),
    };
  },
};
