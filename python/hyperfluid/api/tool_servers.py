# this file is @generated
"""Tool servers API."""

from __future__ import annotations

import functools
import typing as t
from datetime import datetime
from uuid import UUID

from .. import models as _models
from ..models import (
    CallOutcome,
    CallOutcomeLiteral,
    McpUsageView,
)
from ..serialization import UNSET, Unset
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
from .tool_servers_servers import (
    AsyncToolServersServers,
    AsyncToolServersServersWithRawResponse,
    ToolServersServers,
    ToolServersServersWithRawResponse,
)


class AsyncToolServers(ApiBaseAsync):
    """Tool servers API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncToolServersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncToolServersWithRawResponse(self)

    @functools.cached_property
    def servers(self) -> AsyncToolServersServers:
        """The servers API."""
        return AsyncToolServersServers(self._cfg, self._httpx_client)

    async def retrieve_organization_mcp_gateway_usage(
        self,
        organization_id: UUID,
        *,
        from_: datetime | None = None,
        to: datetime | None = None,
        server: str | None = None,
        tool: str | None = None,
        caller: UUID | None = None,
        outcome: CallOutcome | CallOutcomeLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> McpUsageView:
        """The tool calls of the organization over a period, by server, tool, caller and outcome.
        `coverage` says which part of the period the numbers stand for: outside of it nothing is
        known.

        :param from_: RFC 3339. Seven days before `to` when left out. A period is at most 92 days.
        :param to: RFC 3339, exclusive. Now when left out.
        :param server: Name of a server.
        :param tool: Name of a tool.
        :param caller: Id of a caller, as answered."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/mcp-gateway/usage",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "from": from_,
                        "to": to,
                        "server": server,
                        "tool": tool,
                        "caller": caller,
                        "outcome": outcome,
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
        return decode_response(response, McpUsageView)


class AsyncToolServersWithRawResponse:
    """The methods of :class:`AsyncToolServers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncToolServers) -> None:
        self._resource = resource
        self.retrieve_organization_mcp_gateway_usage = async_to_raw_response_wrapper(
            resource.retrieve_organization_mcp_gateway_usage
        )

    @property
    def servers(self) -> AsyncToolServersServersWithRawResponse:
        """The servers API."""
        return AsyncToolServersServersWithRawResponse(self._resource.servers)


class ToolServers(ApiBaseSync):
    """Tool servers API."""

    @property
    def with_raw_response(self) -> ToolServersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ToolServersWithRawResponse(self)

    @functools.cached_property
    def servers(self) -> ToolServersServers:
        """The servers API."""
        return ToolServersServers(self._cfg, self._httpx_client)

    def retrieve_organization_mcp_gateway_usage(
        self,
        organization_id: UUID,
        *,
        from_: datetime | None = None,
        to: datetime | None = None,
        server: str | None = None,
        tool: str | None = None,
        caller: UUID | None = None,
        outcome: CallOutcome | CallOutcomeLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> McpUsageView:
        """The tool calls of the organization over a period, by server, tool, caller and outcome.
        `coverage` says which part of the period the numbers stand for: outside of it nothing is
        known.

        :param from_: RFC 3339. Seven days before `to` when left out. A period is at most 92 days.
        :param to: RFC 3339, exclusive. Now when left out.
        :param server: Name of a server.
        :param tool: Name of a tool.
        :param caller: Id of a caller, as answered."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/mcp-gateway/usage",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "from": from_,
                        "to": to,
                        "server": server,
                        "tool": tool,
                        "caller": caller,
                        "outcome": outcome,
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
        return decode_response(response, McpUsageView)


class ToolServersWithRawResponse:
    """The methods of :class:`ToolServers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ToolServers) -> None:
        self._resource = resource
        self.retrieve_organization_mcp_gateway_usage = to_raw_response_wrapper(
            resource.retrieve_organization_mcp_gateway_usage
        )

    @property
    def servers(self) -> ToolServersServersWithRawResponse:
        """The servers API."""
        return ToolServersServersWithRawResponse(self._resource.servers)
