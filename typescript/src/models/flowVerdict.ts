// this file is @generated

export const FlowVerdict = {
  Forwarded: "forwarded",
  Dropped: "dropped",
} as const;
export type FlowVerdict = (typeof FlowVerdict)[keyof typeof FlowVerdict] | (string & {});

/** Converts `FlowVerdict` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlowVerdictSerializer = {
  parse(json: any): FlowVerdict {
    return json;
  },

  serialize(value: FlowVerdict): any {
    return value;
  },
};
