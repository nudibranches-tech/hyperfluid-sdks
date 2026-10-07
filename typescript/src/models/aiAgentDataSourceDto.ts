// this file is @generated
import { extraProperties } from "../json.js";
/** A data dock the agent may read. */
export interface AiAgentDataSourceDto {
  dataDockId: string;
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
  parse(json: any): AiAgentDataSourceDto {
    return {
      ...extraProperties(json, ["data_dock_id", "slug", "tables"]),
      dataDockId: json["data_dock_id"],
      slug: json["slug"],
      tables: json["tables"],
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
