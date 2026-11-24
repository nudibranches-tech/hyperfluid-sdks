// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type RedTeamFinding, RedTeamFindingSerializer } from "./redTeamFinding.js";
import { type RedTeamSeverity, RedTeamSeveritySerializer } from "./redTeamSeverity.js";
import { type Verdict, VerdictSerializer } from "./verdict.js";

export interface RedTeamFindingResponse {
  fingerprint: string;
  id: string;
  /** Absent on an `ad_hoc` run's finding. */
  identityId?: string | null | undefined;
  overallSeverity?: (RedTeamSeverity | (string & {})) | null | undefined;
  record: RedTeamFinding;
  runId: string;
  title: string;
  verdict: Verdict | (string & {});
}

/** Converts `RedTeamFindingResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamFindingResponseSerializer = {
  parse(json: any, path = "$"): RedTeamFindingResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "fingerprint",
        "id",
        "identity_id",
        "overall_severity",
        "record",
        "run_id",
        "title",
        "verdict",
      ]),
      fingerprint: decodeString(json["fingerprint"], path, "fingerprint"),
      id: decodeString(json["id"], path, "id"),
      identityId:
        json["identity_id"] != null
          ? decodeString(json["identity_id"], path, "identity_id")
          : json["identity_id"],
      overallSeverity:
        json["overall_severity"] != null
          ? RedTeamSeveritySerializer.parse(
              json["overall_severity"],
              decodePath(path, "overall_severity")
            )
          : json["overall_severity"],
      record: RedTeamFindingSerializer.parse(json["record"], decodePath(path, "record")),
      runId: decodeString(json["run_id"], path, "run_id"),
      title: decodeString(json["title"], path, "title"),
      verdict: VerdictSerializer.parse(json["verdict"], decodePath(path, "verdict")),
    };
  },

  serialize(value: RedTeamFindingResponse): any {
    return {
      ...extraProperties(value, [
        "fingerprint",
        "id",
        "identityId",
        "overallSeverity",
        "record",
        "runId",
        "title",
        "verdict",
      ]),
      fingerprint: value.fingerprint,
      id: value.id,
      identity_id: value.identityId,
      overall_severity:
        value.overallSeverity != null
          ? RedTeamSeveritySerializer.serialize(value.overallSeverity)
          : value.overallSeverity,
      record: RedTeamFindingSerializer.serialize(value.record),
      run_id: value.runId,
      title: value.title,
      verdict: VerdictSerializer.serialize(value.verdict),
    };
  },
};
