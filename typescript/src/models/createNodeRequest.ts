// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type NewOwnerTeam, NewOwnerTeamSerializer } from "./newOwnerTeam.js";
import { type NodeKind, NodeKindSerializer } from "./nodeKind.js";
import { type NodeSeed, NodeSeedSerializer } from "./nodeSeed.js";
import { type SeedFrom, SeedFromSerializer } from "./seedFrom.js";
/** Creates a group or a product; a part is declared in the repository, not created here. */
export interface CreateNodeRequest {
  kind: NodeKind;
  name: string;
  newOwnerTeam?: NewOwnerTeam | null | undefined;
  /** The team that owns it, one of the caller's. Exactly one of this and `new_owner_team`. */
  ownerGroupId?: string | null | undefined;
  /** The group to put it in; absent for the root. */
  parentId?: string | null | undefined;
  seed?: NodeSeed | null | undefined;
  slug: string;
  startFrom?: SeedFrom | null | undefined;
  /** A product's steward; a group has none. */
  stewardGroupId?: string | null | undefined;
}

/** Converts `CreateNodeRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateNodeRequestSerializer = {
  parse(json: any, path = "$"): CreateNodeRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "kind",
        "name",
        "new_owner_team",
        "owner_group_id",
        "parent_id",
        "seed",
        "slug",
        "start_from",
        "steward_group_id",
      ]),
      kind: NodeKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      name: decodeString(json["name"], path, "name"),
      newOwnerTeam:
        json["new_owner_team"] != null
          ? NewOwnerTeamSerializer.parse(
              json["new_owner_team"],
              decodePath(path, "new_owner_team")
            )
          : json["new_owner_team"],
      ownerGroupId:
        json["owner_group_id"] != null
          ? decodeString(json["owner_group_id"], path, "owner_group_id")
          : json["owner_group_id"],
      parentId:
        json["parent_id"] != null
          ? decodeString(json["parent_id"], path, "parent_id")
          : json["parent_id"],
      seed:
        json["seed"] != null
          ? NodeSeedSerializer.parse(json["seed"], decodePath(path, "seed"))
          : json["seed"],
      slug: decodeString(json["slug"], path, "slug"),
      startFrom:
        json["start_from"] != null
          ? SeedFromSerializer.parse(json["start_from"], decodePath(path, "start_from"))
          : json["start_from"],
      stewardGroupId:
        json["steward_group_id"] != null
          ? decodeString(json["steward_group_id"], path, "steward_group_id")
          : json["steward_group_id"],
    };
  },

  serialize(value: CreateNodeRequest): any {
    return {
      ...extraProperties(value, [
        "kind",
        "name",
        "newOwnerTeam",
        "ownerGroupId",
        "parentId",
        "seed",
        "slug",
        "startFrom",
        "stewardGroupId",
      ]),
      kind: NodeKindSerializer.serialize(value.kind),
      name: value.name,
      new_owner_team:
        value.newOwnerTeam != null
          ? NewOwnerTeamSerializer.serialize(value.newOwnerTeam)
          : value.newOwnerTeam,
      owner_group_id: value.ownerGroupId,
      parent_id: value.parentId,
      seed: value.seed != null ? NodeSeedSerializer.serialize(value.seed) : value.seed,
      slug: value.slug,
      start_from:
        value.startFrom != null
          ? SeedFromSerializer.serialize(value.startFrom)
          : value.startFrom,
      steward_group_id: value.stewardGroupId,
    };
  },
};
