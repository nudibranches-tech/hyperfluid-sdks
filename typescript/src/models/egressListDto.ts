// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type EgressAttacherDto,
  EgressAttacherDtoSerializer,
} from "./egressAttacherDto.js";
import { type EgressItemDto, EgressItemDtoSerializer } from "./egressItemDto.js";

export interface EgressListDto {
  attachedBy: EgressAttacherDto[];
  createdAt?: string | null | undefined;
  description?: string | null | undefined;
  displayName?: string | null | undefined;
  inherit: boolean;
  items: EgressItemDto[];
  name: string;
  /**
   * The version the list was read at (opaque; moves only when its items
   * or texts change). Give it back as `resource_version` on a whole-list
   * update to refuse overwriting a newer list.
   */
  resourceVersion: string;
}

/** Converts `EgressListDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressListDtoSerializer = {
  parse(json: any, path = "$"): EgressListDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "attached_by",
        "created_at",
        "description",
        "display_name",
        "inherit",
        "items",
        "name",
        "resource_version",
      ]),
      attachedBy: decodeList(
        json["attached_by"],
        path,
        "attached_by",
        (item: any, p: string, i: number) =>
          EgressAttacherDtoSerializer.parse(item, decodePath(p, i))
      ),
      createdAt:
        json["created_at"] != null
          ? decodeString(json["created_at"], path, "created_at")
          : json["created_at"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName:
        json["display_name"] != null
          ? decodeString(json["display_name"], path, "display_name")
          : json["display_name"],
      inherit: decodeBoolean(json["inherit"], path, "inherit"),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        EgressItemDtoSerializer.parse(item, decodePath(p, i))
      ),
      name: decodeString(json["name"], path, "name"),
      resourceVersion: decodeString(json["resource_version"], path, "resource_version"),
    };
  },

  serialize(value: EgressListDto): any {
    return {
      ...extraProperties(value, [
        "attachedBy",
        "createdAt",
        "description",
        "displayName",
        "inherit",
        "items",
        "name",
        "resourceVersion",
      ]),
      attached_by: value.attachedBy.map((item: any) =>
        EgressAttacherDtoSerializer.serialize(item)
      ),
      created_at: value.createdAt,
      description: value.description,
      display_name: value.displayName,
      inherit: value.inherit,
      items: value.items.map((item: any) => EgressItemDtoSerializer.serialize(item)),
      name: value.name,
      resource_version: value.resourceVersion,
    };
  },
};
