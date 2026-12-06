// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ClassSource, ClassSourceSerializer } from "./classSource.js";
import { type ModelOwner, ModelOwnerSerializer } from "./modelOwner.js";
/** The service class the organization gets on one model (D8). */
export interface ModelServiceClass {
  /**
   * The model's policy has a `priority` block, so classes are in force on
   * it. False: the gateway applies no class and serves in arrival order.
   */
  classApplies: boolean;
  model: string;
  owner: ModelOwner | (string & {});
  /** Reserved slots listed for the organization on this model, cluster-wide. */
  reservedSlots?: number | null | undefined;
  serviceClass: string;
  source: ClassSource | (string & {});
}

/** Converts `ModelServiceClass` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelServiceClassSerializer = {
  parse(json: any, path = "$"): ModelServiceClass {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "class_applies",
        "model",
        "owner",
        "reserved_slots",
        "service_class",
        "source",
      ]),
      classApplies: decodeBoolean(json["class_applies"], path, "class_applies"),
      model: decodeString(json["model"], path, "model"),
      owner: ModelOwnerSerializer.parse(json["owner"], decodePath(path, "owner")),
      reservedSlots:
        json["reserved_slots"] != null
          ? decodeInteger(json["reserved_slots"], path, "reserved_slots")
          : json["reserved_slots"],
      serviceClass: decodeString(json["service_class"], path, "service_class"),
      source: ClassSourceSerializer.parse(json["source"], decodePath(path, "source")),
    };
  },

  serialize(value: ModelServiceClass): any {
    return {
      ...extraProperties(value, [
        "classApplies",
        "model",
        "owner",
        "reservedSlots",
        "serviceClass",
        "source",
      ]),
      class_applies: value.classApplies,
      model: value.model,
      owner: ModelOwnerSerializer.serialize(value.owner),
      reserved_slots: value.reservedSlots,
      service_class: value.serviceClass,
      source: ClassSourceSerializer.serialize(value.source),
    };
  },
};
