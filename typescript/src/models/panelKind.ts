// this file is @generated

export const PanelKind = {
  Timeseries: "timeseries",
  Stat: "stat",
} as const;
export type PanelKind = (typeof PanelKind)[keyof typeof PanelKind] | (string & {});

/** Converts `PanelKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const PanelKindSerializer = {
  parse(json: any): PanelKind {
    return json;
  },

  serialize(value: PanelKind): any {
    return value;
  },
};
