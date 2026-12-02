// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type HelmConversionObjectRef,
  HelmConversionObjectRefSerializer,
} from "./helmConversionObjectRef.js";

export interface HelmConversionMaskedValue {
  pointer: string;
  source: HelmConversionObjectRef;
}

/** Converts `HelmConversionMaskedValue` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionMaskedValueSerializer = {
  parse(json: any, path = "$"): HelmConversionMaskedValue {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["pointer", "source"]),
      pointer: decodeString(json["pointer"], path, "pointer"),
      source: HelmConversionObjectRefSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
    };
  },

  serialize(value: HelmConversionMaskedValue): any {
    return {
      ...extraProperties(value, ["pointer", "source"]),
      pointer: value.pointer,
      source: HelmConversionObjectRefSerializer.serialize(value.source),
    };
  },
};
