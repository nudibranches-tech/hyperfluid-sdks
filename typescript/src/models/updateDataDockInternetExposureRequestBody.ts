// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";

export interface UpdateDataDockInternetExposureRequestBody {
  /**
   * `false` prunes the public Trino Ingress: the URL the console and
   * `hfctl data-docks connect` hand out is cleared on the operator's next
   * reconcile, and native clients (JDBC, DBeaver, the Trino CLI) can no
   * longer reach the coordinator from outside the cluster — Bifrost and every
   * in-cluster consumer are unaffected, they use the Service address. `true`
   * restores it.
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
