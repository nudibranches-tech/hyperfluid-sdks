// this file is @generated

export const FlowDirection = {
  Ingress: "ingress",
  Egress: "egress",
} as const;
export type FlowDirection =
  | (typeof FlowDirection)[keyof typeof FlowDirection]
  | (string & {});

/** Converts `FlowDirection` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlowDirectionSerializer = {
  parse(json: any): FlowDirection {
    return json;
  },

  serialize(value: FlowDirection): any {
    return value;
  },
};
