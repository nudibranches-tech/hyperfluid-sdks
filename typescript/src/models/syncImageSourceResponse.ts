// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type DowngradeOffer, DowngradeOfferSerializer } from "./downgradeOffer.js";

export interface SyncImageSourceResponse {
  downgradeAvailable?: DowngradeOffer | null | undefined;
  /**
   * Identifies the sync request, compared with `lastObservedSyncRequestedAt` to know that it was
   * handled.
   */
  requestedAt: string;
}

/** Converts `SyncImageSourceResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const SyncImageSourceResponseSerializer = {
  parse(json: any, path = "$"): SyncImageSourceResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["downgrade_available", "requested_at"]),
      downgradeAvailable:
        json["downgrade_available"] != null
          ? DowngradeOfferSerializer.parse(
              json["downgrade_available"],
              decodePath(path, "downgrade_available")
            )
          : json["downgrade_available"],
      requestedAt: decodeString(json["requested_at"], path, "requested_at"),
    };
  },

  serialize(value: SyncImageSourceResponse): any {
    return {
      ...extraProperties(value, ["downgradeAvailable", "requestedAt"]),
      downgrade_available:
        value.downgradeAvailable != null
          ? DowngradeOfferSerializer.serialize(value.downgradeAvailable)
          : value.downgradeAvailable,
      requested_at: value.requestedAt,
    };
  },
};
