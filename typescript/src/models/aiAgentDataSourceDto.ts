// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** A data dock the agent may read. */
export interface AiAgentDataSourceDto {
  /** A data dock of the agent's own environment. */
  dataDockId: string;
  /**
   * The data dock's slug. Read from the data dock: the value sent in a request
   * is ignored.
   */
  slug: string;
  /**
   * Fully-qualified tables (`catalog.schema.table`) the agent may read in
   * this dock. Omitted or empty means the whole dock, which is what every
   * agent created before this field gets.
   */
  tables?: string[] | undefined;
}

/** Converts `AiAgentDataSourceDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentDataSourceDtoSerializer = {
  parse(json: any, path = "$"): AiAgentDataSourceDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data_dock_id", "slug", "tables"]),
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      slug: decodeString(json["slug"], path, "slug"),
      tables:
        json["tables"] != null
          ? decodeList(
              json["tables"],
              path,
              "tables",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
    };
  },

  serialize(value: AiAgentDataSourceDto): any {
    return {
      ...extraProperties(value, ["dataDockId", "slug", "tables"]),
      data_dock_id: value.dataDockId,
      slug: value.slug,
      tables: value.tables,
    };
  },
};
