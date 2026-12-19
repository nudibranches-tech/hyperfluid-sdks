// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** The resume messages the session's agent has read the decisions of. */
export interface AcknowledgeCodeAccessAsksRequest {
  /** `resume_id`s of the asks whose decisions the agent read itself. */
  resumeIds: string[];
}

/** Converts `AcknowledgeCodeAccessAsksRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AcknowledgeCodeAccessAsksRequestSerializer = {
  parse(json: any, path = "$"): AcknowledgeCodeAccessAsksRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["resume_ids"]),
      resumeIds: decodeList(
        json["resume_ids"],
        path,
        "resume_ids",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: AcknowledgeCodeAccessAsksRequest): any {
    return {
      ...extraProperties(value, ["resumeIds"]),
      resume_ids: value.resumeIds,
    };
  },
};
