// this file is @generated
import { decodeString } from "../decode.js";
/**
 * A product whose workloads are placed. The wire form is the variant name
 * (PascalCase, no `rename_all`), like `VolumeProduct`.
 */
export const PlacementProduct = {
  VirtualMachine: "VirtualMachine",
  DevWorkstation: "DevWorkstation",
  ContainerApp: "ContainerApp",
  ManagedPostgreSql: "ManagedPostgreSQL",
  CodeSession: "CodeSession",
} as const;
export type PlacementProduct = (typeof PlacementProduct)[keyof typeof PlacementProduct];

/** Converts `PlacementProduct` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlacementProductSerializer = {
  parse(json: any, path = "$"): PlacementProduct {
    return decodeString(json, path) as PlacementProduct;
  },

  serialize(value: PlacementProduct | (string & {})): any {
    return value;
  },
};
