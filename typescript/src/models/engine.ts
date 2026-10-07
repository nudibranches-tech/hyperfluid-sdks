// this file is @generated

export const Engine = {
  Postgresql: "postgresql",
  Postgis: "postgis",
  Timescaledb: "timescaledb",
} as const;
export type Engine = (typeof Engine)[keyof typeof Engine] | (string & {});

/** Converts `Engine` values from (`parse`) and to (`serialize`) their JSON form. */
export const EngineSerializer = {
  parse(json: any): Engine {
    return json;
  },

  serialize(value: Engine): any {
    return value;
  },
};
