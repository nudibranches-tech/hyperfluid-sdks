// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * The server closes a stream after its configured lifetime; the client
 * resumes after `after_seq`.
 */
export interface LogInvestigationEventReconnectVariant {
  afterSeq: number;
  kind: "reconnect";
}

/** Converts `LogInvestigationEventReconnectVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogInvestigationEventReconnectVariantSerializer = {
  parse(json: any, path = "$"): LogInvestigationEventReconnectVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["after_seq", "kind"]),
      afterSeq: decodeInteger(json["after_seq"], path, "after_seq"),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "reconnect")
          : "reconnect",
    };
  },

  serialize(value: LogInvestigationEventReconnectVariant): any {
    return {
      ...extraProperties(value, ["afterSeq", "kind"]),
      after_seq: value.afterSeq,
      kind: value.kind ?? "reconnect",
    };
  },
};
