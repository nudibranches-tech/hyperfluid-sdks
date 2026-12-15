// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type CapabilityView, CapabilityViewSerializer } from "./capabilityView.js";
import { type Edge, EdgeSerializer } from "./edge.js";
import { type ExampleState, ExampleStateSerializer } from "./exampleState.js";
import { type Interface, InterfaceSerializer } from "./interface.js";
import { type ItemOrigin, ItemOriginSerializer } from "./itemOrigin.js";
import { type ItemRecord, ItemRecordSerializer } from "./itemRecord.js";
import { type PartView, PartViewSerializer } from "./partView.js";
import { type Resource, ResourceSerializer } from "./resource.js";
import { type Spec, SpecSerializer } from "./spec.js";
import { type SpecFile, SpecFileSerializer } from "./specFile.js";
/** The Spec of a product at one commit, read from its repository. */
export interface SpecView {
  capabilities: CapabilityView[];
  /** The commit the Spec was read at. */
  commitSha: string;
  /**
   * Where the Parts `yggdrasil.yaml` builds and the Parts `nodes.yaml` declares differ, one line
   * each (`parts_drift`). Shown beside the Spec; it never blocks a Change.
   */
  drift: string[];
  edges: Edge[];
  /** What the runs of Preview say about each Example: only a run the console made makes one Checked. */
  examples: ExampleState[];
  files: SpecFile[];
  interfaces: Interface[];
  /** Everything wrong in the files. */
  issues: string[];
  /**
   * Every item of the Spec with the file it is written in: what lets a reader group the items
   * by capability (a capability's `spec_path` and `technical_path` are those files).
   */
  items: ItemRecord[];
  /** Where each item comes from: the versions that added and changed it, and since which release. */
  origins: ItemOrigin[];
  parts: PartView[];
  resources: Resource[];
  spec: Spec;
  specHash: string;
  /** The Spec version of `main` at that commit; absent for the head of a Change's branch. */
  version?: number | null | undefined;
  /** The Spec versions the product records, oldest first: the ones a reader may open. */
  versions: number[];
}

/** Converts `SpecView` values from (`parse`) and to (`serialize`) their JSON form. */
export const SpecViewSerializer = {
  parse(json: any, path = "$"): SpecView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "capabilities",
        "commit_sha",
        "drift",
        "edges",
        "examples",
        "files",
        "interfaces",
        "issues",
        "items",
        "origins",
        "parts",
        "resources",
        "spec",
        "spec_hash",
        "version",
        "versions",
      ]),
      capabilities: decodeList(
        json["capabilities"],
        path,
        "capabilities",
        (item: any, p: string, i: number) =>
          CapabilityViewSerializer.parse(item, decodePath(p, i))
      ),
      commitSha: decodeString(json["commit_sha"], path, "commit_sha"),
      drift: decodeList(json["drift"], path, "drift", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      edges: decodeList(json["edges"], path, "edges", (item: any, p: string, i: number) =>
        EdgeSerializer.parse(item, decodePath(p, i))
      ),
      examples: decodeList(
        json["examples"],
        path,
        "examples",
        (item: any, p: string, i: number) =>
          ExampleStateSerializer.parse(item, decodePath(p, i))
      ),
      files: decodeList(json["files"], path, "files", (item: any, p: string, i: number) =>
        SpecFileSerializer.parse(item, decodePath(p, i))
      ),
      interfaces: decodeList(
        json["interfaces"],
        path,
        "interfaces",
        (item: any, p: string, i: number) =>
          InterfaceSerializer.parse(item, decodePath(p, i))
      ),
      issues: decodeList(
        json["issues"],
        path,
        "issues",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        ItemRecordSerializer.parse(item, decodePath(p, i))
      ),
      origins: decodeList(
        json["origins"],
        path,
        "origins",
        (item: any, p: string, i: number) =>
          ItemOriginSerializer.parse(item, decodePath(p, i))
      ),
      parts: decodeList(json["parts"], path, "parts", (item: any, p: string, i: number) =>
        PartViewSerializer.parse(item, decodePath(p, i))
      ),
      resources: decodeList(
        json["resources"],
        path,
        "resources",
        (item: any, p: string, i: number) =>
          ResourceSerializer.parse(item, decodePath(p, i))
      ),
      spec: SpecSerializer.parse(json["spec"], decodePath(path, "spec")),
      specHash: decodeString(json["spec_hash"], path, "spec_hash"),
      version:
        json["version"] != null
          ? decodeInteger(json["version"], path, "version")
          : json["version"],
      versions: decodeList(
        json["versions"],
        path,
        "versions",
        (item: any, p: string, i: number) => decodeInteger(item, p, i)
      ),
    };
  },

  serialize(value: SpecView): any {
    return {
      ...extraProperties(value, [
        "capabilities",
        "commitSha",
        "drift",
        "edges",
        "examples",
        "files",
        "interfaces",
        "issues",
        "items",
        "origins",
        "parts",
        "resources",
        "spec",
        "specHash",
        "version",
        "versions",
      ]),
      capabilities: value.capabilities.map((item: any) =>
        CapabilityViewSerializer.serialize(item)
      ),
      commit_sha: value.commitSha,
      drift: value.drift,
      edges: value.edges.map((item: any) => EdgeSerializer.serialize(item)),
      examples: value.examples.map((item: any) => ExampleStateSerializer.serialize(item)),
      files: value.files.map((item: any) => SpecFileSerializer.serialize(item)),
      interfaces: value.interfaces.map((item: any) =>
        InterfaceSerializer.serialize(item)
      ),
      issues: value.issues,
      items: value.items.map((item: any) => ItemRecordSerializer.serialize(item)),
      origins: value.origins.map((item: any) => ItemOriginSerializer.serialize(item)),
      parts: value.parts.map((item: any) => PartViewSerializer.serialize(item)),
      resources: value.resources.map((item: any) => ResourceSerializer.serialize(item)),
      spec: SpecSerializer.serialize(value.spec),
      spec_hash: value.specHash,
      version: value.version,
      versions: value.versions,
    };
  },
};
