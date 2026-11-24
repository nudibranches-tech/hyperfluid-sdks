// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type RedTeamEnvironmentOverview,
  RedTeamEnvironmentOverviewSerializer,
} from "./redTeamEnvironmentOverview.js";

export interface RedTeamOrganizationOverview {
  /** One line per environment where the caller holds `red_team:read`. */
  environments: RedTeamEnvironmentOverview[];
}

/** Converts `RedTeamOrganizationOverview` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamOrganizationOverviewSerializer = {
  parse(json: any, path = "$"): RedTeamOrganizationOverview {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["environments"]),
      environments: decodeList(
        json["environments"],
        path,
        "environments",
        (item: any, p: string, i: number) =>
          RedTeamEnvironmentOverviewSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: RedTeamOrganizationOverview): any {
    return {
      ...extraProperties(value, ["environments"]),
      environments: value.environments.map((item: any) =>
        RedTeamEnvironmentOverviewSerializer.serialize(item)
      ),
    };
  },
};
