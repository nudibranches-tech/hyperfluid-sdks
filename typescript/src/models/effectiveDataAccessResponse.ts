// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type DataVerbDecision, DataVerbDecisionSerializer } from "./dataVerbDecision.js";

export interface EffectiveDataAccessResponse {
  catalog: string;
  dataDockId: string;
  schema: string;
  table: string;
  /**
   * One decision per verb, in the order describe, select, insert, update,
   * delete, annotate, alter, create, drop.
   */
  verbs: DataVerbDecision[];
}

/** Converts `EffectiveDataAccessResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const EffectiveDataAccessResponseSerializer = {
  parse(json: any, path = "$"): EffectiveDataAccessResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["catalog", "data_dock_id", "schema", "table", "verbs"]),
      catalog: decodeString(json["catalog"], path, "catalog"),
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      schema: decodeString(json["schema"], path, "schema"),
      table: decodeString(json["table"], path, "table"),
      verbs: decodeList(json["verbs"], path, "verbs", (item: any, p: string, i: number) =>
        DataVerbDecisionSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: EffectiveDataAccessResponse): any {
    return {
      ...extraProperties(value, ["catalog", "dataDockId", "schema", "table", "verbs"]),
      catalog: value.catalog,
      data_dock_id: value.dataDockId,
      schema: value.schema,
      table: value.table,
      verbs: value.verbs.map((item: any) => DataVerbDecisionSerializer.serialize(item)),
    };
  },
};
