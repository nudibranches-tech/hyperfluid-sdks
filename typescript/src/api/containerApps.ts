// this file is @generated

import {
  type ContainerAppCrdSpecResponse,
  ContainerAppCrdSpecResponseSerializer,
} from "../models/containerAppCrdSpecResponse.js";
import {
  type ContainerAppPlatformUrlResponse,
  ContainerAppPlatformUrlResponseSerializer,
} from "../models/containerAppPlatformUrlResponse.js";
import {
  type ContainerAppPodInfo,
  ContainerAppPodInfoSerializer,
} from "../models/containerAppPodInfo.js";
import {
  type ContainerAppResponse,
  ContainerAppResponseSerializer,
} from "../models/containerAppResponse.js";
import {
  type CreateContainerAppCrdRequestBody,
  CreateContainerAppCrdRequestBodySerializer,
} from "../models/createContainerAppCrdRequestBody.js";
import {
  type CustomDomainAvailabilityResponse,
  CustomDomainAvailabilityResponseSerializer,
} from "../models/customDomainAvailabilityResponse.js";
import {
  type PatchContainerAppCrdRequestBody,
  PatchContainerAppCrdRequestBodySerializer,
} from "../models/patchContainerAppCrdRequestBody.js";
import {
  type PatchContainerAppRequestBody,
  PatchContainerAppRequestBodySerializer,
} from "../models/patchContainerAppRequestBody.js";
import {
  type ResourceTierCatalogResponse,
  ResourceTierCatalogResponseSerializer,
} from "../models/resourceTierCatalogResponse.js";
import {
  type TestImagePullRequestBody,
  TestImagePullRequestBodySerializer,
} from "../models/testImagePullRequestBody.js";
import {
  type TestImagePullResponse,
  TestImagePullResponseSerializer,
} from "../models/testImagePullResponse.js";
import {
  type TestOciLoginRequestBody,
  TestOciLoginRequestBodySerializer,
} from "../models/testOciLoginRequestBody.js";
import {
  type TestOciLoginResponse,
  TestOciLoginResponseSerializer,
} from "../models/testOciLoginResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { EventStream } from "../streaming.js";

/** The query and header parameters of `listPodLogs`. */
export interface ContainerAppsListPodLogsOptions {
  /** Number of tail lines to start from (default: 100) */
  tailLines?: number | undefined;
  /** Read logs from the previous (last terminated) container instance so crash-loop output survives a restart (default: false) */
  previous?: boolean | undefined;
}

/** The query and header parameters of `checkCustomDomainAvailability`. */
export interface ContainerAppsCheckCustomDomainAvailabilityOptions {
  /** FQDN to test, e.g. `app.acme.com`. Normalised server-side. */
  fqdn: string;
  /**
   * Container app the FQDN would be assigned to. When set, that app's own claim on
   * the FQDN is not reported as a conflict, so an edit dialog can re-submit
   * unchanged domains.
   */
  appId?: string | undefined;
}

/** The query and header parameters of `retrievePlatformUrl`. */
export interface ContainerAppsRetrievePlatformUrlOptions {
  /** The app name (slug) as it would be submitted on create. */
  name: string;
}

/** The container apps operations, reached through the client's `containerApps`. */
export class ContainerApps {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/caas/resource-tiers`. */
  public listCaasResourceTiers(
    requestOptions?: RequestOptions
  ): APIPromise<ResourceTierCatalogResponse> {
    const request = new HyperfluidRequest("GET", "/api/v1/caas/resource-tiers");

    return request.send(
      this.requestCtx,
      ResourceTierCatalogResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/container-apps/test-oci-login`. */
  public testOciLogin(
    organizationId: string,
    testOciLoginRequestBody: TestOciLoginRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<TestOciLoginResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/container-apps/test-oci-login"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(TestOciLoginRequestBodySerializer.serialize(testOciLoginRequestBody));
    return request.send(
      this.requestCtx,
      TestOciLoginResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}`. */
  public retrieve(
    organizationId: string,
    appId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ContainerAppResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/container-apps/{app_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    return request.send(
      this.requestCtx,
      ContainerAppResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}`. */
  public update(
    organizationId: string,
    appId: string,
    patchContainerAppRequestBody: PatchContainerAppRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<ContainerAppResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/container-apps/{app_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    request.setBody(
      PatchContainerAppRequestBodySerializer.serialize(patchContainerAppRequestBody)
    );
    return request.send(
      this.requestCtx,
      ContainerAppResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd`. */
  public retrieveCrd(
    organizationId: string,
    appId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ContainerAppCrdSpecResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    return request.send(
      this.requestCtx,
      ContainerAppCrdSpecResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd`. */
  public deleteCrd(
    organizationId: string,
    appId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd`. */
  public updateCrd(
    organizationId: string,
    appId: string,
    patchContainerAppCrdRequestBody: PatchContainerAppCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    request.setBody(
      PatchContainerAppCrdRequestBodySerializer.serialize(patchContainerAppCrdRequestBody)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart`. */
  public crdRestart(
    organizationId: string,
    appId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/logs`. */
  public listLogs(
    organizationId: string,
    appId: string,
    requestOptions?: RequestOptions
  ): APIPromise<EventStream> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/container-apps/{app_id}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    return request.sendEventStream(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods`. */
  public listPods(
    organizationId: string,
    appId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ContainerAppPodInfo[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/container-apps/{app_id}/pods"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => ContainerAppPodInfoSerializer.parse(item)),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs`. */
  public listPodLogs(
    organizationId: string,
    appId: string,
    podName: string,
    options?: ContainerAppsListPodLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<EventStream> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    request.setPathParam("pod_name", podName);
    request.setQueryParam("tail_lines", options?.tailLines);
    request.setQueryParam("previous", options?.previous);
    return request.sendEventStream(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/custom-domains/availability`. */
  public checkCustomDomainAvailability(
    organizationId: string,
    options: ContainerAppsCheckCustomDomainAvailabilityOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CustomDomainAvailabilityResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/custom-domains/availability"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("fqdn", options.fqdn);
    request.setQueryParam("app_id", options?.appId);
    return request.send(
      this.requestCtx,
      CustomDomainAvailabilityResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps`. */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ContainerAppResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => ContainerAppResponseSerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd`. */
  public createCrd(
    organizationId: string,
    harborId: string,
    createContainerAppCrdRequestBody: CreateContainerAppCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateContainerAppCrdRequestBodySerializer.serialize(
        createContainerAppCrdRequestBody
      )
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/platform-url`. */
  public retrievePlatformUrl(
    organizationId: string,
    harborId: string,
    options: ContainerAppsRetrievePlatformUrlOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ContainerAppPlatformUrlResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/platform-url"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("name", options.name);
    return request.send(
      this.requestCtx,
      ContainerAppPlatformUrlResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/test-image-pull`. */
  public testImagePull(
    organizationId: string,
    harborId: string,
    testImagePullRequestBody: TestImagePullRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<TestImagePullResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/test-image-pull"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      TestImagePullRequestBodySerializer.serialize(testImagePullRequestBody)
    );
    return request.send(
      this.requestCtx,
      TestImagePullResponseSerializer.parse,
      requestOptions
    );
  }
}
