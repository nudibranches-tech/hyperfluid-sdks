# this file is @generated
"""Audit logs API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AuditLogEventType,
    AuditLogFreshness,
    DataDockType,
    ListSecurityDecisionsResponse,
    LiveAuditLog,
    PaginatedResponseAuditEntry,
    PaginatedResponseAuditEntryDataItem,
    PaginatedResponseListAuditLogItem,
    PaginatedResponseListAuditLogItemDataItem,
    SecurityDecisionLogResponse,
    SecuritySummaryResponse,
)
from ..serialization import UNSET, Unset
from ._pagination import (
    AsyncPaginator,
    OffsetPaging,
    PagePaging,
    SyncPage,
    async_first_page,
    first_page,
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


class AsyncAuditLogs(ApiBaseAsync):
    """Audit logs API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAuditLogsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAuditLogsWithRawResponse(self)

    def get_audit_logs_handler(
        self,
        *,
        organization_id: UUID,
        event_type: AuditLogEventType | None = None,
        data_dock_type: DataDockType | None = None,
        data_dock_id: UUID | None = None,
        user_id: UUID | None = None,
        start_date: str | None = None,
        end_date: str | None = None,
        resource_id: str | None = None,
        query_id: str | None = None,
        page: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[
        PaginatedResponseListAuditLogItemDataItem, PaginatedResponseListAuditLogItem
    ]:
        """List audit-log entries for an organization.

        :param organization_id: Organization ID (required)
        :param event_type: Filter by event type
        :param data_dock_type: Filter by data-dock type
        :param data_dock_id: Filter by data-dock ID
        :param user_id: Actor, as a console user id (not an OIDC subject)
        :param start_date: Start of the time window (ISO 8601)
        :param end_date: End of the time window (ISO 8601)
        :param resource_id: Filter to one targeted resource id
        :param query_id: Drill through to one Trino query's raw decisions; reads bronze, so only within its retention window
        :param page: Zero-based page index (default 0)
        :param limit: Page size (default 50, clamped to 1..=200)"""

        async def fetch(page_param: int | None) -> PaginatedResponseListAuditLogItem:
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
                            "page": page_param,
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
            return decode_response(response, PaginatedResponseListAuditLogItem)

        paging = PagePaging[
            PaginatedResponseListAuditLogItem, PaginatedResponseListAuditLogItemDataItem
        ](
            items=lambda body: body.data,
            first_page=0,
        )
        return AsyncPaginator(lambda: async_first_page(fetch, page, paging))

    def get_audit_log_handler(
        self,
        organization_id: UUID,
        *,
        kind: str | None = None,
        source: str | None = None,
        user_id: UUID | None = None,
        service_account_id: UUID | None = None,
        platform: bool | None = None,
        from_: str | None = None,
        to: str | None = None,
        page: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[
        PaginatedResponseAuditEntryDataItem, PaginatedResponseAuditEntry
    ]:
        """List the unified audit log for an organization.

        :param kind: `query` or `event`; anything else is a 400
        :param source: `trino` | `s3-gateway` | `console` | a data-dock type; unknown matches nothing, empty is a 400
        :param user_id: Actor, as a console user id (not an OIDC subject)
        :param service_account_id: Actor, as a console service_accounts id; ignored if `user_id` is also set
        :param platform: Actor: all of the platform's own provisioned clients in this org; ignored if `user_id` or `service_account_id` is set
        :param from_: Start of the time window (ISO 8601)
        :param to: End of the time window (ISO 8601)
        :param page: Zero-based page index (default 0)
        :param limit: Page size (default 50, clamped to 1..=200)"""

        async def fetch(page_param: int | None) -> PaginatedResponseAuditEntry:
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
                            "from": from_,
                            "to": to,
                            "page": page_param,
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
            return decode_response(response, PaginatedResponseAuditEntry)

        paging = PagePaging[
            PaginatedResponseAuditEntry, PaginatedResponseAuditEntryDataItem
        ](
            items=lambda body: body.data,
            first_page=0,
        )
        return AsyncPaginator(lambda: async_first_page(fetch, page, paging))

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

    def list_security_decisions(
        self,
        organization_id: UUID,
        *,
        user_id: str | None = None,
        data_dock_id: UUID | None = None,
        resource_path: str | None = None,
        decision: str | None = None,
        from_: str | None = None,
        to: str | None = None,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[SecurityDecisionLogResponse, ListSecurityDecisionsResponse]:
        """Query security decision audit logs.

        :param user_id: Filter by user ID
        :param data_dock_id: Filter by data dock ID
        :param resource_path: Filter by resource path prefix
        :param decision: Filter by decision (allow/deny)
        :param from_: Start timestamp (ISO 8601)
        :param to: End timestamp (ISO 8601)
        :param limit: Maximum results (default 100)
        :param offset: Pagination offset"""

        async def fetch(page_param: int | None) -> ListSecurityDecisionsResponse:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/orgs/{organization_id}/audit-logs/security-decisions",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "user_id": user_id,
                            "data_dock_id": data_dock_id,
                            "resource_path": resource_path,
                            "decision": decision,
                            "from": from_,
                            "to": to,
                            "limit": limit,
                            "offset": page_param,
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
            return decode_response(response, ListSecurityDecisionsResponse)

        paging = OffsetPaging[
            ListSecurityDecisionsResponse, SecurityDecisionLogResponse
        ](
            items=lambda body: body.logs,
        )
        return AsyncPaginator(lambda: async_first_page(fetch, offset, paging))

    async def retrieve_security_decisions_summary(
        self,
        organization_id: UUID,
        *,
        from_: str,
        to: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SecuritySummaryResponse:
        """Get security decision summary statistics.

        :param from_: Start timestamp (ISO 8601)
        :param to: End timestamp (ISO 8601)"""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/audit-logs/security-decisions/summary",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "from": from_,
                        "to": to,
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
        return decode_response(response, SecuritySummaryResponse)


class AsyncAuditLogsWithRawResponse:
    """The methods of :class:`AsyncAuditLogs`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAuditLogs) -> None:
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
        self.list_security_decisions = async_to_raw_response_wrapper(
            resource.list_security_decisions
        )
        self.retrieve_security_decisions_summary = async_to_raw_response_wrapper(
            resource.retrieve_security_decisions_summary
        )


class AuditLogs(ApiBaseSync):
    """Audit logs API."""

    @property
    def with_raw_response(self) -> AuditLogsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AuditLogsWithRawResponse(self)

    def get_audit_logs_handler(
        self,
        *,
        organization_id: UUID,
        event_type: AuditLogEventType | None = None,
        data_dock_type: DataDockType | None = None,
        data_dock_id: UUID | None = None,
        user_id: UUID | None = None,
        start_date: str | None = None,
        end_date: str | None = None,
        resource_id: str | None = None,
        query_id: str | None = None,
        page: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SyncPage[
        PaginatedResponseListAuditLogItemDataItem, PaginatedResponseListAuditLogItem
    ]:
        """List audit-log entries for an organization.

        :param organization_id: Organization ID (required)
        :param event_type: Filter by event type
        :param data_dock_type: Filter by data-dock type
        :param data_dock_id: Filter by data-dock ID
        :param user_id: Actor, as a console user id (not an OIDC subject)
        :param start_date: Start of the time window (ISO 8601)
        :param end_date: End of the time window (ISO 8601)
        :param resource_id: Filter to one targeted resource id
        :param query_id: Drill through to one Trino query's raw decisions; reads bronze, so only within its retention window
        :param page: Zero-based page index (default 0)
        :param limit: Page size (default 50, clamped to 1..=200)"""

        def fetch(page_param: int | None) -> PaginatedResponseListAuditLogItem:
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
                            "page": page_param,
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
            return decode_response(response, PaginatedResponseListAuditLogItem)

        paging = PagePaging[
            PaginatedResponseListAuditLogItem, PaginatedResponseListAuditLogItemDataItem
        ](
            items=lambda body: body.data,
            first_page=0,
        )
        return first_page(fetch, page, paging)

    def get_audit_log_handler(
        self,
        organization_id: UUID,
        *,
        kind: str | None = None,
        source: str | None = None,
        user_id: UUID | None = None,
        service_account_id: UUID | None = None,
        platform: bool | None = None,
        from_: str | None = None,
        to: str | None = None,
        page: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SyncPage[PaginatedResponseAuditEntryDataItem, PaginatedResponseAuditEntry]:
        """List the unified audit log for an organization.

        :param kind: `query` or `event`; anything else is a 400
        :param source: `trino` | `s3-gateway` | `console` | a data-dock type; unknown matches nothing, empty is a 400
        :param user_id: Actor, as a console user id (not an OIDC subject)
        :param service_account_id: Actor, as a console service_accounts id; ignored if `user_id` is also set
        :param platform: Actor: all of the platform's own provisioned clients in this org; ignored if `user_id` or `service_account_id` is set
        :param from_: Start of the time window (ISO 8601)
        :param to: End of the time window (ISO 8601)
        :param page: Zero-based page index (default 0)
        :param limit: Page size (default 50, clamped to 1..=200)"""

        def fetch(page_param: int | None) -> PaginatedResponseAuditEntry:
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
                            "from": from_,
                            "to": to,
                            "page": page_param,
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
            return decode_response(response, PaginatedResponseAuditEntry)

        paging = PagePaging[
            PaginatedResponseAuditEntry, PaginatedResponseAuditEntryDataItem
        ](
            items=lambda body: body.data,
            first_page=0,
        )
        return first_page(fetch, page, paging)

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

    def list_security_decisions(
        self,
        organization_id: UUID,
        *,
        user_id: str | None = None,
        data_dock_id: UUID | None = None,
        resource_path: str | None = None,
        decision: str | None = None,
        from_: str | None = None,
        to: str | None = None,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SyncPage[SecurityDecisionLogResponse, ListSecurityDecisionsResponse]:
        """Query security decision audit logs.

        :param user_id: Filter by user ID
        :param data_dock_id: Filter by data dock ID
        :param resource_path: Filter by resource path prefix
        :param decision: Filter by decision (allow/deny)
        :param from_: Start timestamp (ISO 8601)
        :param to: End timestamp (ISO 8601)
        :param limit: Maximum results (default 100)
        :param offset: Pagination offset"""

        def fetch(page_param: int | None) -> ListSecurityDecisionsResponse:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/orgs/{organization_id}/audit-logs/security-decisions",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "user_id": user_id,
                            "data_dock_id": data_dock_id,
                            "resource_path": resource_path,
                            "decision": decision,
                            "from": from_,
                            "to": to,
                            "limit": limit,
                            "offset": page_param,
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
            return decode_response(response, ListSecurityDecisionsResponse)

        paging = OffsetPaging[
            ListSecurityDecisionsResponse, SecurityDecisionLogResponse
        ](
            items=lambda body: body.logs,
        )
        return first_page(fetch, offset, paging)

    def retrieve_security_decisions_summary(
        self,
        organization_id: UUID,
        *,
        from_: str,
        to: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SecuritySummaryResponse:
        """Get security decision summary statistics.

        :param from_: Start timestamp (ISO 8601)
        :param to: End timestamp (ISO 8601)"""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/audit-logs/security-decisions/summary",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "from": from_,
                        "to": to,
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
        return decode_response(response, SecuritySummaryResponse)


class AuditLogsWithRawResponse:
    """The methods of :class:`AuditLogs`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AuditLogs) -> None:
        self.get_audit_logs_handler = to_raw_response_wrapper(
            resource.get_audit_logs_handler
        )
        self.get_audit_log_handler = to_raw_response_wrapper(
            resource.get_audit_log_handler
        )
        self.retrieve_freshness = to_raw_response_wrapper(resource.retrieve_freshness)
        self.retrieve_live = to_raw_response_wrapper(resource.retrieve_live)
        self.list_security_decisions = to_raw_response_wrapper(
            resource.list_security_decisions
        )
        self.retrieve_security_decisions_summary = to_raw_response_wrapper(
            resource.retrieve_security_decisions_summary
        )
