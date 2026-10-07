// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Body for `POST /ontology/generate` — points the copilot at a Data Dock
 * (and optionally narrows the grounding to one catalog/schema/table set).
 */
export interface GenerateOntologyRequest {
  /**
   * Narrow grounding to one catalog (defaults to every catalog visible
   * through the dock).
   */
  catalog?: string | null | undefined;
  /**
   * Data Dock whose schema grounds the generation (fetched with the
   * caller's own JWT — same trust boundary as the dashboard copilot and
   * the SQL editor).
   */
  dataDockId: string;
  /**
   * Free-form extra guidance appended to the system prompt ("skip the
   * audit_* tables", "prefer plural display names in French"...).
   */
  instructions?: string | null | undefined;
  /** Model override; defaults to the platform's generation model. */
  model?: string | null | undefined;
  /** Narrow grounding to one schema within `catalog`. */
  schema?: string | null | undefined;
  /**
   * Narrow grounding to specific tables (by name, any schema/catalog
   * matched above). Empty means "every table in scope".
   */
  tables?: string[] | undefined;
}

/** Converts `GenerateOntologyRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const GenerateOntologyRequestSerializer = {
  parse(json: any): GenerateOntologyRequest {
    return {
      ...extraProperties(json, [
        "catalog",
        "data_dock_id",
        "instructions",
        "model",
        "schema",
        "tables",
      ]),
      catalog: json["catalog"],
      dataDockId: json["data_dock_id"],
      instructions: json["instructions"],
      model: json["model"],
      schema: json["schema"],
      tables: json["tables"],
    };
  },

  serialize(value: GenerateOntologyRequest): any {
    return {
      ...extraProperties(value, [
        "catalog",
        "dataDockId",
        "instructions",
        "model",
        "schema",
        "tables",
      ]),
      catalog: value.catalog,
      data_dock_id: value.dataDockId,
      instructions: value.instructions,
      model: value.model,
      schema: value.schema,
      tables: value.tables,
    };
  },
};
