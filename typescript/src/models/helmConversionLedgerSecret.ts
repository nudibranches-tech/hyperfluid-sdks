// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type HelmConversionObjectRef,
  HelmConversionObjectRefSerializer,
} from "./helmConversionObjectRef.js";

export interface HelmConversionLedgerSecret {
  keys: string[];
  name: string;
  usedBy: HelmConversionObjectRef[];
}

/** Converts `HelmConversionLedgerSecret` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionLedgerSecretSerializer = {
  parse(json: any, path = "$"): HelmConversionLedgerSecret {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["keys", "name", "used_by"]),
      keys: decodeList(json["keys"], path, "keys", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      name: decodeString(json["name"], path, "name"),
      usedBy: decodeList(
        json["used_by"],
        path,
        "used_by",
        (item: any, p: string, i: number) =>
          HelmConversionObjectRefSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: HelmConversionLedgerSecret): any {
    return {
      ...extraProperties(value, ["keys", "name", "usedBy"]),
      keys: value.keys,
      name: value.name,
      used_by: value.usedBy.map((item: any) =>
        HelmConversionObjectRefSerializer.serialize(item)
      ),
    };
  },
};
