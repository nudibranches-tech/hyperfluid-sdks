# this file is @generated
"""Managed postgre sq ls API."""

from __future__ import annotations

import functools

from .common import (
    ApiBaseAsync,
    ApiBaseSync,
)
from .managed_postgre_sq_ls_harbors import (
    AsyncManagedPostgreSqLsHarbors,
    AsyncManagedPostgreSqLsHarborsWithRawResponse,
    ManagedPostgreSqLsHarbors,
    ManagedPostgreSqLsHarborsWithRawResponse,
)
from .managed_postgre_sq_ls_managed_postgresqls import (
    AsyncManagedPostgreSqLsManagedPostgresqls,
    AsyncManagedPostgreSqLsManagedPostgresqlsWithRawResponse,
    ManagedPostgreSqLsManagedPostgresqls,
    ManagedPostgreSqLsManagedPostgresqlsWithRawResponse,
)


class AsyncManagedPostgreSqLs(ApiBaseAsync):
    """Managed postgre sq ls API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncManagedPostgreSqLsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncManagedPostgreSqLsWithRawResponse(self)

    @functools.cached_property
    def harbors(self) -> AsyncManagedPostgreSqLsHarbors:
        """The harbors API."""
        return AsyncManagedPostgreSqLsHarbors(self._cfg, self._httpx_client)

    @functools.cached_property
    def managed_postgresqls(self) -> AsyncManagedPostgreSqLsManagedPostgresqls:
        """The managed postgresqls API."""
        return AsyncManagedPostgreSqLsManagedPostgresqls(self._cfg, self._httpx_client)


class AsyncManagedPostgreSqLsWithRawResponse:
    """The methods of :class:`AsyncManagedPostgreSqLs`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncManagedPostgreSqLs) -> None:
        self._resource = resource

    @property
    def harbors(self) -> AsyncManagedPostgreSqLsHarborsWithRawResponse:
        """The harbors API."""
        return AsyncManagedPostgreSqLsHarborsWithRawResponse(self._resource.harbors)

    @property
    def managed_postgresqls(
        self,
    ) -> AsyncManagedPostgreSqLsManagedPostgresqlsWithRawResponse:
        """The managed postgresqls API."""
        return AsyncManagedPostgreSqLsManagedPostgresqlsWithRawResponse(
            self._resource.managed_postgresqls
        )


class ManagedPostgreSqLs(ApiBaseSync):
    """Managed postgre sq ls API."""

    @property
    def with_raw_response(self) -> ManagedPostgreSqLsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ManagedPostgreSqLsWithRawResponse(self)

    @functools.cached_property
    def harbors(self) -> ManagedPostgreSqLsHarbors:
        """The harbors API."""
        return ManagedPostgreSqLsHarbors(self._cfg, self._httpx_client)

    @functools.cached_property
    def managed_postgresqls(self) -> ManagedPostgreSqLsManagedPostgresqls:
        """The managed postgresqls API."""
        return ManagedPostgreSqLsManagedPostgresqls(self._cfg, self._httpx_client)


class ManagedPostgreSqLsWithRawResponse:
    """The methods of :class:`ManagedPostgreSqLs`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ManagedPostgreSqLs) -> None:
        self._resource = resource

    @property
    def harbors(self) -> ManagedPostgreSqLsHarborsWithRawResponse:
        """The harbors API."""
        return ManagedPostgreSqLsHarborsWithRawResponse(self._resource.harbors)

    @property
    def managed_postgresqls(
        self,
    ) -> ManagedPostgreSqLsManagedPostgresqlsWithRawResponse:
        """The managed postgresqls API."""
        return ManagedPostgreSqLsManagedPostgresqlsWithRawResponse(
            self._resource.managed_postgresqls
        )
