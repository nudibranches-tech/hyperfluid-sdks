# this file is @generated
"""Support tickets messages API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateSupportMessageRequest,
    SupportTicketMessageResponse,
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
)

if t.TYPE_CHECKING:
    pass


class AsyncSupportTicketsMessages(ApiBaseAsync):
    """Support tickets messages API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncSupportTicketsMessagesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncSupportTicketsMessagesWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        ticket_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[SupportTicketMessageResponse]:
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

    async def create(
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


class AsyncSupportTicketsMessagesWithRawResponse:
    """The methods of :class:`AsyncSupportTicketsMessages`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncSupportTicketsMessages) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)


class SupportTicketsMessages(ApiBaseSync):
    """Support tickets messages API."""

    @property
    def with_raw_response(self) -> SupportTicketsMessagesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return SupportTicketsMessagesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        ticket_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[SupportTicketMessageResponse]:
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

    def create(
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


class SupportTicketsMessagesWithRawResponse:
    """The methods of :class:`SupportTicketsMessages`, returning an :class:`APIResponse`."""

    def __init__(self, resource: SupportTicketsMessages) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
