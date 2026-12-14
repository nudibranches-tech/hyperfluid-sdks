// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type Decision, DecisionSerializer } from "./decision.js";
import { type Entity, EntitySerializer } from "./entity.js";
import { type Hook, HookSerializer } from "./hook.js";
import { type Interface, InterfaceSerializer } from "./interface.js";
import { type StateMachine, StateMachineSerializer } from "./stateMachine.js";

export interface TechnicalSpec {
  decisions?: Decision[] | undefined;
  entities?: Entity[] | undefined;
  hooks?: Hook[] | undefined;
  interfaces?: Interface[] | undefined;
  stateMachines?: StateMachine[] | undefined;
}

/** Converts `TechnicalSpec` values from (`parse`) and to (`serialize`) their JSON form. */
export const TechnicalSpecSerializer = {
  parse(json: any, path = "$"): TechnicalSpec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "decisions",
        "entities",
        "hooks",
        "interfaces",
        "state_machines",
      ]),
      decisions:
        json["decisions"] != null
          ? decodeList(
              json["decisions"],
              path,
              "decisions",
              (item: any, p: string, i: number) =>
                DecisionSerializer.parse(item, decodePath(p, i))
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
      hooks:
        json["hooks"] != null
          ? decodeList(json["hooks"], path, "hooks", (item: any, p: string, i: number) =>
              HookSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      interfaces:
        json["interfaces"] != null
          ? decodeList(
              json["interfaces"],
              path,
              "interfaces",
              (item: any, p: string, i: number) =>
                InterfaceSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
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
    };
  },

  serialize(value: TechnicalSpec): any {
    return {
      ...extraProperties(value, [
        "decisions",
        "entities",
        "hooks",
        "interfaces",
        "stateMachines",
      ]),
      decisions:
        value.decisions != null
          ? value.decisions.map((item: any) => DecisionSerializer.serialize(item))
          : undefined,
      entities:
        value.entities != null
          ? value.entities.map((item: any) => EntitySerializer.serialize(item))
          : undefined,
      hooks:
        value.hooks != null
          ? value.hooks.map((item: any) => HookSerializer.serialize(item))
          : undefined,
      interfaces:
        value.interfaces != null
          ? value.interfaces.map((item: any) => InterfaceSerializer.serialize(item))
          : undefined,
      state_machines:
        value.stateMachines != null
          ? value.stateMachines.map((item: any) => StateMachineSerializer.serialize(item))
          : undefined,
    };
  },
};
