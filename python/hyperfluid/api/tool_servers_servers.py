# this file is @generated
"""Tool servers servers API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    EnableMcpServerBody,
    McpServerCall,
    McpServerCallsView,
    McpServerChoices,
    McpServerDetail,
    McpServersView,
    SetMcpCredentialBody,
    UpdateMcpServerBody,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AsyncToolServersServersListCallsPage,
    ToolServersServersListCallsPage,
)
from ._pagination import (
    AsyncPaginator,
    CursorPaging,
)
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

if t.TYPE_CHECKING:
    from ..models import (
        McpServerChoicesParam,
    )


class AsyncToolServersServers(ApiBaseAsync):
    """Tool servers servers API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncToolServersServersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncToolServersServersWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> McpServersView:
        """The tool servers offered to the organization, with their approved tools, and those it
        enabled."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/mcp-gateway/servers",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, McpServersView)

    async def enable_mcp(
        self,
        organization_id: UUID,
        *,
        entry: str,
        choices: McpServerChoices | McpServerChoicesParam | None = None,
        name: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> McpServerDetail:
        """Enables an offered server. No tool is enabled unless it is chosen. The name is in the
        server's address and in key scopes: it never changes and is never used twice.

        :param entry: The catalog entry.
        :param name: The server's name, for good: it is in its address and in key scopes. The entry's when absent."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/mcp-gateway/servers",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    EnableMcpServerBody(
                        choices=choices,
                        entry=entry,
                        name=name,
                    ),
                    EnableMcpServerBody,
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
        return decode_response(response, McpServerDetail)

    async def retrieve(
        self,
        organization_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> McpServerDetail:
        """One server: its state, tools, limits, credential state and address."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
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
        return decode_response(response, McpServerDetail)

    async def update(
        self,
        organization_id: UUID,
        name: str,
        *,
        choices: McpServerChoices | McpServerChoicesParam,
        generation: int,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> McpServerDetail:
        """Replaces the chosen tools and limits.

        :param generation: `generation` of the server as it was read. Another one is a 409."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
                },
                json_body=to_json_value(
                    UpdateMcpServerBody(
                        choices=choices,
                        generation=generation,
                    ),
                    UpdateMcpServerBody,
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
        return decode_response(response, McpServerDetail)

    async def delete(
        self,
        organization_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Removes a server: calls stop, then the credential is erased. The name stays taken."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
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

    def list_calls(
        self,
        organization_id: UUID,
        name: str,
        *,
        hours: int | None = None,
        limit: int | None = None,
        cursor: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[McpServerCall, AsyncToolServersServersListCallsPage]:
        """The recent calls of one server, newest first: who called which tool, how it ended, why and
        for how long. What was sent and received is recorded nowhere.

        :param hours: How many hours back to look: 24 when left out, at most 168.
        :param limit: Lines per page: 20 when left out, at most 100.
        :param cursor: `next_cursor` of the page before."""

        async def fetch(page_param: str | None) -> McpServerCallsView:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/calls",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                        "name": name,
                    },
                    query_params=serialize_query_params(
                        {
                            "hours": hours,
                            "limit": limit,
                            "cursor": page_param,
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
            return decode_response(response, McpServerCallsView)

        paging = CursorPaging[McpServerCallsView, McpServerCall](
            items=lambda body: body.calls,
            next_cursor=lambda body: body.next_cursor,
        )
        return AsyncPaginator(
            lambda: AsyncToolServersServersListCallsPage._first(fetch, cursor, paging)
        )

    async def update_credential(
        self,
        organization_id: UUID,
        name: str,
        *,
        target_generation: int,
        token: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> McpServerDetail:
        """Stores the organization's credential, for the address on screen. Written and never answered
        back.

        :param target_generation: `target_generation` of the screen the token was typed in. Another current value refuses it: the token would go to another address.
        :param token: Sent as `Authorization: Bearer`. Never answered back."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/credential",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
                },
                json_body=to_json_value(
                    SetMcpCredentialBody(
                        target_generation=target_generation,
                        token=token,
                    ),
                    SetMcpCredentialBody,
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
        return decode_response(response, McpServerDetail)

    async def delete_credential(
        self,
        organization_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> McpServerDetail:
        """Erases the organization's credential."""
        response = await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/credential",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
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
        return decode_response(response, McpServerDetail)

    async def resume(
        self,
        organization_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> McpServerDetail:
        """Lets the enabled tools be called again."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/resume",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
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
        return decode_response(response, McpServerDetail)

    async def suspend(
        self,
        organization_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> McpServerDetail:
        """Stops every call of the organization to this server."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/suspend",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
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
        return decode_response(response, McpServerDetail)


class AsyncToolServersServersWithRawResponse:
    """The methods of :class:`AsyncToolServersServers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncToolServersServers) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.enable_mcp = async_to_raw_response_wrapper(resource.enable_mcp)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.list_calls = async_to_raw_response_wrapper(resource.list_calls)
        self.update_credential = async_to_raw_response_wrapper(
            resource.update_credential
        )
        self.delete_credential = async_to_raw_response_wrapper(
            resource.delete_credential
        )
        self.resume = async_to_raw_response_wrapper(resource.resume)
        self.suspend = async_to_raw_response_wrapper(resource.suspend)


class ToolServersServers(ApiBaseSync):
    """Tool servers servers API."""

    @property
    def with_raw_response(self) -> ToolServersServersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ToolServersServersWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> McpServersView:
        """The tool servers offered to the organization, with their approved tools, and those it
        enabled."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/mcp-gateway/servers",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, McpServersView)

    def enable_mcp(
        self,
        organization_id: UUID,
        *,
        entry: str,
        choices: McpServerChoices | McpServerChoicesParam | None = None,
        name: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> McpServerDetail:
        """Enables an offered server. No tool is enabled unless it is chosen. The name is in the
        server's address and in key scopes: it never changes and is never used twice.

        :param entry: The catalog entry.
        :param name: The server's name, for good: it is in its address and in key scopes. The entry's when absent."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/mcp-gateway/servers",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    EnableMcpServerBody(
                        choices=choices,
                        entry=entry,
                        name=name,
                    ),
                    EnableMcpServerBody,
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
        return decode_response(response, McpServerDetail)

    def retrieve(
        self,
        organization_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> McpServerDetail:
        """One server: its state, tools, limits, credential state and address."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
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
        return decode_response(response, McpServerDetail)

    def update(
        self,
        organization_id: UUID,
        name: str,
        *,
        choices: McpServerChoices | McpServerChoicesParam,
        generation: int,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> McpServerDetail:
        """Replaces the chosen tools and limits.

        :param generation: `generation` of the server as it was read. Another one is a 409."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
                },
                json_body=to_json_value(
                    UpdateMcpServerBody(
                        choices=choices,
                        generation=generation,
                    ),
                    UpdateMcpServerBody,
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
        return decode_response(response, McpServerDetail)

    def delete(
        self,
        organization_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Removes a server: calls stop, then the credential is erased. The name stays taken."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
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

    def list_calls(
        self,
        organization_id: UUID,
        name: str,
        *,
        hours: int | None = None,
        limit: int | None = None,
        cursor: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ToolServersServersListCallsPage:
        """The recent calls of one server, newest first: who called which tool, how it ended, why and
        for how long. What was sent and received is recorded nowhere.

        :param hours: How many hours back to look: 24 when left out, at most 168.
        :param limit: Lines per page: 20 when left out, at most 100.
        :param cursor: `next_cursor` of the page before."""

        def fetch(page_param: str | None) -> McpServerCallsView:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/calls",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                        "name": name,
                    },
                    query_params=serialize_query_params(
                        {
                            "hours": hours,
                            "limit": limit,
                            "cursor": page_param,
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
            return decode_response(response, McpServerCallsView)

        paging = CursorPaging[McpServerCallsView, McpServerCall](
            items=lambda body: body.calls,
            next_cursor=lambda body: body.next_cursor,
        )
        return ToolServersServersListCallsPage._first(fetch, cursor, paging)

    def update_credential(
        self,
        organization_id: UUID,
        name: str,
        *,
        target_generation: int,
        token: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> McpServerDetail:
        """Stores the organization's credential, for the address on screen. Written and never answered
        back.

        :param target_generation: `target_generation` of the screen the token was typed in. Another current value refuses it: the token would go to another address.
        :param token: Sent as `Authorization: Bearer`. Never answered back."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/credential",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
                },
                json_body=to_json_value(
                    SetMcpCredentialBody(
                        target_generation=target_generation,
                        token=token,
                    ),
                    SetMcpCredentialBody,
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
        return decode_response(response, McpServerDetail)

    def delete_credential(
        self,
        organization_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> McpServerDetail:
        """Erases the organization's credential."""
        response = self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/credential",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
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
        return decode_response(response, McpServerDetail)

    def resume(
        self,
        organization_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> McpServerDetail:
        """Lets the enabled tools be called again."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/resume",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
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
        return decode_response(response, McpServerDetail)

    def suspend(
        self,
        organization_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> McpServerDetail:
        """Stops every call of the organization to this server."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/mcp-gateway/servers/{name}/suspend",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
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
        return decode_response(response, McpServerDetail)


class ToolServersServersWithRawResponse:
    """The methods of :class:`ToolServersServers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ToolServersServers) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.enable_mcp = to_raw_response_wrapper(resource.enable_mcp)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.list_calls = to_raw_response_wrapper(resource.list_calls)
        self.update_credential = to_raw_response_wrapper(resource.update_credential)
        self.delete_credential = to_raw_response_wrapper(resource.delete_credential)
        self.resume = to_raw_response_wrapper(resource.resume)
        self.suspend = to_raw_response_wrapper(resource.suspend)
