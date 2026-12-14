// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type PartDecl, PartDeclSerializer } from "./partDecl.js";
import { type Spec, SpecSerializer } from "./spec.js";
/** A part with the Spec it holds. */
export interface PartView {
  part: PartDecl;
  spec: Spec;
}

/** Converts `PartView` values from (`parse`) and to (`serialize`) their JSON form. */
export const PartViewSerializer = {
  parse(json: any, path = "$"): PartView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["part", "spec"]),
      part: PartDeclSerializer.parse(json["part"], decodePath(path, "part")),
      spec: SpecSerializer.parse(json["spec"], decodePath(path, "spec")),
    };
  },

  serialize(value: PartView): any {
    return {
      ...extraProperties(value, ["part", "spec"]),
      part: PartDeclSerializer.serialize(value.part),
      spec: SpecSerializer.serialize(value.spec),
    };
  },
};
