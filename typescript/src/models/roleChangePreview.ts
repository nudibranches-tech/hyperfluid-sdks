// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodePath } from "../decode.js";
import { type RoleHolders, RoleHoldersSerializer } from "./roleHolders.js";
/**
 * What an edit of a role's permission bundle would do (ADR-0077 cycle 2,
 * D-C2-15).
 */
export interface RoleChangePreview {
  /** The role holds no sensitive permission today and would after the edit. */
  becomesSensitive: boolean;
  holders: RoleHolders;
  /** Holders that keep a removed permission through another allow. */
  loseElsewhereHeld: number;
  /**
   * Saving the added permissions directly is refused
   * (`DIRECT_CHANGE_NEEDS_REQUEST`): send a `role_change` request instead.
   */
  needsRequest: boolean;
  /** Open requests for the role that would then need the sensitive rule. */
  openRequestsReclassified: number;
}

/** Converts `RoleChangePreview` values from (`parse`) and to (`serialize`) their JSON form. */
export const RoleChangePreviewSerializer = {
  parse(json: any, path = "$"): RoleChangePreview {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "becomes_sensitive",
        "holders",
        "lose_elsewhere_held",
        "needs_request",
        "open_requests_reclassified",
      ]),
      becomesSensitive: decodeBoolean(
        json["becomes_sensitive"],
        path,
        "becomes_sensitive"
      ),
      holders: RoleHoldersSerializer.parse(json["holders"], decodePath(path, "holders")),
      loseElsewhereHeld: decodeInteger(
        json["lose_elsewhere_held"],
        path,
        "lose_elsewhere_held"
      ),
      needsRequest: decodeBoolean(json["needs_request"], path, "needs_request"),
      openRequestsReclassified: decodeInteger(
        json["open_requests_reclassified"],
        path,
        "open_requests_reclassified"
      ),
    };
  },

  serialize(value: RoleChangePreview): any {
    return {
      ...extraProperties(value, [
        "becomesSensitive",
        "holders",
        "loseElsewhereHeld",
        "needsRequest",
        "openRequestsReclassified",
      ]),
      becomes_sensitive: value.becomesSensitive,
      holders: RoleHoldersSerializer.serialize(value.holders),
      lose_elsewhere_held: value.loseElsewhereHeld,
      needs_request: value.needsRequest,
      open_requests_reclassified: value.openRequestsReclassified,
    };
  },
};
