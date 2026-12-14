// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import { type CatalogSettings, CatalogSettingsSerializer } from "./catalogSettings.js";
import { type Node, NodeSerializer } from "./node.js";
import { type ProductSummary, ProductSummarySerializer } from "./productSummary.js";
import { type Team, TeamSerializer } from "./team.js";
/** What `GET home` returns: the caller's teams and everything of the catalog. */
export interface Home {
  /**
   * The caller may change the settings, the AI model among them: "Configure a model" is offered
   * to them, and a short note to everyone else. The service leaves it unset, the route sets it.
   */
  canChangeSettings: boolean;
  /**
   * The caller may create a team: "Create the team for this product" is offered, else a caller
   * in no team is told to ask an administrator.
   */
  canCreateTeam: boolean;
  /** Every group, product and part, by name. */
  nodes: Node[];
  products: ProductSummary[];
  settings: CatalogSettings;
  /**
   * The caller may change the settings, is the only member of the organization, and the catalog
   * has no product yet: the New product form suggests the Solo preset. Never set once the
   * preset is Solo. The service leaves it unset: the route sets it, because it costs a read of
   * the organization's members that [`Home::solo_candidate`] spares every other visit.
   */
  suggestSolo: boolean;
  teams: Team[];
}

/** Converts `Home` values from (`parse`) and to (`serialize`) their JSON form. */
export const HomeSerializer = {
  parse(json: any, path = "$"): Home {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "can_change_settings",
        "can_create_team",
        "nodes",
        "products",
        "settings",
        "suggest_solo",
        "teams",
      ]),
      canChangeSettings: decodeBoolean(
        json["can_change_settings"],
        path,
        "can_change_settings"
      ),
      canCreateTeam: decodeBoolean(json["can_create_team"], path, "can_create_team"),
      nodes: decodeList(json["nodes"], path, "nodes", (item: any, p: string, i: number) =>
        NodeSerializer.parse(item, decodePath(p, i))
      ),
      products: decodeList(
        json["products"],
        path,
        "products",
        (item: any, p: string, i: number) =>
          ProductSummarySerializer.parse(item, decodePath(p, i))
      ),
      settings: CatalogSettingsSerializer.parse(
        json["settings"],
        decodePath(path, "settings")
      ),
      suggestSolo: decodeBoolean(json["suggest_solo"], path, "suggest_solo"),
      teams: decodeList(json["teams"], path, "teams", (item: any, p: string, i: number) =>
        TeamSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: Home): any {
    return {
      ...extraProperties(value, [
        "canChangeSettings",
        "canCreateTeam",
        "nodes",
        "products",
        "settings",
        "suggestSolo",
        "teams",
      ]),
      can_change_settings: value.canChangeSettings,
      can_create_team: value.canCreateTeam,
      nodes: value.nodes.map((item: any) => NodeSerializer.serialize(item)),
      products: value.products.map((item: any) =>
        ProductSummarySerializer.serialize(item)
      ),
      settings: CatalogSettingsSerializer.serialize(value.settings),
      suggest_solo: value.suggestSolo,
      teams: value.teams.map((item: any) => TeamSerializer.serialize(item)),
    };
  },
};
