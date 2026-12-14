// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type DraftSpec, DraftSpecSerializer } from "./draftSpec.js";
import { type NextVersion, NextVersionSerializer } from "./nextVersion.js";
import { type ReleaseMode, ReleaseModeSerializer } from "./releaseMode.js";
/** What a new product starts from (ADR-0060 D13.2, the v4 journey's New product). */
export interface NodeSeed {
  /**
   * The later versions the person chose not to build yet ("Choose a first version"): kept with
   * the product, out of its Spec, until they ask for them. `spec.versions` holds the version
   * built now, whose needs become the product's resources.
   */
  nextVersions?: NextVersion[] | undefined;
  releaseMode?: ReleaseMode | null | undefined;
  spec: DraftSpec;
  /**
   * The reference design: `internal-web-app-python-v3`, the only one offered, and the default
   * when absent; any other is refused.
   */
  template?: string | null | undefined;
}

/** Converts `NodeSeed` values from (`parse`) and to (`serialize`) their JSON form. */
export const NodeSeedSerializer = {
  parse(json: any, path = "$"): NodeSeed {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["next_versions", "release_mode", "spec", "template"]),
      nextVersions:
        json["next_versions"] != null
          ? decodeList(
              json["next_versions"],
              path,
              "next_versions",
              (item: any, p: string, i: number) =>
                NextVersionSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      releaseMode:
        json["release_mode"] != null
          ? ReleaseModeSerializer.parse(
              json["release_mode"],
              decodePath(path, "release_mode")
            )
          : json["release_mode"],
      spec: DraftSpecSerializer.parse(json["spec"], decodePath(path, "spec")),
      template:
        json["template"] != null
          ? decodeString(json["template"], path, "template")
          : json["template"],
    };
  },

  serialize(value: NodeSeed): any {
    return {
      ...extraProperties(value, ["nextVersions", "releaseMode", "spec", "template"]),
      next_versions:
        value.nextVersions != null
          ? value.nextVersions.map((item: any) => NextVersionSerializer.serialize(item))
          : undefined,
      release_mode:
        value.releaseMode != null
          ? ReleaseModeSerializer.serialize(value.releaseMode)
          : value.releaseMode,
      spec: DraftSpecSerializer.serialize(value.spec),
      template: value.template,
    };
  },
};
