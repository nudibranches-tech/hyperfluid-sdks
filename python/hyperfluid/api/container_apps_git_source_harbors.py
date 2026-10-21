# this file is @generated
"""Container apps git source harbors API."""

from __future__ import annotations

import functools

from .common import (
    ApiBaseAsync,
    ApiBaseSync,
)
from .container_apps_git_source_harbors_container_apps import (
    AsyncContainerAppsGitSourceHarborsContainerApps,
    AsyncContainerAppsGitSourceHarborsContainerAppsWithRawResponse,
    ContainerAppsGitSourceHarborsContainerApps,
    ContainerAppsGitSourceHarborsContainerAppsWithRawResponse,
)


class AsyncContainerAppsGitSourceHarbors(ApiBaseAsync):
    """Container apps git source harbors API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncContainerAppsGitSourceHarborsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncContainerAppsGitSourceHarborsWithRawResponse(self)

    @functools.cached_property
    def container_apps(self) -> AsyncContainerAppsGitSourceHarborsContainerApps:
        """The container apps API."""
        return AsyncContainerAppsGitSourceHarborsContainerApps(
            self._cfg, self._httpx_client
        )


class AsyncContainerAppsGitSourceHarborsWithRawResponse:
    """The methods of :class:`AsyncContainerAppsGitSourceHarbors`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncContainerAppsGitSourceHarbors) -> None:
        self._resource = resource

    @property
    def container_apps(
        self,
    ) -> AsyncContainerAppsGitSourceHarborsContainerAppsWithRawResponse:
        """The container apps API."""
        return AsyncContainerAppsGitSourceHarborsContainerAppsWithRawResponse(
            self._resource.container_apps
        )


class ContainerAppsGitSourceHarbors(ApiBaseSync):
    """Container apps git source harbors API."""

    @property
    def with_raw_response(self) -> ContainerAppsGitSourceHarborsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ContainerAppsGitSourceHarborsWithRawResponse(self)

    @functools.cached_property
    def container_apps(self) -> ContainerAppsGitSourceHarborsContainerApps:
        """The container apps API."""
        return ContainerAppsGitSourceHarborsContainerApps(self._cfg, self._httpx_client)


class ContainerAppsGitSourceHarborsWithRawResponse:
    """The methods of :class:`ContainerAppsGitSourceHarbors`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ContainerAppsGitSourceHarbors) -> None:
        self._resource = resource

    @property
    def container_apps(
        self,
    ) -> ContainerAppsGitSourceHarborsContainerAppsWithRawResponse:
        """The container apps API."""
        return ContainerAppsGitSourceHarborsContainerAppsWithRawResponse(
            self._resource.container_apps
        )
