// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ConfigKeyView, ConfigKeyViewSerializer } from "./configKeyView.js";
import { type Removal, RemovalSerializer } from "./removal.js";
import { type YggResourceKind, YggResourceKindSerializer } from "./yggResourceKind.js";
/** One kind of the registry, as a person adding a resource reads it. */
export interface ResourceKindView {
  /** An existing organization resource may be attached instead of having one made. */
  attachable: boolean;
  config: ConfigKeyView[];
  /** The organization feature it needs, by its name, when one does. */
  feature?: string | null | undefined;
  kind: YggResourceKind | (string & {});
  /** The organization has what the kind needs: a resource of it may be added. */
  offered: boolean;
  removal: Removal | (string & {});
  summary: string;
}

/** Converts `ResourceKindView` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceKindViewSerializer = {
  parse(json: any, path = "$"): ResourceKindView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "attachable",
        "config",
        "feature",
        "kind",
        "offered",
        "removal",
        "summary",
      ]),
      attachable: decodeBoolean(json["attachable"], path, "attachable"),
      config: decodeList(
        json["config"],
        path,
        "config",
        (item: any, p: string, i: number) =>
          ConfigKeyViewSerializer.parse(item, decodePath(p, i))
      ),
      feature:
        json["feature"] != null
          ? decodeString(json["feature"], path, "feature")
          : json["feature"],
      kind: YggResourceKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      offered: decodeBoolean(json["offered"], path, "offered"),
      removal: RemovalSerializer.parse(json["removal"], decodePath(path, "removal")),
      summary: decodeString(json["summary"], path, "summary"),
    };
  },

  serialize(value: ResourceKindView): any {
    return {
      ...extraProperties(value, [
        "attachable",
        "config",
        "feature",
        "kind",
        "offered",
        "removal",
        "summary",
      ]),
      attachable: value.attachable,
      config: value.config.map((item: any) => ConfigKeyViewSerializer.serialize(item)),
      feature: value.feature,
      kind: YggResourceKindSerializer.serialize(value.kind),
      offered: value.offered,
      removal: RemovalSerializer.serialize(value.removal),
      summary: value.summary,
    };
  },
};
