// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ChangeKind, ChangeKindSerializer } from "./changeKind.js";
import { type ChangeStatus, ChangeStatusSerializer } from "./changeStatus.js";
import { type YggNextAction, YggNextActionSerializer } from "./yggNextAction.js";
/** A Change in a line, with its next action. */
export interface ChangeSummary {
  id: string;
  kind: ChangeKind | (string & {});
  next: YggNextAction;
  number: number;
  status: ChangeStatus | (string & {});
  title: string;
}

/** Converts `ChangeSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChangeSummarySerializer = {
  parse(json: any, path = "$"): ChangeSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "kind", "next", "number", "status", "title"]),
      id: decodeString(json["id"], path, "id"),
      kind: ChangeKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      next: YggNextActionSerializer.parse(json["next"], decodePath(path, "next")),
      number: decodeInteger(json["number"], path, "number"),
      status: ChangeStatusSerializer.parse(json["status"], decodePath(path, "status")),
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: ChangeSummary): any {
    return {
      ...extraProperties(value, ["id", "kind", "next", "number", "status", "title"]),
      id: value.id,
      kind: ChangeKindSerializer.serialize(value.kind),
      next: YggNextActionSerializer.serialize(value.next),
      number: value.number,
      status: ChangeStatusSerializer.serialize(value.status),
      title: value.title,
    };
  },
};
