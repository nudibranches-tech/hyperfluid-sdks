// this file is @generated
import { decodeString } from "../decode.js";
/**
 * A product whose volumes the catalogue places. The wire form is the variant
 * name (PascalCase, no `rename_all`).
 */
export const VolumeProduct = {
  ContainerApp: "ContainerApp",
  ContainerAppShared: "ContainerAppShared",
  ManagedPostgreSql: "ManagedPostgreSQL",
  Kafka: "Kafka",
  Trino: "Trino",
  ComputeDockHome: "ComputeDockHome",
  NextflowWork: "NextflowWork",
  VirtualMachine: "VirtualMachine",
  DevWorkstation: "DevWorkstation",
  DevWorkstationOci: "DevWorkstationOci",
  CiRunner: "CiRunner",
  VirtualMachineVolume: "VirtualMachineVolume",
  CodeSession: "CodeSession",
} as const;
export type VolumeProduct = (typeof VolumeProduct)[keyof typeof VolumeProduct];

/** Converts `VolumeProduct` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeProductSerializer = {
  parse(json: any, path = "$"): VolumeProduct {
    return decodeString(json, path) as VolumeProduct;
  },

  serialize(value: VolumeProduct | (string & {})): any {
    return value;
  },
};
