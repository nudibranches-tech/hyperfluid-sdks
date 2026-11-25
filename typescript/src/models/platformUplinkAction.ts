// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What a [`PlatformUplinkEventLog`] records. Closed: each writer accepts
 * one subset ([`Self::subset`]) and refuses the others.
 */
export const PlatformUplinkAction = {
  UplinkRead: "uplink_read",
  Created: "created",
  Updated: "updated",
  Paused: "paused",
  Resumed: "resumed",
  Deleted: "deleted",
  KeyRotationRequested: "key_rotation_requested",
  KeyPromotionRequested: "key_promotion_requested",
  SpecObserved: "spec_observed",
  KeyCreated: "key_created",
  KeyStaged: "key_staged",
  KeyRotationIgnoredPending: "key_rotation_ignored_pending",
  KeyPromoted: "key_promoted",
  KeyPromotionRolledBack: "key_promotion_rolled_back",
  KeyPromotionIgnored: "key_promotion_ignored",
  KeyDeleted: "key_deleted",
  Connected: "connected",
  Disconnected: "disconnected",
  Rejected: "rejected",
  Paired: "paired",
  ClassesAccepted: "classes_accepted",
  ResyncReceived: "resync_received",
  ProtocolViolation: "protocol_violation",
  DaySent: "day_sent",
  QuotasSent: "quotas_sent",
  OrganizationsSent: "organizations_sent",
  CapacitySent: "capacity_sent",
} as const;
export type PlatformUplinkAction =
  (typeof PlatformUplinkAction)[keyof typeof PlatformUplinkAction];

/** Converts `PlatformUplinkAction` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlatformUplinkActionSerializer = {
  parse(json: any, path = "$"): PlatformUplinkAction {
    return decodeString(json, path) as PlatformUplinkAction;
  },

  serialize(value: PlatformUplinkAction | (string & {})): any {
    return value;
  },
};
