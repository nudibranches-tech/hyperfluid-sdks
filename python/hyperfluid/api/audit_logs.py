# this file is @generated
"""Audit logs API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AuditLogEventType,
    AuditLogEventTypeLiteral,
    AuditLogFreshness,
    AuditLogPageAuditEntry,
    AuditLogPageAuditEntryDataItem,
    AuditLogPageListAuditLogItem,
    AuditLogPageListAuditLogItemDataItem,
    AuditLogProtocol,
    AuditLogProtocolLiteral,
    DataDockType,
    DataDockTypeLiteral,
    LiveAuditLog,
)
from ..serialization import UNSET, Unset
from ._pages import (
    AsyncAuditLogsGetAuditLogHandlerPage,
    AsyncAuditLogsGetAuditLogsHandlerPage,
    AuditLogsGetAuditLogHandlerPage,
    AuditLogsGetAuditLogsHandlerPage,
)
from ._pagination import (
    AsyncPaginator,
    CursorPaging,
)
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .audit_logs_security_decisions import (
    AsyncAuditLogsSecurityDecisions,
    AsyncAuditLogsSecurityDecisionsWithRawResponse,
    AuditLogsSecurityDecisions,
    AuditLogsSecurityDecisionsWithRawResponse,
)
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
    serialize_query_params,
)


class AsyncAuditLogs(ApiBaseAsync):
    """Audit logs API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAuditLogsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAuditLogsWithRawResponse(self)

    @functools.cached_property
    def security_decisions(self) -> AsyncAuditLogsSecurityDecisions:
        """The security decisions API."""
        return AsyncAuditLogsSecurityDecisions(self._cfg, self._httpx_client)

    def get_audit_logs_handler(
        self,
        *,
        organization_id: UUID,
        event_type: AuditLogEventType | AuditLogEventTypeLiteral | None = None,
        data_dock_type: DataDockType | DataDockTypeLiteral | None = None,
        data_dock_id: UUID | None = None,
        user_id: UUID | None = None,
        start_date: str | None = None,
        end_date: str | None = None,
        resource_id: str | None = None,
        query_id: str | None = None,
        cursor: str | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[
        AuditLogPageListAuditLogItemDataItem, AsyncAuditLogsGetAuditLogsHandlerPage
    ]:
        """List audit-log entries for an organization.

        :param organization_id: Organization ID (required)
        :param event_type: Filter by event type
        :param data_dock_type: Filter by data-dock type
        :param data_dock_id: Filter by data-dock ID
        :param user_id: Actor, as a console user id (not an OIDC subject)
        :param start_date: Start of the time window (ISO 8601). Defaults to 7 days before `end_date` (or now); the response's `window_start` says what was applied
        :param end_date: End of the time window (ISO 8601)
        :param resource_id: Filter to one targeted resource id
        :param query_id: Drill through to one Trino query's raw decisions; reads bronze, so only within its retention window
        :param cursor: The `next_cursor` of the previous page, unchanged; omit for the newest page
        :param limit: Page size (default 50, clamped to 1..=200)"""

        async def fetch(page_param: str | None) -> AuditLogPageListAuditLogItem:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/audit-logs",
                    query_params=serialize_query_params(
                        {
                            "organization_id": organization_id,
                            "event_type": event_type,
                            "data_dock_type": data_dock_type,
                            "data_dock_id": data_dock_id,
                            "user_id": user_id,
                            "start_date": start_date,
                            "end_date": end_date,
                            "resource_id": resource_id,
                            "query_id": query_id,
                            "cursor": page_param,
                            "limit": limit,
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
            return decode_response(response, AuditLogPageListAuditLogItem)

        paging = CursorPaging[
            AuditLogPageListAuditLogItem, AuditLogPageListAuditLogItemDataItem
        ](
            items=lambda body: body.data,
            next_cursor=lambda body: body.next_cursor,
        )
        return AsyncPaginator(
            lambda: AsyncAuditLogsGetAuditLogsHandlerPage._first(fetch, cursor, paging)
        )

    def get_audit_log_handler(
        self,
        organization_id: UUID,
        *,
        kind: str | None = None,
        source: str | None = None,
        user_id: UUID | None = None,
        service_account_id: UUID | None = None,
        platform: bool | None = None,
        event_type: AuditLogEventType | AuditLogEventTypeLiteral | None = None,
        protocol: AuditLogProtocol | AuditLogProtocolLiteral | None = None,
        login: str | None = None,
        session_id: str | None = None,
        from_: str | None = None,
        to: str | None = None,
        cursor: str | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[
        AuditLogPageAuditEntryDataItem, AsyncAuditLogsGetAuditLogHandlerPage
    ]:
        """List the unified audit log for an organization.

        :param kind: `query` or `event`; anything else is a 400
        :param source: `trino` | `s3-gateway` | `console` | a data-dock type; unknown matches nothing, empty is a 400
        :param user_id: Actor, as a console user id (not an OIDC subject)
        :param service_account_id: Actor, as a console service_accounts id; ignored if `user_id` is also set
        :param platform: Actor: all of the platform's own provisioned clients in this org; ignored if `user_id` or `service_account_id` is set
        :param event_type: Only rows of this event type; any type but `data_dock_opa_evaluation` excludes query rows
        :param protocol: Only object-storage gateway decisions served over this protocol (`s3` or `sftp`)
        :param login: Only SFTP session events and SFTP decisions of this login (as recorded, verified or not); empty is a 400
        :param session_id: Only SFTP session events and SFTP decisions of this session; empty is a 400
        :param from_: Start of the time window (ISO 8601). Defaults to 7 days before `to` (or now); the response's `window_start` says what was applied
        :param to: End of the time window (ISO 8601)
        :param cursor: The `next_cursor` of the previous page, unchanged; omit for the newest page
        :param limit: Page size (default 50, clamped to 1..=200)"""

        async def fetch(page_param: str | None) -> AuditLogPageAuditEntry:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/orgs/{organization_id}/audit-log",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "kind": kind,
                            "source": source,
                            "user_id": user_id,
                            "service_account_id": service_account_id,
                            "platform": platform,
                            "event_type": event_type,
                            "protocol": protocol,
                            "login": login,
                            "session_id": session_id,
                            "from": from_,
                            "to": to,
                            "cursor": page_param,
                            "limit": limit,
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
            return decode_response(response, AuditLogPageAuditEntry)

        paging = CursorPaging[AuditLogPageAuditEntry, AuditLogPageAuditEntryDataItem](
            items=lambda body: body.data,
            next_cursor=lambda body: body.next_cursor,
        )
        return AsyncPaginator(
            lambda: AsyncAuditLogsGetAuditLogHandlerPage._first(fetch, cursor, paging)
        )

    async def retrieve_freshness(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AuditLogFreshness:
        """How far the durable audit log has been rolled up."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/audit-log/freshness",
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
        return decode_response(response, AuditLogFreshness)

    async def retrieve_live(
        self,
        organization_id: UUID,
        *,
        source: str | None = None,
        user_id: UUID | None = None,
        service_account_id: UUID | None = None,
        platform: bool | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LiveAuditLog:
        """The live tail of the audit log: raw decisions not yet rolled up into the durable log.

        :param source: `trino` | `s3-gateway` | `console` | a data-dock type; unknown matches nothing, empty is a 400
        :param user_id: Actor, as a console user id (not an OIDC subject)
        :param service_account_id: Actor, as a console service_accounts id; ignored if `user_id` is also set
        :param platform: Actor: all of the platform's own provisioned clients in this org; ignored if `user_id` or `service_account_id` is set
        :param limit: Newest rows to return (default 100, clamped to 1..=200)"""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/audit-log/live",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "source": source,
                        "user_id": user_id,
                        "service_account_id": service_account_id,
                        "platform": platform,
                        "limit": limit,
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
        return decode_response(response, LiveAuditLog)


class AsyncAuditLogsWithRawResponse:
    """The methods of :class:`AsyncAuditLogs`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAuditLogs) -> None:
        self._resource = resource
        self.get_audit_logs_handler = async_to_raw_response_wrapper(
            resource.get_audit_logs_handler
        )
        self.get_audit_log_handler = async_to_raw_response_wrapper(
            resource.get_audit_log_handler
        )
        self.retrieve_freshness = async_to_raw_response_wrapper(
            resource.retrieve_freshness
        )
        self.retrieve_live = async_to_raw_response_wrapper(resource.retrieve_live)

    @property
    def security_decisions(self) -> AsyncAuditLogsSecurityDecisionsWithRawResponse:
        """The security decisions API."""
        return AsyncAuditLogsSecurityDecisionsWithRawResponse(
            self._resource.security_decisions
        )


class AuditLogs(ApiBaseSync):
    """Audit logs API."""

    @property
    def with_raw_response(self) -> AuditLogsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AuditLogsWithRawResponse(self)

    @functools.cached_property
    def security_decisions(self) -> AuditLogsSecurityDecisions:
        """The security decisions API."""
        return AuditLogsSecurityDecisions(self._cfg, self._httpx_client)

    def get_audit_logs_handler(
        self,
        *,
        organization_id: UUID,
        event_type: AuditLogEventType | AuditLogEventTypeLiteral | None = None,
        data_dock_type: DataDockType | DataDockTypeLiteral | None = None,
        data_dock_id: UUID | None = None,
        user_id: UUID | None = None,
        start_date: str | None = None,
        end_date: str | None = None,
        resource_id: str | None = None,
        query_id: str | None = None,
        cursor: str | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AuditLogsGetAuditLogsHandlerPage:
        """List audit-log entries for an organization.

        :param organization_id: Organization ID (required)
        :param event_type: Filter by event type
        :param data_dock_type: Filter by data-dock type
        :param data_dock_id: Filter by data-dock ID
        :param user_id: Actor, as a console user id (not an OIDC subject)
        :param start_date: Start of the time window (ISO 8601). Defaults to 7 days before `end_date` (or now); the response's `window_start` says what was applied
        :param end_date: End of the time window (ISO 8601)
        :param resource_id: Filter to one targeted resource id
        :param query_id: Drill through to one Trino query's raw decisions; reads bronze, so only within its retention window
        :param cursor: The `next_cursor` of the previous page, unchanged; omit for the newest page
        :param limit: Page size (default 50, clamped to 1..=200)"""

        def fetch(page_param: str | None) -> AuditLogPageListAuditLogItem:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/audit-logs",
                    query_params=serialize_query_params(
                        {
                            "organization_id": organization_id,
                            "event_type": event_type,
                            "data_dock_type": data_dock_type,
                            "data_dock_id": data_dock_id,
                            "user_id": user_id,
                            "start_date": start_date,
                            "end_date": end_date,
                            "resource_id": resource_id,
                            "query_id": query_id,
                            "cursor": page_param,
                            "limit": limit,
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
            return decode_response(response, AuditLogPageListAuditLogItem)

        paging = CursorPaging[
            AuditLogPageListAuditLogItem, AuditLogPageListAuditLogItemDataItem
        ](
            items=lambda body: body.data,
            next_cursor=lambda body: body.next_cursor,
        )
        return AuditLogsGetAuditLogsHandlerPage._first(fetch, cursor, paging)

    def get_audit_log_handler(
        self,
        organization_id: UUID,
        *,
        kind: str | None = None,
        source: str | None = None,
        user_id: UUID | None = None,
        service_account_id: UUID | None = None,
        platform: bool | None = None,
        event_type: AuditLogEventType | AuditLogEventTypeLiteral | None = None,
        protocol: AuditLogProtocol | AuditLogProtocolLiteral | None = None,
        login: str | None = None,
        session_id: str | None = None,
        from_: str | None = None,
        to: str | None = None,
        cursor: str | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AuditLogsGetAuditLogHandlerPage:
        """List the unified audit log for an organization.

        :param kind: `query` or `event`; anything else is a 400
        :param source: `trino` | `s3-gateway` | `console` | a data-dock type; unknown matches nothing, empty is a 400
        :param user_id: Actor, as a console user id (not an OIDC subject)
        :param service_account_id: Actor, as a console service_accounts id; ignored if `user_id` is also set
        :param platform: Actor: all of the platform's own provisioned clients in this org; ignored if `user_id` or `service_account_id` is set
        :param event_type: Only rows of this event type; any type but `data_dock_opa_evaluation` excludes query rows
        :param protocol: Only object-storage gateway decisions served over this protocol (`s3` or `sftp`)
        :param login: Only SFTP session events and SFTP decisions of this login (as recorded, verified or not); empty is a 400
        :param session_id: Only SFTP session events and SFTP decisions of this session; empty is a 400
        :param from_: Start of the time window (ISO 8601). Defaults to 7 days before `to` (or now); the response's `window_start` says what was applied
        :param to: End of the time window (ISO 8601)
        :param cursor: The `next_cursor` of the previous page, unchanged; omit for the newest page
        :param limit: Page size (default 50, clamped to 1..=200)"""

        def fetch(page_param: str | None) -> AuditLogPageAuditEntry:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/orgs/{organization_id}/audit-log",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "kind": kind,
                            "source": source,
                            "user_id": user_id,
                            "service_account_id": service_account_id,
                            "platform": platform,
                            "event_type": event_type,
                            "protocol": protocol,
                            "login": login,
                            "session_id": session_id,
                            "from": from_,
                            "to": to,
                            "cursor": page_param,
                            "limit": limit,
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
            return decode_response(response, AuditLogPageAuditEntry)

        paging = CursorPaging[AuditLogPageAuditEntry, AuditLogPageAuditEntryDataItem](
            items=lambda body: body.data,
            next_cursor=lambda body: body.next_cursor,
        )
        return AuditLogsGetAuditLogHandlerPage._first(fetch, cursor, paging)

    def retrieve_freshness(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AuditLogFreshness:
        """How far the durable audit log has been rolled up."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/audit-log/freshness",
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
        return decode_response(response, AuditLogFreshness)

    def retrieve_live(
        self,
        organization_id: UUID,
        *,
        source: str | None = None,
        user_id: UUID | None = None,
        service_account_id: UUID | None = None,
        platform: bool | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LiveAuditLog:
        """The live tail of the audit log: raw decisions not yet rolled up into the durable log.

        :param source: `trino` | `s3-gateway` | `console` | a data-dock type; unknown matches nothing, empty is a 400
        :param user_id: Actor, as a console user id (not an OIDC subject)
        :param service_account_id: Actor, as a console service_accounts id; ignored if `user_id` is also set
        :param platform: Actor: all of the platform's own provisioned clients in this org; ignored if `user_id` or `service_account_id` is set
        :param limit: Newest rows to return (default 100, clamped to 1..=200)"""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/audit-log/live",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "source": source,
                        "user_id": user_id,
                        "service_account_id": service_account_id,
                        "platform": platform,
                        "limit": limit,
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
        return decode_response(response, LiveAuditLog)


class AuditLogsWithRawResponse:
    """The methods of :class:`AuditLogs`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AuditLogs) -> None:
        self._resource = resource
        self.get_audit_logs_handler = to_raw_response_wrapper(
            resource.get_audit_logs_handler
        )
        self.get_audit_log_handler = to_raw_response_wrapper(
            resource.get_audit_log_handler
        )
        self.retrieve_freshness = to_raw_response_wrapper(resource.retrieve_freshness)
        self.retrieve_live = to_raw_response_wrapper(resource.retrieve_live)

    @property
    def security_decisions(self) -> AuditLogsSecurityDecisionsWithRawResponse:
        """The security decisions API."""
        return AuditLogsSecurityDecisionsWithRawResponse(
            self._resource.security_decisions
        )
