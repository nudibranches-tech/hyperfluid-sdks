// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type DesktopTransport, DesktopTransportSerializer } from "./desktopTransport.js";
/** The body of `PUT …/virtual-machines/{instance_id}/desktop-transport`. */
export interface SetVirtualDesktopTransportBody {
  /**
   * Required, 1 to 500 characters, when the caller is not the owner
   * (break-glass).
   */
  reason?: string | null | undefined;
  transport?: DesktopTransport | null | undefined;
}

/** Converts `SetVirtualDesktopTransportBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetVirtualDesktopTransportBodySerializer = {
  parse(json: any, path = "$"): SetVirtualDesktopTransportBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["reason", "transport"]),
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      transport:
        json["transport"] != null
          ? DesktopTransportSerializer.parse(
              json["transport"],
              decodePath(path, "transport")
            )
          : json["transport"],
    };
  },

  serialize(value: SetVirtualDesktopTransportBody): any {
    return {
      ...extraProperties(value, ["reason", "transport"]),
      reason: value.reason,
      transport:
        value.transport != null
          ? DesktopTransportSerializer.serialize(value.transport)
          : value.transport,
    };
  },
};
