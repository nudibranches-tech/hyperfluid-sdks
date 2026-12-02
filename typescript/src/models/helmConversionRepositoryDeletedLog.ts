// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface HelmConversionRepositoryDeletedLog {
  harborId: string;
  repositoryId: string;
}

/** Converts `HelmConversionRepositoryDeletedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionRepositoryDeletedLogSerializer = {
  parse(json: any, path = "$"): HelmConversionRepositoryDeletedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["harbor_id", "repository_id"]),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      repositoryId: decodeString(json["repository_id"], path, "repository_id"),
    };
  },

  serialize(value: HelmConversionRepositoryDeletedLog): any {
    return {
      ...extraProperties(value, ["harborId", "repositoryId"]),
      harbor_id: value.harborId,
      repository_id: value.repositoryId,
    };
  },
};
