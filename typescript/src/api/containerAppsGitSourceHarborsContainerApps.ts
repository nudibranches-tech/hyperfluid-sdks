// this file is @generated

import {
  type LinkForgejoCredentialRequest,
  LinkForgejoCredentialRequestSerializer,
} from "../models/linkForgejoCredentialRequest.js";
import {
  type LinkForgejoCredentialResponse,
  LinkForgejoCredentialResponseSerializer,
} from "../models/linkForgejoCredentialResponse.js";
import {
  type PreviewImageSourceRequest,
  PreviewImageSourceRequestSerializer,
} from "../models/previewImageSourceRequest.js";
import {
  type PreviewImageSourceResponse,
  PreviewImageSourceResponseSerializer,
} from "../models/previewImageSourceResponse.js";
import {
  type TestGitCredentialRequest,
  TestGitCredentialRequestSerializer,
} from "../models/testGitCredentialRequest.js";
import {
  type TestGitCredentialResponse,
  TestGitCredentialResponseSerializer,
} from "../models/testGitCredentialResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The container apps git source harbors container apps operations, reached through the client's `containerAppsGitSource.harbors.containerApps`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ContainerAppsGitSourceHarborsContainerApps {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/forgejo-credential`. */
  public imageSourceForgejoCredential(
    organizationId: string,
    harborId: string,
    linkForgejoCredentialRequest: LinkForgejoCredentialRequest,
    requestOptions?: RequestOptions
  ): APIPromise<LinkForgejoCredentialResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/forgejo-credential"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      LinkForgejoCredentialRequestSerializer.serialize(linkForgejoCredentialRequest)
    );
    return request.send(
      this.requestCtx,
      LinkForgejoCredentialResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/preview`. */
  public previewImageSource(
    organizationId: string,
    harborId: string,
    previewImageSourceRequest: PreviewImageSourceRequest,
    requestOptions?: RequestOptions
  ): APIPromise<PreviewImageSourceResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/preview"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      PreviewImageSourceRequestSerializer.serialize(previewImageSourceRequest)
    );
    return request.send(
      this.requestCtx,
      PreviewImageSourceResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/test-credential`. */
  public testGitCredential(
    organizationId: string,
    harborId: string,
    testGitCredentialRequest: TestGitCredentialRequest,
    requestOptions?: RequestOptions
  ): APIPromise<TestGitCredentialResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/test-credential"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      TestGitCredentialRequestSerializer.serialize(testGitCredentialRequest)
    );
    return request.send(
      this.requestCtx,
      TestGitCredentialResponseSerializer.parse,
      requestOptions
    );
  }
}
