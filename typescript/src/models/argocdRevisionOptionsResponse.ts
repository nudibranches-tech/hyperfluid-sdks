// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ArgocdSourceKind, ArgocdSourceKindSerializer } from "./argocdSourceKind.js";
/** The names the revision of an application may be changed to. */
export interface ArgocdRevisionOptionsResponse {
  branches: string[];
  /** What the application tracks now. */
  current: string;
  kind: ArgocdSourceKind | (string & {});
  /** `false` when Argo CD refused to list: the client offers free text. */
  listable: boolean;
  /** What it tracked before Hyperfluid changed it, while a change is open. */
  original?: string | null | undefined;
  tags: string[];
  /** Chart versions or OCI tags. */
  versions: string[];
}

/** Converts `ArgocdRevisionOptionsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdRevisionOptionsResponseSerializer = {
  parse(json: any, path = "$"): ArgocdRevisionOptionsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "branches",
        "current",
        "kind",
        "listable",
        "original",
        "tags",
        "versions",
      ]),
      branches: decodeList(
        json["branches"],
        path,
        "branches",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      current: decodeString(json["current"], path, "current"),
      kind: ArgocdSourceKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      listable: decodeBoolean(json["listable"], path, "listable"),
      original:
        json["original"] != null
          ? decodeString(json["original"], path, "original")
          : json["original"],
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      versions: decodeList(
        json["versions"],
        path,
        "versions",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: ArgocdRevisionOptionsResponse): any {
    return {
      ...extraProperties(value, [
        "branches",
        "current",
        "kind",
        "listable",
        "original",
        "tags",
        "versions",
      ]),
      branches: value.branches,
      current: value.current,
      kind: ArgocdSourceKindSerializer.serialize(value.kind),
      listable: value.listable,
      original: value.original,
      tags: value.tags,
      versions: value.versions,
    };
  },
};
