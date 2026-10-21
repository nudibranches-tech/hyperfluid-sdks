// this file is @generated

import { ContainerAppsGitSourceContainerAppsImageSource } from "./containerAppsGitSourceContainerAppsImageSource.js";
import type { HyperfluidRequestContext } from "../request.js";

/** The container apps git source container apps operations, reached through the client's `containerAppsGitSource.containerApps`. */
export class ContainerAppsGitSourceContainerApps {
  private _imageSource?: ContainerAppsGitSourceContainerAppsImageSource;
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The image source operations. */
  public get imageSource(): ContainerAppsGitSourceContainerAppsImageSource {
    this._imageSource ??= new ContainerAppsGitSourceContainerAppsImageSource(
      this.requestCtx
    );
    return this._imageSource;
  }
}
