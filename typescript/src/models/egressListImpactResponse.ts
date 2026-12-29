// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type EgressAttacherDto,
  EgressAttacherDtoSerializer,
} from "./egressAttacherDto.js";

export interface EgressListImpactResponse {
  attached: EgressAttacherDto[];
  count: number;
}

/** Converts `EgressListImpactResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressListImpactResponseSerializer = {
  parse(json: any, path = "$"): EgressListImpactResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["attached", "count"]),
      attached: decodeList(
        json["attached"],
        path,
        "attached",
        (item: any, p: string, i: number) =>
          EgressAttacherDtoSerializer.parse(item, decodePath(p, i))
      ),
      count: decodeInteger(json["count"], path, "count"),
    };
  },

  serialize(value: EgressListImpactResponse): any {
    return {
      ...extraProperties(value, ["attached", "count"]),
      attached: value.attached.map((item: any) =>
        EgressAttacherDtoSerializer.serialize(item)
      ),
      count: value.count,
    };
  },
};
