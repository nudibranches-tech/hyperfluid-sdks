// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * The requester gave access back (ADR-0077 cycle 2, B11): the writes of the
 * request and of the renewals chained to it were undone on the slot, and the
 * renewals still waiting were cancelled in the same transaction.
 */
export interface AccessRelinquishedLog {
  /** The open or approved renewals that were cancelled with it. */
  cancelledRequestIds?: string[] | undefined;
  /** The grant the slot was held by. */
  grantId: string;
  organizationId: string;
  /**
   * `relinquished` (the grant was deleted) or `reverted` (an earlier writer
   * outside the chain still holds the slot, so its end came back).
   */
  outcome: string;
  /** The request the member gave back. */
  requestId: string;
  requesterId: string;
  /**
   * The end the slot went back to, for `reverted`; absent when the earlier
   * writer's access has no end.
   */
  restoredExpiresAt?: Date | null | undefined;
}

/** Converts `AccessRelinquishedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRelinquishedLogSerializer = {
  parse(json: any, path = "$"): AccessRelinquishedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "cancelled_request_ids",
        "grant_id",
        "organization_id",
        "outcome",
        "request_id",
        "requester_id",
        "restored_expires_at",
      ]),
      cancelledRequestIds:
        json["cancelled_request_ids"] != null
          ? decodeList(
              json["cancelled_request_ids"],
              path,
              "cancelled_request_ids",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      grantId: decodeString(json["grant_id"], path, "grant_id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      outcome: decodeString(json["outcome"], path, "outcome"),
      requestId: decodeString(json["request_id"], path, "request_id"),
      requesterId: decodeString(json["requester_id"], path, "requester_id"),
      restoredExpiresAt:
        json["restored_expires_at"] != null
          ? decodeDateTime(json["restored_expires_at"], path, "restored_expires_at")
          : json["restored_expires_at"],
    };
  },

  serialize(value: AccessRelinquishedLog): any {
    return {
      ...extraProperties(value, [
        "cancelledRequestIds",
        "grantId",
        "organizationId",
        "outcome",
        "requestId",
        "requesterId",
        "restoredExpiresAt",
      ]),
      cancelled_request_ids: value.cancelledRequestIds,
      grant_id: value.grantId,
      organization_id: value.organizationId,
      outcome: value.outcome,
      request_id: value.requestId,
      requester_id: value.requesterId,
      restored_expires_at: value.restoredExpiresAt,
    };
  },
};
