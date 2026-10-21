# this file is @generated
"""Container apps git source API."""

from __future__ import annotations

import functools

from .common import (
    ApiBaseAsync,
    ApiBaseSync,
)
from .container_apps_git_source_container_apps import (
    AsyncContainerAppsGitSourceContainerApps,
    AsyncContainerAppsGitSourceContainerAppsWithRawResponse,
    ContainerAppsGitSourceContainerApps,
    ContainerAppsGitSourceContainerAppsWithRawResponse,
)
from .container_apps_git_source_harbors import (
    AsyncContainerAppsGitSourceHarbors,
    AsyncContainerAppsGitSourceHarborsWithRawResponse,
    ContainerAppsGitSourceHarbors,
    ContainerAppsGitSourceHarborsWithRawResponse,
)


class AsyncContainerAppsGitSource(ApiBaseAsync):
    """Container apps git source API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncContainerAppsGitSourceWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncContainerAppsGitSourceWithRawResponse(self)

    @functools.cached_property
    def container_apps(self) -> AsyncContainerAppsGitSourceContainerApps:
        """The container apps API."""
        return AsyncContainerAppsGitSourceContainerApps(self._cfg, self._httpx_client)

    @functools.cached_property
    def harbors(self) -> AsyncContainerAppsGitSourceHarbors:
        """The harbors API."""
        return AsyncContainerAppsGitSourceHarbors(self._cfg, self._httpx_client)


class AsyncContainerAppsGitSourceWithRawResponse:
    """The methods of :class:`AsyncContainerAppsGitSource`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncContainerAppsGitSource) -> None:
        self._resource = resource

    @property
    def container_apps(self) -> AsyncContainerAppsGitSourceContainerAppsWithRawResponse:
        """The container apps API."""
        return AsyncContainerAppsGitSourceContainerAppsWithRawResponse(
            self._resource.container_apps
        )

    @property
    def harbors(self) -> AsyncContainerAppsGitSourceHarborsWithRawResponse:
        """The harbors API."""
        return AsyncContainerAppsGitSourceHarborsWithRawResponse(self._resource.harbors)


class ContainerAppsGitSource(ApiBaseSync):
    """Container apps git source API."""

    @property
    def with_raw_response(self) -> ContainerAppsGitSourceWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ContainerAppsGitSourceWithRawResponse(self)

    @functools.cached_property
    def container_apps(self) -> ContainerAppsGitSourceContainerApps:
        """The container apps API."""
        return ContainerAppsGitSourceContainerApps(self._cfg, self._httpx_client)

    @functools.cached_property
    def harbors(self) -> ContainerAppsGitSourceHarbors:
        """The harbors API."""
        return ContainerAppsGitSourceHarbors(self._cfg, self._httpx_client)


class ContainerAppsGitSourceWithRawResponse:
    """The methods of :class:`ContainerAppsGitSource`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ContainerAppsGitSource) -> None:
        self._resource = resource

    @property
    def container_apps(self) -> ContainerAppsGitSourceContainerAppsWithRawResponse:
        """The container apps API."""
        return ContainerAppsGitSourceContainerAppsWithRawResponse(
            self._resource.container_apps
        )

    @property
    def harbors(self) -> ContainerAppsGitSourceHarborsWithRawResponse:
        """The harbors API."""
        return ContainerAppsGitSourceHarborsWithRawResponse(self._resource.harbors)
