// this file is @generated

export const Configuration = {
  Standalone: "standalone",
  HighAvailability: "high-availability",
} as const;
export type Configuration =
  | (typeof Configuration)[keyof typeof Configuration]
  | (string & {});

/** Converts `Configuration` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConfigurationSerializer = {
  parse(json: any): Configuration {
    return json;
  },

  serialize(value: Configuration): any {
    return value;
  },
};
