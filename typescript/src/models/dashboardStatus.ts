// this file is @generated
/**
 * Draft dashboards are visible to their author and org editors only;
 * published ones to everyone with read access (issue #2952).
 */
export const DashboardStatus = {
  Draft: "draft",
  Published: "published",
} as const;
export type DashboardStatus =
  | (typeof DashboardStatus)[keyof typeof DashboardStatus]
  | (string & {});

/** Converts `DashboardStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const DashboardStatusSerializer = {
  parse(json: any): DashboardStatus {
    return json;
  },

  serialize(value: DashboardStatus): any {
    return value;
  },
};
