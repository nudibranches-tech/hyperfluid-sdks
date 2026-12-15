// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type YggRuleCondition, YggRuleConditionSerializer } from "./yggRuleCondition.js";
/**
 * The fact that made a rule fire, with the items of the new version it is about: the parts,
 * resources or models that are new or changed, the cost, nothing for a yes/no fact.
 */
export interface FactHeld {
  condition: YggRuleCondition;
  items: string[];
}

/** Converts `FactHeld` values from (`parse`) and to (`serialize`) their JSON form. */
export const FactHeldSerializer = {
  parse(json: any, path = "$"): FactHeld {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["condition", "items"]),
      condition: YggRuleConditionSerializer.parse(
        json["condition"],
        decodePath(path, "condition")
      ),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
    };
  },

  serialize(value: FactHeld): any {
    return {
      ...extraProperties(value, ["condition", "items"]),
      condition: YggRuleConditionSerializer.serialize(value.condition),
      items: value.items,
    };
  },
};
