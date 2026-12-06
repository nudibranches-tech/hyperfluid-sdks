// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
} from "../decode.js";
import { type EndingAccessRef, EndingAccessRefSerializer } from "./endingAccessRef.js";
/**
 * What the top-bar button of a member shows. Counts only: nothing here names a
 * requester, a reason or an approver.
 */
export interface AccessRequestSummary {
  /**
   * Access written by the caller's requests that ends within 7 days, soonest
   * first.
   */
  endingSoon: EndingAccessRef[];
  /** Requests the caller opened that are not finished. */
  mineOpen: number;
  /**
   * When any request the caller opened last changed: the console compares it
   * with the last time they looked.
   */
  mineUpdatedAt?: Date | null | undefined;
  /** Open requests of other members the caller could decide. */
  toReview: number;
  /** Of those, the ones that expire within 48 hours. */
  toReviewClosingSoon: number;
  /**
   * Open requests on a scope the caller can grant on (`grant:create`
   * covering it) that they are not eligible to decide, so someone with more
   * access has to. Zero for a caller who cannot grant there; never names
   * that someone.
   */
  toReviewHiddenNeedOwner: number;
  /** Of those, the ones under the stricter rule of sensitive access. */
  toReviewSensitive: number;
}

/** Converts `AccessRequestSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestSummarySerializer = {
  parse(json: any, path = "$"): AccessRequestSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "ending_soon",
        "mine_open",
        "mine_updated_at",
        "to_review",
        "to_review_closing_soon",
        "to_review_hidden_need_owner",
        "to_review_sensitive",
      ]),
      endingSoon: decodeList(
        json["ending_soon"],
        path,
        "ending_soon",
        (item: any, p: string, i: number) =>
          EndingAccessRefSerializer.parse(item, decodePath(p, i))
      ),
      mineOpen: decodeInteger(json["mine_open"], path, "mine_open"),
      mineUpdatedAt:
        json["mine_updated_at"] != null
          ? decodeDateTime(json["mine_updated_at"], path, "mine_updated_at")
          : json["mine_updated_at"],
      toReview: decodeInteger(json["to_review"], path, "to_review"),
      toReviewClosingSoon: decodeInteger(
        json["to_review_closing_soon"],
        path,
        "to_review_closing_soon"
      ),
      toReviewHiddenNeedOwner: decodeInteger(
        json["to_review_hidden_need_owner"],
        path,
        "to_review_hidden_need_owner"
      ),
      toReviewSensitive: decodeInteger(
        json["to_review_sensitive"],
        path,
        "to_review_sensitive"
      ),
    };
  },

  serialize(value: AccessRequestSummary): any {
    return {
      ...extraProperties(value, [
        "endingSoon",
        "mineOpen",
        "mineUpdatedAt",
        "toReview",
        "toReviewClosingSoon",
        "toReviewHiddenNeedOwner",
        "toReviewSensitive",
      ]),
      ending_soon: value.endingSoon.map((item: any) =>
        EndingAccessRefSerializer.serialize(item)
      ),
      mine_open: value.mineOpen,
      mine_updated_at: value.mineUpdatedAt,
      to_review: value.toReview,
      to_review_closing_soon: value.toReviewClosingSoon,
      to_review_hidden_need_owner: value.toReviewHiddenNeedOwner,
      to_review_sensitive: value.toReviewSensitive,
    };
  },
};
