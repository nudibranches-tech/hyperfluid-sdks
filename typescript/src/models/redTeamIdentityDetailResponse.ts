// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type RedTeamFindingResponse,
  RedTeamFindingResponseSerializer,
} from "./redTeamFindingResponse.js";
import {
  type RedTeamIdentityResponse,
  RedTeamIdentityResponseSerializer,
} from "./redTeamIdentityResponse.js";

export interface RedTeamIdentityDetailResponse {
  identity: RedTeamIdentityResponse;
  /**
   * The identity's record in every tracked run that reported it, newest
   * first.
   */
  occurrences: RedTeamFindingResponse[];
}

/** Converts `RedTeamIdentityDetailResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamIdentityDetailResponseSerializer = {
  parse(json: any, path = "$"): RedTeamIdentityDetailResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["identity", "occurrences"]),
      identity: RedTeamIdentityResponseSerializer.parse(
        json["identity"],
        decodePath(path, "identity")
      ),
      occurrences: decodeList(
        json["occurrences"],
        path,
        "occurrences",
        (item: any, p: string, i: number) =>
          RedTeamFindingResponseSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: RedTeamIdentityDetailResponse): any {
    return {
      ...extraProperties(value, ["identity", "occurrences"]),
      identity: RedTeamIdentityResponseSerializer.serialize(value.identity),
      occurrences: value.occurrences.map((item: any) =>
        RedTeamFindingResponseSerializer.serialize(item)
      ),
    };
  },
};
