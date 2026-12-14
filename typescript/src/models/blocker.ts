// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type Assignee, AssigneeSerializer } from "./assignee.js";
/** What stops the next step before anyone presses it, with whom to ask. */
export interface Blocker {
  ask?: Assignee[] | undefined;
  /**
   * `feature_missing`, `workstation_permission_missing`, `runner_permission_missing`, `model_not_configured`,
   * `branch_unprotected`, `item_conflict`…
   */
  code: string;
  /** The plain sentence the Change shows. */
  text: string;
}

/** Converts `Blocker` values from (`parse`) and to (`serialize`) their JSON form. */
export const BlockerSerializer = {
  parse(json: any, path = "$"): Blocker {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["ask", "code", "text"]),
      ask:
        json["ask"] != null
          ? decodeList(json["ask"], path, "ask", (item: any, p: string, i: number) =>
              AssigneeSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      code: decodeString(json["code"], path, "code"),
      text: decodeString(json["text"], path, "text"),
    };
  },

  serialize(value: Blocker): any {
    return {
      ...extraProperties(value, ["ask", "code", "text"]),
      ask:
        value.ask != null
          ? value.ask.map((item: any) => AssigneeSerializer.serialize(item))
          : undefined,
      code: value.code,
      text: value.text,
    };
  },
};
