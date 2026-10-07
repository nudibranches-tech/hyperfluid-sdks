// this file is @generated
/** The type of model being served. */
export const ModelType = {
  Generation: "generation",
  Embedding: "embedding",
  Ocr: "ocr",
} as const;
export type ModelType = (typeof ModelType)[keyof typeof ModelType] | (string & {});

/** Converts `ModelType` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelTypeSerializer = {
  parse(json: any): ModelType {
    return json;
  },

  serialize(value: ModelType): any {
    return value;
  },
};
