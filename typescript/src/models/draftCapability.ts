// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeList,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AccessEntry, AccessEntrySerializer } from "./accessEntry.js";
import { type Entity, EntitySerializer } from "./entity.js";
import { type Example, ExampleSerializer } from "./example.js";
import { type Hook, HookSerializer } from "./hook.js";
import { type Need, NeedSerializer } from "./need.js";
import { type Screen, ScreenSerializer } from "./screen.js";
import { type StateMachine, StateMachineSerializer } from "./stateMachine.js";
import { type YggRule, YggRuleSerializer } from "./yggRule.js";
/** A capability of a drafted Spec: a feature document. */
export interface DraftCapability {
  access?: AccessEntry[] | undefined;
  /** The data the capability keeps: its entities with their fields. */
  entities?: Entity[] | undefined;
  /** Example titles, by example id. */
  exampleTitles?: { [key: string]: string } | undefined;
  examples?: Example[] | undefined;
  /** Where the code enforces its rules. */
  hooks?: Hook[] | undefined;
  needs?: Need[] | undefined;
  purpose?: string | undefined;
  rules?: YggRule[] | undefined;
  /** The pages of the feature, with their states (ADR-0060 D14). */
  screens?: Screen[] | undefined;
  slug: string;
  /** The states the records of its entities go through, at most one per entity. */
  stateMachines?: StateMachine[] | undefined;
  title: string;
}

/** Converts `DraftCapability` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftCapabilitySerializer = {
  parse(json: any, path = "$"): DraftCapability {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access",
        "entities",
        "example_titles",
        "examples",
        "hooks",
        "needs",
        "purpose",
        "rules",
        "screens",
        "slug",
        "state_machines",
        "title",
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
      entities:
        json["entities"] != null
          ? decodeList(
              json["entities"],
              path,
              "entities",
              (item: any, p: string, i: number) =>
                EntitySerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      exampleTitles:
        json["example_titles"] != null
          ? decodeMap(
              json["example_titles"],
              path,
              "example_titles",
              (entry: any, p: string, key: string) => decodeString(entry, p, key)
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
      hooks:
        json["hooks"] != null
          ? decodeList(json["hooks"], path, "hooks", (item: any, p: string, i: number) =>
              HookSerializer.parse(item, decodePath(p, i))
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
          ? decodeString(json["purpose"], path, "purpose")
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
      slug: decodeString(json["slug"], path, "slug"),
      stateMachines:
        json["state_machines"] != null
          ? decodeList(
              json["state_machines"],
              path,
              "state_machines",
              (item: any, p: string, i: number) =>
                StateMachineSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: DraftCapability): any {
    return {
      ...extraProperties(value, [
        "access",
        "entities",
        "exampleTitles",
        "examples",
        "hooks",
        "needs",
        "purpose",
        "rules",
        "screens",
        "slug",
        "stateMachines",
        "title",
      ]),
      access:
        value.access != null
          ? value.access.map((item: any) => AccessEntrySerializer.serialize(item))
          : undefined,
      entities:
        value.entities != null
          ? value.entities.map((item: any) => EntitySerializer.serialize(item))
          : undefined,
      example_titles: value.exampleTitles,
      examples:
        value.examples != null
          ? value.examples.map((item: any) => ExampleSerializer.serialize(item))
          : undefined,
      hooks:
        value.hooks != null
          ? value.hooks.map((item: any) => HookSerializer.serialize(item))
          : undefined,
      needs:
        value.needs != null
          ? value.needs.map((item: any) => NeedSerializer.serialize(item))
          : undefined,
      purpose: value.purpose,
      rules:
        value.rules != null
          ? value.rules.map((item: any) => YggRuleSerializer.serialize(item))
          : undefined,
      screens:
        value.screens != null
          ? value.screens.map((item: any) => ScreenSerializer.serialize(item))
          : undefined,
      slug: value.slug,
      state_machines:
        value.stateMachines != null
          ? value.stateMachines.map((item: any) => StateMachineSerializer.serialize(item))
          : undefined,
      title: value.title,
    };
  },
};
