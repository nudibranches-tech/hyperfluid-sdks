// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type ProductPerson, ProductPersonSerializer } from "./productPerson.js";
import { type Team, TeamSerializer } from "./team.js";
/** Who is on a product: the people of its two teams. */
export interface ProductPeople {
  ownerTeam?: Team | null | undefined;
  /** The people of the owner team, then the technical team's. */
  people: ProductPerson[];
  technicalTeam?: Team | null | undefined;
}

/** Converts `ProductPeople` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProductPeopleSerializer = {
  parse(json: any, path = "$"): ProductPeople {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["owner_team", "people", "technical_team"]),
      ownerTeam:
        json["owner_team"] != null
          ? TeamSerializer.parse(json["owner_team"], decodePath(path, "owner_team"))
          : json["owner_team"],
      people: decodeList(
        json["people"],
        path,
        "people",
        (item: any, p: string, i: number) =>
          ProductPersonSerializer.parse(item, decodePath(p, i))
      ),
      technicalTeam:
        json["technical_team"] != null
          ? TeamSerializer.parse(
              json["technical_team"],
              decodePath(path, "technical_team")
            )
          : json["technical_team"],
    };
  },

  serialize(value: ProductPeople): any {
    return {
      ...extraProperties(value, ["ownerTeam", "people", "technicalTeam"]),
      owner_team:
        value.ownerTeam != null
          ? TeamSerializer.serialize(value.ownerTeam)
          : value.ownerTeam,
      people: value.people.map((item: any) => ProductPersonSerializer.serialize(item)),
      technical_team:
        value.technicalTeam != null
          ? TeamSerializer.serialize(value.technicalTeam)
          : value.technicalTeam,
    };
  },
};
