// this file is @generated

import { RegistryViewsProjectsImages } from "./registryViewsProjectsImages.js";
import type { HyperfluidRequestContext } from "../request.js";

/** The registry views projects operations, reached through the client's `registryViews.projects`. */
export class RegistryViewsProjects {
  private _images?: RegistryViewsProjectsImages;
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The images operations. */
  public get images(): RegistryViewsProjectsImages {
    this._images ??= new RegistryViewsProjectsImages(this.requestCtx);
    return this._images;
  }
}
