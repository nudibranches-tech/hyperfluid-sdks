// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * One catalog repository entry, already filtered to a project the caller can
 * pull from.
 */
export interface CatalogRepositoryResponse {
  /** The `<harbor-slug>` segment (the harbor this repo lives under). */
  harbor: string;
  /** The `<image>` segment (the repo name within the project). */
  image: string;
  /** The `<project-name>` segment (the logical project this repo lives under). */
  project: string;
  /**
   * Full repository path `<harbor-slug>/<project-name>/<image>` (the org is
   * in the registry Host, not the path — ADR-0014 §Scoping amendment).
   */
  repository: string;
}

/** Converts `CatalogRepositoryResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CatalogRepositoryResponseSerializer = {
  parse(json: any, path = "$"): CatalogRepositoryResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["harbor", "image", "project", "repository"]),
      harbor: decodeString(json["harbor"], path, "harbor"),
      image: decodeString(json["image"], path, "image"),
      project: decodeString(json["project"], path, "project"),
      repository: decodeString(json["repository"], path, "repository"),
    };
  },

  serialize(value: CatalogRepositoryResponse): any {
    return {
      ...extraProperties(value, ["harbor", "image", "project", "repository"]),
      harbor: value.harbor,
      image: value.image,
      project: value.project,
      repository: value.repository,
    };
  },
};
