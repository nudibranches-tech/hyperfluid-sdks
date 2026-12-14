// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** A Task of the Plan being written. */
export interface DraftEventTaskVariant {
  dependsOn: string[];
  /** `ai` for a Task the Builder runs. */
  executor: string;
  key: string;
  node: string;
  title: string;
  type: "task";
}

/** Converts `DraftEventTaskVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftEventTaskVariantSerializer = {
  parse(json: any, path = "$"): DraftEventTaskVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "depends_on",
        "executor",
        "key",
        "node",
        "title",
        "type",
      ]),
      dependsOn: decodeList(
        json["depends_on"],
        path,
        "depends_on",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      executor: decodeString(json["executor"], path, "executor"),
      key: decodeString(json["key"], path, "key"),
      node: decodeString(json["node"], path, "node"),
      title: decodeString(json["title"], path, "title"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "task")
          : "task",
    };
  },

  serialize(value: DraftEventTaskVariant): any {
    return {
      ...extraProperties(value, [
        "dependsOn",
        "executor",
        "key",
        "node",
        "title",
        "type",
      ]),
      depends_on: value.dependsOn,
      executor: value.executor,
      key: value.key,
      node: value.node,
      title: value.title,
      type: value.type ?? "task",
    };
  },
};
