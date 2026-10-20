# this file is @generated
"""Registry views projects API."""

from __future__ import annotations

import functools

from .common import (
    ApiBaseAsync,
    ApiBaseSync,
)
from .registry_views_projects_images import (
    AsyncRegistryViewsProjectsImages,
    AsyncRegistryViewsProjectsImagesWithRawResponse,
    RegistryViewsProjectsImages,
    RegistryViewsProjectsImagesWithRawResponse,
)


class AsyncRegistryViewsProjects(ApiBaseAsync):
    """Registry views projects API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncRegistryViewsProjectsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncRegistryViewsProjectsWithRawResponse(self)

    @functools.cached_property
    def images(self) -> AsyncRegistryViewsProjectsImages:
        """The images API."""
        return AsyncRegistryViewsProjectsImages(self._cfg, self._httpx_client)


class AsyncRegistryViewsProjectsWithRawResponse:
    """The methods of :class:`AsyncRegistryViewsProjects`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncRegistryViewsProjects) -> None:
        self._resource = resource

    @property
    def images(self) -> AsyncRegistryViewsProjectsImagesWithRawResponse:
        """The images API."""
        return AsyncRegistryViewsProjectsImagesWithRawResponse(self._resource.images)


class RegistryViewsProjects(ApiBaseSync):
    """Registry views projects API."""

    @property
    def with_raw_response(self) -> RegistryViewsProjectsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return RegistryViewsProjectsWithRawResponse(self)

    @functools.cached_property
    def images(self) -> RegistryViewsProjectsImages:
        """The images API."""
        return RegistryViewsProjectsImages(self._cfg, self._httpx_client)


class RegistryViewsProjectsWithRawResponse:
    """The methods of :class:`RegistryViewsProjects`, returning an :class:`APIResponse`."""

    def __init__(self, resource: RegistryViewsProjects) -> None:
        self._resource = resource

    @property
    def images(self) -> RegistryViewsProjectsImagesWithRawResponse:
        """The images API."""
        return RegistryViewsProjectsImagesWithRawResponse(self._resource.images)
