# this file is @generated
"""Managed postgre sq ls harbors API."""

from __future__ import annotations

import functools

from .common import (
    ApiBaseAsync,
    ApiBaseSync,
)
from .managed_postgre_sq_ls_harbors_managed_postgresqls import (
    AsyncManagedPostgreSqLsHarborsManagedPostgresqls,
    AsyncManagedPostgreSqLsHarborsManagedPostgresqlsWithRawResponse,
    ManagedPostgreSqLsHarborsManagedPostgresqls,
    ManagedPostgreSqLsHarborsManagedPostgresqlsWithRawResponse,
)


class AsyncManagedPostgreSqLsHarbors(ApiBaseAsync):
    """Managed postgre sq ls harbors API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncManagedPostgreSqLsHarborsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncManagedPostgreSqLsHarborsWithRawResponse(self)

    @functools.cached_property
    def managed_postgresqls(self) -> AsyncManagedPostgreSqLsHarborsManagedPostgresqls:
        """The managed postgresqls API."""
        return AsyncManagedPostgreSqLsHarborsManagedPostgresqls(
            self._cfg, self._httpx_client
        )


class AsyncManagedPostgreSqLsHarborsWithRawResponse:
    """The methods of :class:`AsyncManagedPostgreSqLsHarbors`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncManagedPostgreSqLsHarbors) -> None:
        self._resource = resource

    @property
    def managed_postgresqls(
        self,
    ) -> AsyncManagedPostgreSqLsHarborsManagedPostgresqlsWithRawResponse:
        """The managed postgresqls API."""
        return AsyncManagedPostgreSqLsHarborsManagedPostgresqlsWithRawResponse(
            self._resource.managed_postgresqls
        )


class ManagedPostgreSqLsHarbors(ApiBaseSync):
    """Managed postgre sq ls harbors API."""

    @property
    def with_raw_response(self) -> ManagedPostgreSqLsHarborsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ManagedPostgreSqLsHarborsWithRawResponse(self)

    @functools.cached_property
    def managed_postgresqls(self) -> ManagedPostgreSqLsHarborsManagedPostgresqls:
        """The managed postgresqls API."""
        return ManagedPostgreSqLsHarborsManagedPostgresqls(
            self._cfg, self._httpx_client
        )


class ManagedPostgreSqLsHarborsWithRawResponse:
    """The methods of :class:`ManagedPostgreSqLsHarbors`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ManagedPostgreSqLsHarbors) -> None:
        self._resource = resource

    @property
    def managed_postgresqls(
        self,
    ) -> ManagedPostgreSqLsHarborsManagedPostgresqlsWithRawResponse:
        """The managed postgresqls API."""
        return ManagedPostgreSqLsHarborsManagedPostgresqlsWithRawResponse(
            self._resource.managed_postgresqls
        )
