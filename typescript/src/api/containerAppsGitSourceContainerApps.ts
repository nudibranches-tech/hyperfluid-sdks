// this file is @generated

import { ContainerAppsGitSourceContainerAppsImageSource } from "./containerAppsGitSourceContainerAppsImageSource.js";
import type { HyperfluidRequestContext } from "../request.js";

/**
 * The container apps git source container apps operations, reached through the client's `containerAppsGitSource.containerApps`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ContainerAppsGitSourceContainerApps {
  private _imageSource?: ContainerAppsGitSourceContainerAppsImageSource;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The image source operations. */
  public get imageSource(): ContainerAppsGitSourceContainerAppsImageSource {
    this._imageSource ??= new ContainerAppsGitSourceContainerAppsImageSource(
      this.requestCtx
    );
    return this._imageSource;
  }
}
