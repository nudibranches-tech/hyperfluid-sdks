// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type TaskKind, TaskKindSerializer } from "./taskKind.js";
/** One step of the Plan. Executors and statuses are not here: they change without editing the Plan. */
export interface PlanTaskDoc {
  /** Task keys that must finish first: providers before consumers. */
  dependsOn?: string[] | undefined;
  /** Item keys the Task is about. */
  items?: string[] | undefined;
  /** `t1`, `t2`…, stable for the life of the Plan. */
  key: string;
  kind: TaskKind;
  /** The node path (`shop/api`) the Task works on. */
  node: string;
  /** Where the code lives, as globs from the repository root. */
  paths?: string[] | undefined;
  title: string;
}

/** Converts `PlanTaskDoc` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlanTaskDocSerializer = {
  parse(json: any, path = "$"): PlanTaskDoc {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "depends_on",
        "items",
        "key",
        "kind",
        "node",
        "paths",
        "title",
      ]),
      dependsOn:
        json["depends_on"] != null
          ? decodeList(
              json["depends_on"],
              path,
              "depends_on",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      items:
        json["items"] != null
          ? decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
      key: decodeString(json["key"], path, "key"),
      kind: TaskKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      node: decodeString(json["node"], path, "node"),
      paths:
        json["paths"] != null
          ? decodeList(json["paths"], path, "paths", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: PlanTaskDoc): any {
    return {
      ...extraProperties(value, [
        "dependsOn",
        "items",
        "key",
        "kind",
        "node",
        "paths",
        "title",
      ]),
      depends_on: value.dependsOn,
      items: value.items,
      key: value.key,
      kind: TaskKindSerializer.serialize(value.kind),
      node: value.node,
      paths: value.paths,
      title: value.title,
    };
  },
};
