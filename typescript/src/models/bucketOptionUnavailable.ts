// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Why an option cannot be set on a bucket of a zone: one enum for every
 * option, shared by the zone listing, the create refusals and the bucket
 * doors (the versioning door's answer included).
 */
export const BucketOptionUnavailable = {
  BackendUnsupported: "backend_unsupported",
  GatewayRelease: "gateway_release",
  CapabilitiesUnknown: "capabilities_unknown",
  RequiresVersioning: "requires_versioning",
  NotProvenOnDriver: "not_proven_on_driver",
  AuditDisabled: "audit_disabled",
} as const;
export type BucketOptionUnavailable =
  (typeof BucketOptionUnavailable)[keyof typeof BucketOptionUnavailable];

/** Converts `BucketOptionUnavailable` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketOptionUnavailableSerializer = {
  parse(json: any, path = "$"): BucketOptionUnavailable {
    return decodeString(json, path) as BucketOptionUnavailable;
  },

  serialize(value: BucketOptionUnavailable | (string & {})): any {
    return value;
  },
};
