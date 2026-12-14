// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** The chips above the table. */
export interface PortfolioCounts {
  /** Apps with work in progress. */
  changing: number;
  /** Apps with a version in use. */
  inUse: number;
  /** Apps with a version waiting for the approvals the rules ask. */
  waitingApproval: number;
}

/** Converts `PortfolioCounts` values from (`parse`) and to (`serialize`) their JSON form. */
export const PortfolioCountsSerializer = {
  parse(json: any, path = "$"): PortfolioCounts {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["changing", "in_use", "waiting_approval"]),
      changing: decodeInteger(json["changing"], path, "changing"),
      inUse: decodeInteger(json["in_use"], path, "in_use"),
      waitingApproval: decodeInteger(json["waiting_approval"], path, "waiting_approval"),
    };
  },

  serialize(value: PortfolioCounts): any {
    return {
      ...extraProperties(value, ["changing", "inUse", "waitingApproval"]),
      changing: value.changing,
      in_use: value.inUse,
      waiting_approval: value.waitingApproval,
    };
  },
};
