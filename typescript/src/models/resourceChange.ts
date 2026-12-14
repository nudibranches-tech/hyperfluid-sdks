// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type DeltaOp, DeltaOpSerializer } from "./deltaOp.js";
import { type YggResourceKind, YggResourceKindSerializer } from "./yggResourceKind.js";
/** A resource the version adds, removes, or whose model now resolves to another one. */
export interface ResourceChange {
  /** A model served by an outside provider. */
  external?: boolean | null | undefined;
  id: string;
  kind: YggResourceKind | (string & {});
  /** The model it resolves to with the organization's offer. */
  model?: string | null | undefined;
  /** The monthly ceiling of a model's key in Production, in credits; absent for anything else. */
  monthlyCredits?: number | null | undefined;
  op: DeltaOp | (string & {});
  /** What a model is for (`chat`, `ocr`...). */
  purpose?: string | null | undefined;
}

/** Converts `ResourceChange` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceChangeSerializer = {
  parse(json: any, path = "$"): ResourceChange {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "external",
        "id",
        "kind",
        "model",
        "monthly_credits",
        "op",
        "purpose",
      ]),
      external:
        json["external"] != null
          ? decodeBoolean(json["external"], path, "external")
          : json["external"],
      id: decodeString(json["id"], path, "id"),
      kind: YggResourceKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      monthlyCredits:
        json["monthly_credits"] != null
          ? decodeInteger(json["monthly_credits"], path, "monthly_credits")
          : json["monthly_credits"],
      op: DeltaOpSerializer.parse(json["op"], decodePath(path, "op")),
      purpose:
        json["purpose"] != null
          ? decodeString(json["purpose"], path, "purpose")
          : json["purpose"],
    };
  },

  serialize(value: ResourceChange): any {
    return {
      ...extraProperties(value, [
        "external",
        "id",
        "kind",
        "model",
        "monthlyCredits",
        "op",
        "purpose",
      ]),
      external: value.external,
      id: value.id,
      kind: YggResourceKindSerializer.serialize(value.kind),
      model: value.model,
      monthly_credits: value.monthlyCredits,
      op: DeltaOpSerializer.serialize(value.op),
      purpose: value.purpose,
    };
  },
};
