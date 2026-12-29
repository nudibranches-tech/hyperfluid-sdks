// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type EgressItemDto, EgressItemDtoSerializer } from "./egressItemDto.js";

export interface EgressReviewItemDto {
  authorHint?: string | null | undefined;
  harborId: string;
  harborSlug: string;
  item: EgressItemDto;
  listName: string;
}

/** Converts `EgressReviewItemDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressReviewItemDtoSerializer = {
  parse(json: any, path = "$"): EgressReviewItemDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "author_hint",
        "harbor_id",
        "harbor_slug",
        "item",
        "list_name",
      ]),
      authorHint:
        json["author_hint"] != null
          ? decodeString(json["author_hint"], path, "author_hint")
          : json["author_hint"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      harborSlug: decodeString(json["harbor_slug"], path, "harbor_slug"),
      item: EgressItemDtoSerializer.parse(json["item"], decodePath(path, "item")),
      listName: decodeString(json["list_name"], path, "list_name"),
    };
  },

  serialize(value: EgressReviewItemDto): any {
    return {
      ...extraProperties(value, [
        "authorHint",
        "harborId",
        "harborSlug",
        "item",
        "listName",
      ]),
      author_hint: value.authorHint,
      harbor_id: value.harborId,
      harbor_slug: value.harborSlug,
      item: EgressItemDtoSerializer.serialize(value.item),
      list_name: value.listName,
    };
  },
};
