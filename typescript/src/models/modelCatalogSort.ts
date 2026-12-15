// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Sortable columns of the organization's model catalog (`sort` on
 * `GET .../sapience/model-catalog`). The cockpit's listing also sorts by the
 * platform's decision; a tenant only ever sees models that are sold, so that
 * column is not offered here.
 */
export const ModelCatalogSort = {
  Model: "model",
  ContextLength: "context_length",
  PromptPrice: "prompt_price",
  CompletionPrice: "completion_price",
} as const;
export type ModelCatalogSort = (typeof ModelCatalogSort)[keyof typeof ModelCatalogSort];

/** Converts `ModelCatalogSort` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelCatalogSortSerializer = {
  parse(json: any, path = "$"): ModelCatalogSort {
    return decodeString(json, path) as ModelCatalogSort;
  },

  serialize(value: ModelCatalogSort | (string & {})): any {
    return value;
  },
};
