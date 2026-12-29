# this file is @generated
"""Support tickets API."""

from __future__ import annotations

import builtins
import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateSupportTicketRequest,
    SupportTicketEventResponse,
    SupportTicketResponse,
    TicketCategory,
    TicketCategoryLiteral,
    TicketPriority,
    TicketPriorityLiteral,
    TicketStatus,
    TicketStatusLiteral,
    UpdateTicketStatusRequest,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
    serialize_query_params,
)
from .support_tickets_messages import (
    AsyncSupportTicketsMessages,
    AsyncSupportTicketsMessagesWithRawResponse,
    SupportTicketsMessages,
    SupportTicketsMessagesWithRawResponse,
)

if t.TYPE_CHECKING:
    pass


class AsyncSupportTickets(ApiBaseAsync):
    """Support tickets API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncSupportTicketsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncSupportTicketsWithRawResponse(self)

    @functools.cached_property
    def messages(self) -> AsyncSupportTicketsMessages:
        """The messages API."""
        return AsyncSupportTicketsMessages(self._cfg, self._httpx_client)

    async def list(
        self,
        organization_id: UUID,
        *,
        status: TicketStatus | TicketStatusLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[SupportTicketResponse]:
        """`GET /api/v1/organizations/{organization_id}/support/tickets`.

        :param status: Restrict to one status. Absent returns every ticket the caller can see."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/support/tickets",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "status": status,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[SupportTicketResponse])

    async def create(
        self,
        organization_id: UUID,
        *,
        body_markdown: str,
        subject: str,
        category: TicketCategory | TicketCategoryLiteral | None | Unset = UNSET,
        harbor_id: UUID | None | Unset = UNSET,
        hyperfluid_version: str | None | Unset = UNSET,
        locale: str | None | Unset = UNSET,
        priority: TicketPriority | TicketPriorityLiteral | None | Unset = UNSET,
        resource_id: str | None | Unset = UNSET,
        resource_kind: str | None | Unset = UNSET,
        route: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SupportTicketResponse:
        """`POST /api/v1/organizations/{organization_id}/support/tickets`.

        :param harbor_id: Context carried from the page the reporter was on. Everything here is shown to them on the form before the ticket is sent — the console collects nothing the customer has not seen.
        :param locale: Locale of the reporter's browser, as a language tag (`fr-FR`).
        :param route: Path of the console page the reporter came from."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/support/tickets",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateSupportTicketRequest(
                        body_markdown=body_markdown,
                        category=category,
                        harbor_id=harbor_id,
                        hyperfluid_version=hyperfluid_version,
                        locale=locale,
                        priority=priority,
                        resource_id=resource_id,
                        resource_kind=resource_kind,
                        route=route,
                        subject=subject,
                    ),
                    CreateSupportTicketRequest,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, SupportTicketResponse)

    async def retrieve(
        self,
        organization_id: UUID,
        ticket_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SupportTicketResponse:
        """`GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/support/tickets/{ticket_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "ticket_id": encode_path_param(
                        "ticket_id", ticket_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, SupportTicketResponse)

    async def list_events(
        self,
        organization_id: UUID,
        ticket_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[SupportTicketEventResponse]:
        """`GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "ticket_id": encode_path_param(
                        "ticket_id", ticket_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[SupportTicketEventResponse])

    async def status(
        self,
        organization_id: UUID,
        ticket_id: UUID,
        *,
        status: TicketStatus | TicketStatusLiteral,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SupportTicketResponse:
        """`POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/status`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/status",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "ticket_id": encode_path_param(
                        "ticket_id", ticket_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateTicketStatusRequest(
                        status=status,
                    ),
                    UpdateTicketStatusRequest,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, SupportTicketResponse)


class AsyncSupportTicketsWithRawResponse:
    """The methods of :class:`AsyncSupportTickets`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncSupportTickets) -> None:
        self._resource = resource
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.list_events = async_to_raw_response_wrapper(resource.list_events)
        self.status = async_to_raw_response_wrapper(resource.status)

    @property
    def messages(self) -> AsyncSupportTicketsMessagesWithRawResponse:
        """The messages API."""
        return AsyncSupportTicketsMessagesWithRawResponse(self._resource.messages)


class SupportTickets(ApiBaseSync):
    """Support tickets API."""

    @property
    def with_raw_response(self) -> SupportTicketsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return SupportTicketsWithRawResponse(self)

    @functools.cached_property
    def messages(self) -> SupportTicketsMessages:
        """The messages API."""
        return SupportTicketsMessages(self._cfg, self._httpx_client)

    def list(
        self,
        organization_id: UUID,
        *,
        status: TicketStatus | TicketStatusLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[SupportTicketResponse]:
        """`GET /api/v1/organizations/{organization_id}/support/tickets`.

        :param status: Restrict to one status. Absent returns every ticket the caller can see."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/support/tickets",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "status": status,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[SupportTicketResponse])

    def create(
        self,
        organization_id: UUID,
        *,
        body_markdown: str,
        subject: str,
        category: TicketCategory | TicketCategoryLiteral | None | Unset = UNSET,
        harbor_id: UUID | None | Unset = UNSET,
        hyperfluid_version: str | None | Unset = UNSET,
        locale: str | None | Unset = UNSET,
        priority: TicketPriority | TicketPriorityLiteral | None | Unset = UNSET,
        resource_id: str | None | Unset = UNSET,
        resource_kind: str | None | Unset = UNSET,
        route: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SupportTicketResponse:
        """`POST /api/v1/organizations/{organization_id}/support/tickets`.

        :param harbor_id: Context carried from the page the reporter was on. Everything here is shown to them on the form before the ticket is sent — the console collects nothing the customer has not seen.
        :param locale: Locale of the reporter's browser, as a language tag (`fr-FR`).
        :param route: Path of the console page the reporter came from."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/support/tickets",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateSupportTicketRequest(
                        body_markdown=body_markdown,
                        category=category,
                        harbor_id=harbor_id,
                        hyperfluid_version=hyperfluid_version,
                        locale=locale,
                        priority=priority,
                        resource_id=resource_id,
                        resource_kind=resource_kind,
                        route=route,
                        subject=subject,
                    ),
                    CreateSupportTicketRequest,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, SupportTicketResponse)

    def retrieve(
        self,
        organization_id: UUID,
        ticket_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SupportTicketResponse:
        """`GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/support/tickets/{ticket_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "ticket_id": encode_path_param(
                        "ticket_id", ticket_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, SupportTicketResponse)

    def list_events(
        self,
        organization_id: UUID,
        ticket_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[SupportTicketEventResponse]:
        """`GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "ticket_id": encode_path_param(
                        "ticket_id", ticket_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, list[SupportTicketEventResponse])

    def status(
        self,
        organization_id: UUID,
        ticket_id: UUID,
        *,
        status: TicketStatus | TicketStatusLiteral,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SupportTicketResponse:
        """`POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/status`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/status",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "ticket_id": encode_path_param(
                        "ticket_id", ticket_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateTicketStatusRequest(
                        status=status,
                    ),
                    UpdateTicketStatusRequest,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, SupportTicketResponse)


class SupportTicketsWithRawResponse:
    """The methods of :class:`SupportTickets`, returning an :class:`APIResponse`."""

    def __init__(self, resource: SupportTickets) -> None:
        self._resource = resource
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.list_events = to_raw_response_wrapper(resource.list_events)
        self.status = to_raw_response_wrapper(resource.status)

    @property
    def messages(self) -> SupportTicketsMessagesWithRawResponse:
        """The messages API."""
        return SupportTicketsMessagesWithRawResponse(self._resource.messages)
