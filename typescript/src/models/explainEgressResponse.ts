// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ExplainVerdictDto,
  ExplainVerdictDtoSerializer,
} from "./explainVerdictDto.js";

export interface ExplainEgressResponse {
  destination: string;
  verdict: ExplainVerdictDto | (string & {});
}

/** Converts `ExplainEgressResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExplainEgressResponseSerializer = {
  parse(json: any, path = "$"): ExplainEgressResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["destination", "verdict"]),
      destination: decodeString(json["destination"], path, "destination"),
      verdict: ExplainVerdictDtoSerializer.parse(
        json["verdict"],
        decodePath(path, "verdict")
      ),
    };
  },

  serialize(value: ExplainEgressResponse): any {
    return {
      ...extraProperties(value, ["destination", "verdict"]),
      destination: value.destination,
      verdict: ExplainVerdictDtoSerializer.serialize(value.verdict),
    };
  },
};
