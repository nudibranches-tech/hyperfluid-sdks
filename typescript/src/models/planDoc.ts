// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type DataChange, DataChangeSerializer } from "./dataChange.js";
import { type PlanEdge, PlanEdgeSerializer } from "./planEdge.js";
import { type PlanTaskDoc, PlanTaskDocSerializer } from "./planTaskDoc.js";
import { type Touched, TouchedSerializer } from "./touched.js";
/** The hashed Plan. */
export interface PlanDoc {
  changeSlug: string;
  data: DataChange[];
  edges: PlanEdge[];
  tasks: PlanTaskDoc[];
  touched: Touched[];
  v: number;
}

/** Converts `PlanDoc` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlanDocSerializer = {
  parse(json: any, path = "$"): PlanDoc {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["change_slug", "data", "edges", "tasks", "touched", "v"]),
      changeSlug: decodeString(json["change_slug"], path, "change_slug"),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        DataChangeSerializer.parse(item, decodePath(p, i))
      ),
      edges: decodeList(json["edges"], path, "edges", (item: any, p: string, i: number) =>
        PlanEdgeSerializer.parse(item, decodePath(p, i))
      ),
      tasks: decodeList(json["tasks"], path, "tasks", (item: any, p: string, i: number) =>
        PlanTaskDocSerializer.parse(item, decodePath(p, i))
      ),
      touched: decodeList(
        json["touched"],
        path,
        "touched",
        (item: any, p: string, i: number) =>
          TouchedSerializer.parse(item, decodePath(p, i))
      ),
      v: decodeInteger(json["v"], path, "v"),
    };
  },

  serialize(value: PlanDoc): any {
    return {
      ...extraProperties(value, ["changeSlug", "data", "edges", "tasks", "touched", "v"]),
      change_slug: value.changeSlug,
      data: value.data.map((item: any) => DataChangeSerializer.serialize(item)),
      edges: value.edges.map((item: any) => PlanEdgeSerializer.serialize(item)),
      tasks: value.tasks.map((item: any) => PlanTaskDocSerializer.serialize(item)),
      touched: value.touched.map((item: any) => TouchedSerializer.serialize(item)),
      v: value.v,
    };
  },
};
