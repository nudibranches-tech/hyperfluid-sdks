# this file is @generated
"""Container apps git source container apps API."""

from __future__ import annotations

import functools

from .common import (
    ApiBaseAsync,
    ApiBaseSync,
)
from .container_apps_git_source_container_apps_image_source import (
    AsyncContainerAppsGitSourceContainerAppsImageSource,
    AsyncContainerAppsGitSourceContainerAppsImageSourceWithRawResponse,
    ContainerAppsGitSourceContainerAppsImageSource,
    ContainerAppsGitSourceContainerAppsImageSourceWithRawResponse,
)


class AsyncContainerAppsGitSourceContainerApps(ApiBaseAsync):
    """Container apps git source container apps API, for asyncio."""

    @property
    def with_raw_response(
        self,
    ) -> AsyncContainerAppsGitSourceContainerAppsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncContainerAppsGitSourceContainerAppsWithRawResponse(self)

    @functools.cached_property
    def image_source(self) -> AsyncContainerAppsGitSourceContainerAppsImageSource:
        """The image source API."""
        return AsyncContainerAppsGitSourceContainerAppsImageSource(
            self._cfg, self._httpx_client
        )


class AsyncContainerAppsGitSourceContainerAppsWithRawResponse:
    """The methods of :class:`AsyncContainerAppsGitSourceContainerApps`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncContainerAppsGitSourceContainerApps) -> None:
        self._resource = resource

    @property
    def image_source(
        self,
    ) -> AsyncContainerAppsGitSourceContainerAppsImageSourceWithRawResponse:
        """The image source API."""
        return AsyncContainerAppsGitSourceContainerAppsImageSourceWithRawResponse(
            self._resource.image_source
        )


class ContainerAppsGitSourceContainerApps(ApiBaseSync):
    """Container apps git source container apps API."""

    @property
    def with_raw_response(self) -> ContainerAppsGitSourceContainerAppsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ContainerAppsGitSourceContainerAppsWithRawResponse(self)

    @functools.cached_property
    def image_source(self) -> ContainerAppsGitSourceContainerAppsImageSource:
        """The image source API."""
        return ContainerAppsGitSourceContainerAppsImageSource(
            self._cfg, self._httpx_client
        )


class ContainerAppsGitSourceContainerAppsWithRawResponse:
    """The methods of :class:`ContainerAppsGitSourceContainerApps`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ContainerAppsGitSourceContainerApps) -> None:
        self._resource = resource

    @property
    def image_source(
        self,
    ) -> ContainerAppsGitSourceContainerAppsImageSourceWithRawResponse:
        """The image source API."""
        return ContainerAppsGitSourceContainerAppsImageSourceWithRawResponse(
            self._resource.image_source
        )
