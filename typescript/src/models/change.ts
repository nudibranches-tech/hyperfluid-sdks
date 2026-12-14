// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ChangeKind, ChangeKindSerializer } from "./changeKind.js";
import { type ChangeStatus, ChangeStatusSerializer } from "./changeStatus.js";
/** A Change: a branch of the product's repository, `openspec/changes/<slug>/` for its Spec side. */
export interface Change {
  authorId: string;
  /** The commit of `main` the branch started from, or was last brought up to date with. */
  baseSha: string;
  branch: string;
  closedAt?: Date | null | undefined;
  closedBy?: string | null | undefined;
  /** The author and everyone who wrote to the branch or edited its Plan. */
  contributors: string[];
  createdAt: Date;
  headSha: string;
  id: string;
  kind: ChangeKind | (string & {});
  mergedAt?: Date | null | undefined;
  mergedBy?: string | null | undefined;
  /** The commit that became `main` when the Change merged. */
  mergedSha?: string | null | undefined;
  mergedVersion?: number | null | undefined;
  number: number;
  /** The forge's page for the Change. */
  prUrl?: string | null | undefined;
  productId: string;
  slug: string;
  status: ChangeStatus | (string & {});
  submittedAt?: Date | null | undefined;
  /** Who submitted it for review, and when; cleared when it is withdrawn. */
  submittedBy?: string | null | undefined;
  title: string;
  updatedAt: Date;
  why: string;
}

/** Converts `Change` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChangeSerializer = {
  parse(json: any, path = "$"): Change {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "author_id",
        "base_sha",
        "branch",
        "closed_at",
        "closed_by",
        "contributors",
        "created_at",
        "head_sha",
        "id",
        "kind",
        "merged_at",
        "merged_by",
        "merged_sha",
        "merged_version",
        "number",
        "pr_url",
        "product_id",
        "slug",
        "status",
        "submitted_at",
        "submitted_by",
        "title",
        "updated_at",
        "why",
      ]),
      authorId: decodeString(json["author_id"], path, "author_id"),
      baseSha: decodeString(json["base_sha"], path, "base_sha"),
      branch: decodeString(json["branch"], path, "branch"),
      closedAt:
        json["closed_at"] != null
          ? decodeDateTime(json["closed_at"], path, "closed_at")
          : json["closed_at"],
      closedBy:
        json["closed_by"] != null
          ? decodeString(json["closed_by"], path, "closed_by")
          : json["closed_by"],
      contributors: decodeList(
        json["contributors"],
        path,
        "contributors",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      headSha: decodeString(json["head_sha"], path, "head_sha"),
      id: decodeString(json["id"], path, "id"),
      kind: ChangeKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      mergedAt:
        json["merged_at"] != null
          ? decodeDateTime(json["merged_at"], path, "merged_at")
          : json["merged_at"],
      mergedBy:
        json["merged_by"] != null
          ? decodeString(json["merged_by"], path, "merged_by")
          : json["merged_by"],
      mergedSha:
        json["merged_sha"] != null
          ? decodeString(json["merged_sha"], path, "merged_sha")
          : json["merged_sha"],
      mergedVersion:
        json["merged_version"] != null
          ? decodeInteger(json["merged_version"], path, "merged_version")
          : json["merged_version"],
      number: decodeInteger(json["number"], path, "number"),
      prUrl:
        json["pr_url"] != null
          ? decodeString(json["pr_url"], path, "pr_url")
          : json["pr_url"],
      productId: decodeString(json["product_id"], path, "product_id"),
      slug: decodeString(json["slug"], path, "slug"),
      status: ChangeStatusSerializer.parse(json["status"], decodePath(path, "status")),
      submittedAt:
        json["submitted_at"] != null
          ? decodeDateTime(json["submitted_at"], path, "submitted_at")
          : json["submitted_at"],
      submittedBy:
        json["submitted_by"] != null
          ? decodeString(json["submitted_by"], path, "submitted_by")
          : json["submitted_by"],
      title: decodeString(json["title"], path, "title"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      why: decodeString(json["why"], path, "why"),
    };
  },

  serialize(value: Change): any {
    return {
      ...extraProperties(value, [
        "authorId",
        "baseSha",
        "branch",
        "closedAt",
        "closedBy",
        "contributors",
        "createdAt",
        "headSha",
        "id",
        "kind",
        "mergedAt",
        "mergedBy",
        "mergedSha",
        "mergedVersion",
        "number",
        "prUrl",
        "productId",
        "slug",
        "status",
        "submittedAt",
        "submittedBy",
        "title",
        "updatedAt",
        "why",
      ]),
      author_id: value.authorId,
      base_sha: value.baseSha,
      branch: value.branch,
      closed_at: value.closedAt,
      closed_by: value.closedBy,
      contributors: value.contributors,
      created_at: value.createdAt,
      head_sha: value.headSha,
      id: value.id,
      kind: ChangeKindSerializer.serialize(value.kind),
      merged_at: value.mergedAt,
      merged_by: value.mergedBy,
      merged_sha: value.mergedSha,
      merged_version: value.mergedVersion,
      number: value.number,
      pr_url: value.prUrl,
      product_id: value.productId,
      slug: value.slug,
      status: ChangeStatusSerializer.serialize(value.status),
      submitted_at: value.submittedAt,
      submitted_by: value.submittedBy,
      title: value.title,
      updated_at: value.updatedAt,
      why: value.why,
    };
  },
};
