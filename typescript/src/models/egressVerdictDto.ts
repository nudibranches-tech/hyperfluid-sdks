// this file is @generated

export const EgressVerdictDto = {
  Forwarded: "forwarded",
  Dropped: "dropped",
} as const;
export type EgressVerdictDto =
  | (typeof EgressVerdictDto)[keyof typeof EgressVerdictDto]
  | (string & {});

/** Converts `EgressVerdictDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressVerdictDtoSerializer = {
  parse(json: any): EgressVerdictDto {
    return json;
  },

  serialize(value: EgressVerdictDto): any {
    return value;
  },
};
