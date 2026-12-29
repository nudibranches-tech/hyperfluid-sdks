// this file is @generated

import {
  type BucketTagsView,
  BucketTagsViewSerializer,
} from "../models/bucketTagsView.js";
import {
  type SetBucketTagsRequest,
  SetBucketTagsRequestSerializer,
} from "../models/setBucketTagsRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The buckets tags operations, reached through the client's `buckets.tags`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class BucketsTags {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Replaces the bucket's tag set. The answer comes once the storage backend
   * holds it, so the returned view is the applied one.
   */
  public update(
    harborId: string,
    bucketName: string,
    setBucketTagsRequest: SetBucketTagsRequest,
    requestOptions?: RequestOptions
  ): APIPromise<BucketTagsView> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/tags"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    request.setBody(SetBucketTagsRequestSerializer.serialize(setBucketTagsRequest));
    return request.send(this.requestCtx, BucketTagsViewSerializer.parse, requestOptions);
  }

  /**
   * Removes the bucket's tags. With the zone's tagging available the tag set
   * is emptied; with it unavailable (a create-time tag set the zone refused)
   * the setting is removed altogether, so the bucket's other changes stop
   * waiting on it.
   */
  public delete(
    harborId: string,
    bucketName: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/tags"
    );

    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("bucket_name", bucketName);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
