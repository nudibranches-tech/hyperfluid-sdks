# this file is @generated
"""Helm conversion API."""

from __future__ import annotations

import functools

from .common import (
    ApiBaseAsync,
    ApiBaseSync,
)
from .helm_conversion_repositories import (
    AsyncHelmConversionRepositories,
    AsyncHelmConversionRepositoriesWithRawResponse,
    HelmConversionRepositories,
    HelmConversionRepositoriesWithRawResponse,
)
from .helm_conversion_runs import (
    AsyncHelmConversionRuns,
    AsyncHelmConversionRunsWithRawResponse,
    HelmConversionRuns,
    HelmConversionRunsWithRawResponse,
)
from .helm_conversion_settings import (
    AsyncHelmConversionSettings,
    AsyncHelmConversionSettingsWithRawResponse,
    HelmConversionSettings,
    HelmConversionSettingsWithRawResponse,
)


class AsyncHelmConversion(ApiBaseAsync):
    """Helm conversion API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncHelmConversionWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncHelmConversionWithRawResponse(self)

    @functools.cached_property
    def repositories(self) -> AsyncHelmConversionRepositories:
        """The repositories API."""
        return AsyncHelmConversionRepositories(self._cfg, self._httpx_client)

    @functools.cached_property
    def runs(self) -> AsyncHelmConversionRuns:
        """The runs API."""
        return AsyncHelmConversionRuns(self._cfg, self._httpx_client)

    @functools.cached_property
    def settings(self) -> AsyncHelmConversionSettings:
        """The settings API."""
        return AsyncHelmConversionSettings(self._cfg, self._httpx_client)


class AsyncHelmConversionWithRawResponse:
    """The methods of :class:`AsyncHelmConversion`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncHelmConversion) -> None:
        self._resource = resource

    @property
    def repositories(self) -> AsyncHelmConversionRepositoriesWithRawResponse:
        """The repositories API."""
        return AsyncHelmConversionRepositoriesWithRawResponse(
            self._resource.repositories
        )

    @property
    def runs(self) -> AsyncHelmConversionRunsWithRawResponse:
        """The runs API."""
        return AsyncHelmConversionRunsWithRawResponse(self._resource.runs)

    @property
    def settings(self) -> AsyncHelmConversionSettingsWithRawResponse:
        """The settings API."""
        return AsyncHelmConversionSettingsWithRawResponse(self._resource.settings)


class HelmConversion(ApiBaseSync):
    """Helm conversion API."""

    @property
    def with_raw_response(self) -> HelmConversionWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return HelmConversionWithRawResponse(self)

    @functools.cached_property
    def repositories(self) -> HelmConversionRepositories:
        """The repositories API."""
        return HelmConversionRepositories(self._cfg, self._httpx_client)

    @functools.cached_property
    def runs(self) -> HelmConversionRuns:
        """The runs API."""
        return HelmConversionRuns(self._cfg, self._httpx_client)

    @functools.cached_property
    def settings(self) -> HelmConversionSettings:
        """The settings API."""
        return HelmConversionSettings(self._cfg, self._httpx_client)


class HelmConversionWithRawResponse:
    """The methods of :class:`HelmConversion`, returning an :class:`APIResponse`."""

    def __init__(self, resource: HelmConversion) -> None:
        self._resource = resource

    @property
    def repositories(self) -> HelmConversionRepositoriesWithRawResponse:
        """The repositories API."""
        return HelmConversionRepositoriesWithRawResponse(self._resource.repositories)

    @property
    def runs(self) -> HelmConversionRunsWithRawResponse:
        """The runs API."""
        return HelmConversionRunsWithRawResponse(self._resource.runs)

    @property
    def settings(self) -> HelmConversionSettingsWithRawResponse:
        """The settings API."""
        return HelmConversionSettingsWithRawResponse(self._resource.settings)
