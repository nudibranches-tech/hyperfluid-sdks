// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import { type Node, NodeSerializer } from "./node.js";
import { type Team, TeamSerializer } from "./team.js";
/** A node with who owns it and where it sits. */
export interface YggNodeView {
  children: Node[];
  /** The owner group is gone: approve, merge, release and pin refuse. */
  needsOwner: boolean;
  /** A steward was required and its group is gone. */
  needsSteward: boolean;
  node: Node;
  owner?: Team | null | undefined;
  /** The ancestors, the root first. */
  path: Node[];
  steward?: Team | null | undefined;
}

/** Converts `YggNodeView` values from (`parse`) and to (`serialize`) their JSON form. */
export const YggNodeViewSerializer = {
  parse(json: any, path = "$"): YggNodeView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "children",
        "needs_owner",
        "needs_steward",
        "node",
        "owner",
        "path",
        "steward",
      ]),
      children: decodeList(
        json["children"],
        path,
        "children",
        (item: any, p: string, i: number) => NodeSerializer.parse(item, decodePath(p, i))
      ),
      needsOwner: decodeBoolean(json["needs_owner"], path, "needs_owner"),
      needsSteward: decodeBoolean(json["needs_steward"], path, "needs_steward"),
      node: NodeSerializer.parse(json["node"], decodePath(path, "node")),
      owner:
        json["owner"] != null
          ? TeamSerializer.parse(json["owner"], decodePath(path, "owner"))
          : json["owner"],
      path: decodeList(json["path"], path, "path", (item: any, p: string, i: number) =>
        NodeSerializer.parse(item, decodePath(p, i))
      ),
      steward:
        json["steward"] != null
          ? TeamSerializer.parse(json["steward"], decodePath(path, "steward"))
          : json["steward"],
    };
  },

  serialize(value: YggNodeView): any {
    return {
      ...extraProperties(value, [
        "children",
        "needsOwner",
        "needsSteward",
        "node",
        "owner",
        "path",
        "steward",
      ]),
      children: value.children.map((item: any) => NodeSerializer.serialize(item)),
      needs_owner: value.needsOwner,
      needs_steward: value.needsSteward,
      node: NodeSerializer.serialize(value.node),
      owner: value.owner != null ? TeamSerializer.serialize(value.owner) : value.owner,
      path: value.path.map((item: any) => NodeSerializer.serialize(item)),
      steward:
        value.steward != null ? TeamSerializer.serialize(value.steward) : value.steward,
    };
  },
};
