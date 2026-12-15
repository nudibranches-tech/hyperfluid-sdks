// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type AccessEntry, AccessEntrySerializer } from "./accessEntry.js";
import { type Example, ExampleSerializer } from "./example.js";
import { type Need, NeedSerializer } from "./need.js";
import { type Purpose, PurposeSerializer } from "./purpose.js";
import { type Screen, ScreenSerializer } from "./screen.js";
import { type YggRule, YggRuleSerializer } from "./yggRule.js";

export interface FunctionalSpec {
  access?: AccessEntry[] | undefined;
  examples?: Example[] | undefined;
  needs?: Need[] | undefined;
  purpose?: Purpose | undefined;
  rules?: YggRule[] | undefined;
  screens?: Screen[] | undefined;
}

/** Converts `FunctionalSpec` values from (`parse`) and to (`serialize`) their JSON form. */
export const FunctionalSpecSerializer = {
  parse(json: any, path = "$"): FunctionalSpec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access",
        "examples",
        "needs",
        "purpose",
        "rules",
        "screens",
      ]),
      access:
        json["access"] != null
          ? decodeList(
              json["access"],
              path,
              "access",
              (item: any, p: string, i: number) =>
                AccessEntrySerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      examples:
        json["examples"] != null
          ? decodeList(
              json["examples"],
              path,
              "examples",
              (item: any, p: string, i: number) =>
                ExampleSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      needs:
        json["needs"] != null
          ? decodeList(json["needs"], path, "needs", (item: any, p: string, i: number) =>
              NeedSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      purpose:
        json["purpose"] != null
          ? PurposeSerializer.parse(json["purpose"], decodePath(path, "purpose"))
          : undefined,
      rules:
        json["rules"] != null
          ? decodeList(json["rules"], path, "rules", (item: any, p: string, i: number) =>
              YggRuleSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      screens:
        json["screens"] != null
          ? decodeList(
              json["screens"],
              path,
              "screens",
              (item: any, p: string, i: number) =>
                ScreenSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
    };
  },

  serialize(value: FunctionalSpec): any {
    return {
      ...extraProperties(value, [
        "access",
        "examples",
        "needs",
        "purpose",
        "rules",
        "screens",
      ]),
      access:
        value.access != null
          ? value.access.map((item: any) => AccessEntrySerializer.serialize(item))
          : undefined,
      examples:
        value.examples != null
          ? value.examples.map((item: any) => ExampleSerializer.serialize(item))
          : undefined,
      needs:
        value.needs != null
          ? value.needs.map((item: any) => NeedSerializer.serialize(item))
          : undefined,
      purpose:
        value.purpose != null ? PurposeSerializer.serialize(value.purpose) : undefined,
      rules:
        value.rules != null
          ? value.rules.map((item: any) => YggRuleSerializer.serialize(item))
          : undefined,
      screens:
        value.screens != null
          ? value.screens.map((item: any) => ScreenSerializer.serialize(item))
          : undefined,
    };
  },
};
