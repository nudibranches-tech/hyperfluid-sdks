# this file is @generated
"""Support API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateSupportMessageRequest,
    CreateSupportTicketRequest,
    SupportTicketEventResponse,
    SupportTicketMessageResponse,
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


class AsyncSupport(ApiBaseAsync):
    """Support API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncSupportWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncSupportWithRawResponse(self)

    async def list_tickets(
        self,
        organization_id: UUID,
        *,
        status: TicketStatus | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[SupportTicketResponse]:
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

    async def create_ticket(
        self,
        organization_id: UUID,
        *,
        body_markdown: str,
        subject: str,
        category: TicketCategory | TicketCategoryLiteral | None | Unset = UNSET,
        harbor_id: UUID | None | Unset = UNSET,
        hyperfluid_version: str | None | Unset = UNSET,
        priority: TicketPriority | TicketPriorityLiteral | None | Unset = UNSET,
        resource_id: str | None | Unset = UNSET,
        resource_kind: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SupportTicketResponse:
        """`POST /api/v1/organizations/{organization_id}/support/tickets`.

        :param harbor_id: Context carried from the page the reporter was on. Everything here is shown to them on the form before the ticket is sent — the console collects nothing the customer has not seen."""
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
                        category=t.cast("TicketCategory | None | Unset", category),
                        harbor_id=harbor_id,
                        hyperfluid_version=hyperfluid_version,
                        priority=t.cast("TicketPriority | None | Unset", priority),
                        resource_id=resource_id,
                        resource_kind=resource_kind,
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

    async def retrieve_ticket(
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

    async def list_ticket_events(
        self,
        organization_id: UUID,
        ticket_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[SupportTicketEventResponse]:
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

    async def list_ticket_messages(
        self,
        organization_id: UUID,
        ticket_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[SupportTicketMessageResponse]:
        """`GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages",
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
        return decode_response(response, list[SupportTicketMessageResponse])

    async def create_ticket_message(
        self,
        organization_id: UUID,
        ticket_id: UUID,
        *,
        body_markdown: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SupportTicketMessageResponse:
        """`POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "ticket_id": encode_path_param(
                        "ticket_id", ticket_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateSupportMessageRequest(
                        body_markdown=body_markdown,
                    ),
                    CreateSupportMessageRequest,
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
        return decode_response(response, SupportTicketMessageResponse)

    async def status_ticket(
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
                        status=t.cast("TicketStatus", status),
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


class AsyncSupportWithRawResponse:
    """The methods of :class:`AsyncSupport`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncSupport) -> None:
        self.list_tickets = async_to_raw_response_wrapper(resource.list_tickets)
        self.create_ticket = async_to_raw_response_wrapper(resource.create_ticket)
        self.retrieve_ticket = async_to_raw_response_wrapper(resource.retrieve_ticket)
        self.list_ticket_events = async_to_raw_response_wrapper(
            resource.list_ticket_events
        )
        self.list_ticket_messages = async_to_raw_response_wrapper(
            resource.list_ticket_messages
        )
        self.create_ticket_message = async_to_raw_response_wrapper(
            resource.create_ticket_message
        )
        self.status_ticket = async_to_raw_response_wrapper(resource.status_ticket)


class Support(ApiBaseSync):
    """Support API."""

    @property
    def with_raw_response(self) -> SupportWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return SupportWithRawResponse(self)

    def list_tickets(
        self,
        organization_id: UUID,
        *,
        status: TicketStatus | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[SupportTicketResponse]:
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

    def create_ticket(
        self,
        organization_id: UUID,
        *,
        body_markdown: str,
        subject: str,
        category: TicketCategory | TicketCategoryLiteral | None | Unset = UNSET,
        harbor_id: UUID | None | Unset = UNSET,
        hyperfluid_version: str | None | Unset = UNSET,
        priority: TicketPriority | TicketPriorityLiteral | None | Unset = UNSET,
        resource_id: str | None | Unset = UNSET,
        resource_kind: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SupportTicketResponse:
        """`POST /api/v1/organizations/{organization_id}/support/tickets`.

        :param harbor_id: Context carried from the page the reporter was on. Everything here is shown to them on the form before the ticket is sent — the console collects nothing the customer has not seen."""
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
                        category=t.cast("TicketCategory | None | Unset", category),
                        harbor_id=harbor_id,
                        hyperfluid_version=hyperfluid_version,
                        priority=t.cast("TicketPriority | None | Unset", priority),
                        resource_id=resource_id,
                        resource_kind=resource_kind,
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

    def retrieve_ticket(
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

    def list_ticket_events(
        self,
        organization_id: UUID,
        ticket_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[SupportTicketEventResponse]:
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

    def list_ticket_messages(
        self,
        organization_id: UUID,
        ticket_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[SupportTicketMessageResponse]:
        """`GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages",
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
        return decode_response(response, list[SupportTicketMessageResponse])

    def create_ticket_message(
        self,
        organization_id: UUID,
        ticket_id: UUID,
        *,
        body_markdown: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SupportTicketMessageResponse:
        """`POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "ticket_id": encode_path_param(
                        "ticket_id", ticket_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateSupportMessageRequest(
                        body_markdown=body_markdown,
                    ),
                    CreateSupportMessageRequest,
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
        return decode_response(response, SupportTicketMessageResponse)

    def status_ticket(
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
                        status=t.cast("TicketStatus", status),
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


class SupportWithRawResponse:
    """The methods of :class:`Support`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Support) -> None:
        self.list_tickets = to_raw_response_wrapper(resource.list_tickets)
        self.create_ticket = to_raw_response_wrapper(resource.create_ticket)
        self.retrieve_ticket = to_raw_response_wrapper(resource.retrieve_ticket)
        self.list_ticket_events = to_raw_response_wrapper(resource.list_ticket_events)
        self.list_ticket_messages = to_raw_response_wrapper(
            resource.list_ticket_messages
        )
        self.create_ticket_message = to_raw_response_wrapper(
            resource.create_ticket_message
        )
        self.status_ticket = to_raw_response_wrapper(resource.status_ticket)
