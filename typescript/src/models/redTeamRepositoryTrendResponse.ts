// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type RedTeamTrendPoint,
  RedTeamTrendPointSerializer,
} from "./redTeamTrendPoint.js";
/**
 * A repository's history: its tracked runs that stored results, newest
 * first. Ad hoc runs never count (D9).
 */
export interface RedTeamRepositoryTrendResponse {
  points: RedTeamTrendPoint[];
  repositoryId: string;
}

/** Converts `RedTeamRepositoryTrendResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamRepositoryTrendResponseSerializer = {
  parse(json: any, path = "$"): RedTeamRepositoryTrendResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["points", "repository_id"]),
      points: decodeList(
        json["points"],
        path,
        "points",
        (item: any, p: string, i: number) =>
          RedTeamTrendPointSerializer.parse(item, decodePath(p, i))
      ),
      repositoryId: decodeString(json["repository_id"], path, "repository_id"),
    };
  },

  serialize(value: RedTeamRepositoryTrendResponse): any {
    return {
      ...extraProperties(value, ["points", "repositoryId"]),
      points: value.points.map((item: any) =>
        RedTeamTrendPointSerializer.serialize(item)
      ),
      repository_id: value.repositoryId,
    };
  },
};
