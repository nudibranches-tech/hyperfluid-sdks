// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type NodeKind, NodeKindSerializer } from "./nodeKind.js";
import { type PartKind, PartKindSerializer } from "./partKind.js";
import { type ReleaseMode, ReleaseModeSerializer } from "./releaseMode.js";
/** A node of the Tree as stored. The fields of the other kinds are absent. */
export interface Node {
  createdAt: Date;
  createdBy: string;
  /** The harbor of the catalog the node belongs to (ADR-0060 D12). */
  harborId: string;
  id: string;
  /** Product: the commit of `main` the index was last built from. */
  indexedSha?: string | null | undefined;
  kind: NodeKind | (string & {});
  mainBranch?: string | null | undefined;
  name: string;
  organizationId: string;
  ownerGroupId?: string | null | undefined;
  parentId?: string | null | undefined;
  partKind?: (PartKind | (string & {})) | null | undefined;
  /** Part: its directory in the repository. */
  partPath?: string | null | undefined;
  releaseMode?: (ReleaseMode | (string & {})) | null | undefined;
  /** Product: the repository, created with the forge. */
  repoName?: string | null | undefined;
  /** Product: where the product sits in its repository (a monorepo has several). */
  repoPath?: string | null | undefined;
  slug: string;
  specHash?: string | null | undefined;
  /** Product: the version of the Spec at the head; 0 before the first merge. */
  specVersion: number;
  /** A group has none. */
  stewardGroupId?: string | null | undefined;
  /** Once a steward was set, technical and code approvals never fall back to the owner. */
  stewardRequired: boolean;
  /** Product: the template it was created from; absent when it started from no template. */
  template?: string | null | undefined;
  updatedAt: Date;
}

/** Converts `Node` values from (`parse`) and to (`serialize`) their JSON form. */
export const NodeSerializer = {
  parse(json: any, path = "$"): Node {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "created_by",
        "harbor_id",
        "id",
        "indexed_sha",
        "kind",
        "main_branch",
        "name",
        "organization_id",
        "owner_group_id",
        "parent_id",
        "part_kind",
        "part_path",
        "release_mode",
        "repo_name",
        "repo_path",
        "slug",
        "spec_hash",
        "spec_version",
        "steward_group_id",
        "steward_required",
        "template",
        "updated_at",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      createdBy: decodeString(json["created_by"], path, "created_by"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      indexedSha:
        json["indexed_sha"] != null
          ? decodeString(json["indexed_sha"], path, "indexed_sha")
          : json["indexed_sha"],
      kind: NodeKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      mainBranch:
        json["main_branch"] != null
          ? decodeString(json["main_branch"], path, "main_branch")
          : json["main_branch"],
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      ownerGroupId:
        json["owner_group_id"] != null
          ? decodeString(json["owner_group_id"], path, "owner_group_id")
          : json["owner_group_id"],
      parentId:
        json["parent_id"] != null
          ? decodeString(json["parent_id"], path, "parent_id")
          : json["parent_id"],
      partKind:
        json["part_kind"] != null
          ? PartKindSerializer.parse(json["part_kind"], decodePath(path, "part_kind"))
          : json["part_kind"],
      partPath:
        json["part_path"] != null
          ? decodeString(json["part_path"], path, "part_path")
          : json["part_path"],
      releaseMode:
        json["release_mode"] != null
          ? ReleaseModeSerializer.parse(
              json["release_mode"],
              decodePath(path, "release_mode")
            )
          : json["release_mode"],
      repoName:
        json["repo_name"] != null
          ? decodeString(json["repo_name"], path, "repo_name")
          : json["repo_name"],
      repoPath:
        json["repo_path"] != null
          ? decodeString(json["repo_path"], path, "repo_path")
          : json["repo_path"],
      slug: decodeString(json["slug"], path, "slug"),
      specHash:
        json["spec_hash"] != null
          ? decodeString(json["spec_hash"], path, "spec_hash")
          : json["spec_hash"],
      specVersion: decodeInteger(json["spec_version"], path, "spec_version"),
      stewardGroupId:
        json["steward_group_id"] != null
          ? decodeString(json["steward_group_id"], path, "steward_group_id")
          : json["steward_group_id"],
      stewardRequired: decodeBoolean(json["steward_required"], path, "steward_required"),
      template:
        json["template"] != null
          ? decodeString(json["template"], path, "template")
          : json["template"],
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: Node): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "createdBy",
        "harborId",
        "id",
        "indexedSha",
        "kind",
        "mainBranch",
        "name",
        "organizationId",
        "ownerGroupId",
        "parentId",
        "partKind",
        "partPath",
        "releaseMode",
        "repoName",
        "repoPath",
        "slug",
        "specHash",
        "specVersion",
        "stewardGroupId",
        "stewardRequired",
        "template",
        "updatedAt",
      ]),
      created_at: value.createdAt,
      created_by: value.createdBy,
      harbor_id: value.harborId,
      id: value.id,
      indexed_sha: value.indexedSha,
      kind: NodeKindSerializer.serialize(value.kind),
      main_branch: value.mainBranch,
      name: value.name,
      organization_id: value.organizationId,
      owner_group_id: value.ownerGroupId,
      parent_id: value.parentId,
      part_kind:
        value.partKind != null
          ? PartKindSerializer.serialize(value.partKind)
          : value.partKind,
      part_path: value.partPath,
      release_mode:
        value.releaseMode != null
          ? ReleaseModeSerializer.serialize(value.releaseMode)
          : value.releaseMode,
      repo_name: value.repoName,
      repo_path: value.repoPath,
      slug: value.slug,
      spec_hash: value.specHash,
      spec_version: value.specVersion,
      steward_group_id: value.stewardGroupId,
      steward_required: value.stewardRequired,
      template: value.template,
      updated_at: value.updatedAt,
    };
  },
};
