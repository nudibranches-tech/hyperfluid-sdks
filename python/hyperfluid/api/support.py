# this file is @generated
"""Support API."""

from __future__ import annotations

import functools

from .common import (
    ApiBaseAsync,
    ApiBaseSync,
)
from .support_tickets import (
    AsyncSupportTickets,
    AsyncSupportTicketsWithRawResponse,
    SupportTickets,
    SupportTicketsWithRawResponse,
)


class AsyncSupport(ApiBaseAsync):
    """Support API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncSupportWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncSupportWithRawResponse(self)

    @functools.cached_property
    def tickets(self) -> AsyncSupportTickets:
        """The tickets API."""
        return AsyncSupportTickets(self._cfg, self._httpx_client)


class AsyncSupportWithRawResponse:
    """The methods of :class:`AsyncSupport`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncSupport) -> None:
        self._resource = resource

    @property
    def tickets(self) -> AsyncSupportTicketsWithRawResponse:
        """The tickets API."""
        return AsyncSupportTicketsWithRawResponse(self._resource.tickets)


class Support(ApiBaseSync):
    """Support API."""

    @property
    def with_raw_response(self) -> SupportWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return SupportWithRawResponse(self)

    @functools.cached_property
    def tickets(self) -> SupportTickets:
        """The tickets API."""
        return SupportTickets(self._cfg, self._httpx_client)


class SupportWithRawResponse:
    """The methods of :class:`Support`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Support) -> None:
        self._resource = resource

    @property
    def tickets(self) -> SupportTicketsWithRawResponse:
        """The tickets API."""
        return SupportTicketsWithRawResponse(self._resource.tickets)
