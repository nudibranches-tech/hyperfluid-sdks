# this file is @generated
"""Orgs API."""

from __future__ import annotations

import functools

from .common import (
    ApiBaseAsync,
    ApiBaseSync,
)
from .orgs_data_docks import (
    AsyncOrgsDataDocks,
    AsyncOrgsDataDocksWithRawResponse,
    OrgsDataDocks,
    OrgsDataDocksWithRawResponse,
)


class AsyncOrgs(ApiBaseAsync):
    """Orgs API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncOrgsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncOrgsWithRawResponse(self)

    @functools.cached_property
    def data_docks(self) -> AsyncOrgsDataDocks:
        """The data docks API."""
        return AsyncOrgsDataDocks(self._cfg, self._httpx_client)


class AsyncOrgsWithRawResponse:
    """The methods of :class:`AsyncOrgs`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncOrgs) -> None:
        self._resource = resource

    @property
    def data_docks(self) -> AsyncOrgsDataDocksWithRawResponse:
        """The data docks API."""
        return AsyncOrgsDataDocksWithRawResponse(self._resource.data_docks)


class Orgs(ApiBaseSync):
    """Orgs API."""

    @property
    def with_raw_response(self) -> OrgsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return OrgsWithRawResponse(self)

    @functools.cached_property
    def data_docks(self) -> OrgsDataDocks:
        """The data docks API."""
        return OrgsDataDocks(self._cfg, self._httpx_client)


class OrgsWithRawResponse:
    """The methods of :class:`Orgs`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Orgs) -> None:
        self._resource = resource

    @property
    def data_docks(self) -> OrgsDataDocksWithRawResponse:
        """The data docks API."""
        return OrgsDataDocksWithRawResponse(self._resource.data_docks)
