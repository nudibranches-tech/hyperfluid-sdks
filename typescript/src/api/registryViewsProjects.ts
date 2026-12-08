// this file is @generated

import { RegistryViewsProjectsImages } from "./registryViewsProjectsImages.js";
import type { HyperfluidRequestContext } from "../request.js";

/**
 * The registry views projects operations, reached through the client's `registryViews.projects`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class RegistryViewsProjects {
  private _images?: RegistryViewsProjectsImages;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The images operations. */
  public get images(): RegistryViewsProjectsImages {
    this._images ??= new RegistryViewsProjectsImages(this.requestCtx);
    return this._images;
  }
}
