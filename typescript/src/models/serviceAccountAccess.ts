// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import { type AccessLine, AccessLineSerializer } from "./accessLine.js";
import { type PersonRef, PersonRefSerializer } from "./personRef.js";
/** The access of a service account (ADR-0077 cycle 2, B14). */
export interface ServiceAccountAccess {
  /** Members who can use the account's credentials or change it. */
  canActAs: PersonRef[];
  /** Lines in environments the reader cannot read, counted and never listed. */
  hiddenLines: number;
  lines: AccessLine[];
}

/** Converts `ServiceAccountAccess` values from (`parse`) and to (`serialize`) their JSON form. */
export const ServiceAccountAccessSerializer = {
  parse(json: any, path = "$"): ServiceAccountAccess {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["can_act_as", "hidden_lines", "lines"]),
      canActAs: decodeList(
        json["can_act_as"],
        path,
        "can_act_as",
        (item: any, p: string, i: number) =>
          PersonRefSerializer.parse(item, decodePath(p, i))
      ),
      hiddenLines: decodeInteger(json["hidden_lines"], path, "hidden_lines"),
      lines: decodeList(json["lines"], path, "lines", (item: any, p: string, i: number) =>
        AccessLineSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ServiceAccountAccess): any {
    return {
      ...extraProperties(value, ["canActAs", "hiddenLines", "lines"]),
      can_act_as: value.canActAs.map((item: any) => PersonRefSerializer.serialize(item)),
      hidden_lines: value.hiddenLines,
      lines: value.lines.map((item: any) => AccessLineSerializer.serialize(item)),
    };
  },
};
