// this file is @generated
import { decodeString } from "../decode.js";

export const FlinkUpgradeModeDto = {
  Savepoint: "savepoint",
  LastState: "last_state",
  Stateless: "stateless",
} as const;
export type FlinkUpgradeModeDto =
  (typeof FlinkUpgradeModeDto)[keyof typeof FlinkUpgradeModeDto];

/** Converts `FlinkUpgradeModeDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkUpgradeModeDtoSerializer = {
  parse(json: any, path = "$"): FlinkUpgradeModeDto {
    return decodeString(json, path) as FlinkUpgradeModeDto;
  },

  serialize(value: FlinkUpgradeModeDto | (string & {})): any {
    return value;
  },
};
