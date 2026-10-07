// this file is @generated

export const DataDockStatus = {
  Offline: "Offline",
  Online: "Online",
  Pending: "Pending",
  Sleeping: "Sleeping",
  Deleting: "Deleting",
  Checking: "Checking",
} as const;
export type DataDockStatus =
  | (typeof DataDockStatus)[keyof typeof DataDockStatus]
  | (string & {});

/** Converts `DataDockStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockStatusSerializer = {
  parse(json: any): DataDockStatus {
    return json;
  },

  serialize(value: DataDockStatus): any {
    return value;
  },
};
