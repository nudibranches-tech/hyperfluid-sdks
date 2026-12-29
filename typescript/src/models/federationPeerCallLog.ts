// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type AuditPhase, AuditPhaseSerializer } from "./auditPhase.js";
import { type PeerCallReport, PeerCallReportSerializer } from "./peerCallReport.js";
/** One record of a call with a federation peer. */
export interface FederationPeerCallLog {
  call: PeerCallReport;
  callId: string;
  phase: AuditPhase | (string & {});
  /**
   * Derived from the call and the phase: writing the same moment of the same
   * call twice leaves one record.
   */
  recordId: string;
  /** How many refusals the record stands for; 1 otherwise. */
  repeated: number;
  /** The peer's federation id, `unknown` when no signature vouched for it. */
  resourceId: string;
}

/** Converts `FederationPeerCallLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const FederationPeerCallLogSerializer = {
  parse(json: any, path = "$"): FederationPeerCallLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "call",
        "call_id",
        "phase",
        "record_id",
        "repeated",
        "resource_id",
      ]),
      call: PeerCallReportSerializer.parse(json["call"], decodePath(path, "call")),
      callId: decodeString(json["call_id"], path, "call_id"),
      phase: AuditPhaseSerializer.parse(json["phase"], decodePath(path, "phase")),
      recordId: decodeString(json["record_id"], path, "record_id"),
      repeated: decodeInteger(json["repeated"], path, "repeated"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
    };
  },

  serialize(value: FederationPeerCallLog): any {
    return {
      ...extraProperties(value, [
        "call",
        "callId",
        "phase",
        "recordId",
        "repeated",
        "resourceId",
      ]),
      call: PeerCallReportSerializer.serialize(value.call),
      call_id: value.callId,
      phase: AuditPhaseSerializer.serialize(value.phase),
      record_id: value.recordId,
      repeated: value.repeated,
      resource_id: value.resourceId,
    };
  },
};
