// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type RedTeamActivityEventResponse,
  RedTeamActivityEventResponseSerializer,
} from "./redTeamActivityEventResponse.js";
/** What a running audit's agents did lately, newest last. */
export interface RedTeamRunActivityResponse {
  /** Agents seen so far, the coordinator included. */
  agents: number;
  events: RedTeamActivityEventResponse[];
  /** Distinct files read so far. */
  filesRead: number;
}

/** Converts `RedTeamRunActivityResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamRunActivityResponseSerializer = {
  parse(json: any, path = "$"): RedTeamRunActivityResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["agents", "events", "files_read"]),
      agents: decodeInteger(json["agents"], path, "agents"),
      events: decodeList(
        json["events"],
        path,
        "events",
        (item: any, p: string, i: number) =>
          RedTeamActivityEventResponseSerializer.parse(item, decodePath(p, i))
      ),
      filesRead: decodeInteger(json["files_read"], path, "files_read"),
    };
  },

  serialize(value: RedTeamRunActivityResponse): any {
    return {
      ...extraProperties(value, ["agents", "events", "filesRead"]),
      agents: value.agents,
      events: value.events.map((item: any) =>
        RedTeamActivityEventResponseSerializer.serialize(item)
      ),
      files_read: value.filesRead,
    };
  },
};
