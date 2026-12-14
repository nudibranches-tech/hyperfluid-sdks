// this file is @generated
import { decodeString } from "../decode.js";
/** Where a fact was read. */
export const FactSource = {
  Settings: "settings",
  Spec: "spec",
  Dockerfile: "dockerfile",
  Migrations: "migrations",
  Template: "template",
  Release: "release",
  Platform: "platform",
} as const;
export type FactSource = (typeof FactSource)[keyof typeof FactSource];

/** Converts `FactSource` values from (`parse`) and to (`serialize`) their JSON form. */
export const FactSourceSerializer = {
  parse(json: any, path = "$"): FactSource {
    return decodeString(json, path) as FactSource;
  },

  serialize(value: FactSource | (string & {})): any {
    return value;
  },
};
