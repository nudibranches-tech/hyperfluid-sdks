// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";

export interface UpdateDataDockInternetExposureRequestBody {
  /**
   * `false` removes the public Trino endpoint: native clients (JDBC, DBeaver,
   * the Trino CLI) can no longer connect from outside the platform. Bifrost and
   * the platform's own consumers are unaffected. `true` restores it.
   */
  exposeToInternet: boolean;
}

/** Converts `UpdateDataDockInternetExposureRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateDataDockInternetExposureRequestBodySerializer = {
  parse(json: any, path = "$"): UpdateDataDockInternetExposureRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["expose_to_internet"]),
      exposeToInternet: decodeBoolean(
        json["expose_to_internet"],
        path,
        "expose_to_internet"
      ),
    };
  },

  serialize(value: UpdateDataDockInternetExposureRequestBody): any {
    return {
      ...extraProperties(value, ["exposeToInternet"]),
      expose_to_internet: value.exposeToInternet,
    };
  },
};
