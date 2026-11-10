// this file is @generated
import { decodeString } from "../decode.js";
/** How the replicas of a `ContainerApp` reach one persistent volume. */
export const PersistenceAccess = {
  Exclusive: "exclusive",
  Shared: "shared",
  PerReplica: "perReplica",
} as const;
export type PersistenceAccess =
  (typeof PersistenceAccess)[keyof typeof PersistenceAccess];

/** Converts `PersistenceAccess` values from (`parse`) and to (`serialize`) their JSON form. */
export const PersistenceAccessSerializer = {
  parse(json: any, path = "$"): PersistenceAccess {
    return decodeString(json, path) as PersistenceAccess;
  },

  serialize(value: PersistenceAccess | (string & {})): any {
    return value;
  },
};
