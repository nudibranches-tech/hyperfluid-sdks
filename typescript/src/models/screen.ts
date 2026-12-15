// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ScreenState, ScreenStateSerializer } from "./screenState.js";
/**
 * A page of the product with its states (`s<n>`, shown S-n). The fields after `actions` came with
 * ADR-0060 D14: each is skipped when empty, so a v1 Screen keeps its hash and its approvals.
 */
export interface Screen {
  /** `create`, `update` or a transition of the entity. */
  actions?: string[] | undefined;
  /** The entity it shows, when it shows one. */
  entity?: string | null | undefined;
  /** Field ids of the entity. */
  fields?: string[] | undefined;
  id: string;
  /** What is where, the emphasis, the density: at most 500 characters. */
  look?: string | null | undefined;
  /** Where it is in the app (`/batches/{id}`). */
  path?: string | null | undefined;
  purpose?: string | undefined;
  /** The Role ids it is for. */
  roles?: string[] | undefined;
  /** The Need, Example, Access and Rule ids it serves. */
  serves?: string[] | undefined;
  states?: ScreenState[] | undefined;
  title: string;
  /** The widths it is rendered at; none written reads from its Roles' devices. */
  widths?: number[] | undefined;
}

/** Converts `Screen` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScreenSerializer = {
  parse(json: any, path = "$"): Screen {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actions",
        "entity",
        "fields",
        "id",
        "look",
        "path",
        "purpose",
        "roles",
        "serves",
        "states",
        "title",
        "widths",
      ]),
      actions:
        json["actions"] != null
          ? decodeList(
              json["actions"],
              path,
              "actions",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      entity:
        json["entity"] != null
          ? decodeString(json["entity"], path, "entity")
          : json["entity"],
      fields:
        json["fields"] != null
          ? decodeList(
              json["fields"],
              path,
              "fields",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      id: decodeString(json["id"], path, "id"),
      look:
        json["look"] != null ? decodeString(json["look"], path, "look") : json["look"],
      path:
        json["path"] != null ? decodeString(json["path"], path, "path") : json["path"],
      purpose:
        json["purpose"] != null
          ? decodeString(json["purpose"], path, "purpose")
          : undefined,
      roles:
        json["roles"] != null
          ? decodeList(json["roles"], path, "roles", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
      serves:
        json["serves"] != null
          ? decodeList(
              json["serves"],
              path,
              "serves",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      states:
        json["states"] != null
          ? decodeList(
              json["states"],
              path,
              "states",
              (item: any, p: string, i: number) =>
                ScreenStateSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      title: decodeString(json["title"], path, "title"),
      widths:
        json["widths"] != null
          ? decodeList(
              json["widths"],
              path,
              "widths",
              (item: any, p: string, i: number) => decodeInteger(item, p, i)
            )
          : undefined,
    };
  },

  serialize(value: Screen): any {
    return {
      ...extraProperties(value, [
        "actions",
        "entity",
        "fields",
        "id",
        "look",
        "path",
        "purpose",
        "roles",
        "serves",
        "states",
        "title",
        "widths",
      ]),
      actions: value.actions,
      entity: value.entity,
      fields: value.fields,
      id: value.id,
      look: value.look,
      path: value.path,
      purpose: value.purpose,
      roles: value.roles,
      serves: value.serves,
      states:
        value.states != null
          ? value.states.map((item: any) => ScreenStateSerializer.serialize(item))
          : undefined,
      title: value.title,
      widths: value.widths,
    };
  },
};
