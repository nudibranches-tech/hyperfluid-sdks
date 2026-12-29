// this file is @generated
import { decodeString } from "../decode.js";
/** What a principal did to a virtual machine's configuration. */
export const VirtualMachineChangeAction = {
  HardwareStaged: "hardware_staged",
  LayoutStaged: "layout_staged",
  RestartRequested: "restart_requested",
  PendingChangesDiscarded: "pending_changes_discarded",
  RootDiskReleased: "root_disk_released",
  DesktopChannelsOptedOut: "desktop_channels_opted_out",
} as const;
export type VirtualMachineChangeAction =
  (typeof VirtualMachineChangeAction)[keyof typeof VirtualMachineChangeAction];

/** Converts `VirtualMachineChangeAction` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineChangeActionSerializer = {
  parse(json: any, path = "$"): VirtualMachineChangeAction {
    return decodeString(json, path) as VirtualMachineChangeAction;
  },

  serialize(value: VirtualMachineChangeAction | (string & {})): any {
    return value;
  },
};
