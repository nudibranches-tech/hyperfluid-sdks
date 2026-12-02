// this file is @generated
import { decodeString } from "../decode.js";
/** The machine-readable reason of a refusal, stable across releases. */
export const ArgocdErrorCode = {
  ArgocdNotConnected: "ARGOCD_NOT_CONNECTED",
  ArgocdUnreachable: "ARGOCD_UNREACHABLE",
  ArgocdTokenRejected: "ARGOCD_TOKEN_REJECTED",
  ArgocdProjectTooLarge: "ARGOCD_PROJECT_TOO_LARGE",
  ArgocdBusy: "ARGOCD_BUSY",
  ArgocdInvalid: "ARGOCD_INVALID",
  ArgocdPrecondition: "ARGOCD_PRECONDITION",
  ArgocdAppNotInEnvironment: "ARGOCD_APP_NOT_IN_ENVIRONMENT",
  ArgocdAppReadOnly: "ARGOCD_APP_READ_ONLY",
  ArgocdAppGenerated: "ARGOCD_APP_GENERATED",
  ArgocdRevisionLocked: "ARGOCD_REVISION_LOCKED",
  ArgocdOpenRecords: "ARGOCD_OPEN_RECORDS",
  ArgocdUrlRefused: "ARGOCD_URL_REFUSED",
  ArgocdTokenRequired: "ARGOCD_TOKEN_REQUIRED",
  ArgocdVersionUnsupported: "ARGOCD_VERSION_UNSUPPORTED",
} as const;
export type ArgocdErrorCode = (typeof ArgocdErrorCode)[keyof typeof ArgocdErrorCode];

/** Converts `ArgocdErrorCode` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdErrorCodeSerializer = {
  parse(json: any, path = "$"): ArgocdErrorCode {
    return decodeString(json, path) as ArgocdErrorCode;
  },

  serialize(value: ArgocdErrorCode | (string & {})): any {
    return value;
  },
};
