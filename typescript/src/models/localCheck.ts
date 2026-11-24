// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type CheckMethod, CheckMethodSerializer } from "./checkMethod.js";

export interface LocalCheck {
  agentId: string;
  /** Always `null` in v1 (`method: "source"`); serialized as `null`. */
  artifact?: string | null | undefined;
  invariant: string;
  method: CheckMethod | (string & {});
  result: string;
  reviewedPaths: string[];
}

/** Converts `LocalCheck` values from (`parse`) and to (`serialize`) their JSON form. */
export const LocalCheckSerializer = {
  parse(json: any, path = "$"): LocalCheck {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "agent_id",
        "artifact",
        "invariant",
        "method",
        "result",
        "reviewed_paths",
      ]),
      agentId: decodeString(json["agent_id"], path, "agent_id"),
      artifact:
        json["artifact"] != null
          ? decodeString(json["artifact"], path, "artifact")
          : json["artifact"],
      invariant: decodeString(json["invariant"], path, "invariant"),
      method: CheckMethodSerializer.parse(json["method"], decodePath(path, "method")),
      result: decodeString(json["result"], path, "result"),
      reviewedPaths: decodeList(
        json["reviewed_paths"],
        path,
        "reviewed_paths",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: LocalCheck): any {
    return {
      ...extraProperties(value, [
        "agentId",
        "artifact",
        "invariant",
        "method",
        "result",
        "reviewedPaths",
      ]),
      agent_id: value.agentId,
      artifact: value.artifact,
      invariant: value.invariant,
      method: CheckMethodSerializer.serialize(value.method),
      result: value.result,
      reviewed_paths: value.reviewedPaths,
    };
  },
};
