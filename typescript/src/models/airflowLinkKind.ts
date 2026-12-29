// this file is @generated
import { decodeString } from "../decode.js";
/** The service kinds an environment may be granted egress to. */
export const AirflowLinkKind = {
  ManagedPostgreSql: "ManagedPostgreSQL",
  ContainerApp: "ContainerApp",
  Kafka: "Kafka",
  HfKeyValueCache: "HfKeyValueCache",
  Trino: "Trino",
} as const;
export type AirflowLinkKind = (typeof AirflowLinkKind)[keyof typeof AirflowLinkKind];

/** Converts `AirflowLinkKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const AirflowLinkKindSerializer = {
  parse(json: any, path = "$"): AirflowLinkKind {
    return decodeString(json, path) as AirflowLinkKind;
  },

  serialize(value: AirflowLinkKind | (string & {})): any {
    return value;
  },
};
