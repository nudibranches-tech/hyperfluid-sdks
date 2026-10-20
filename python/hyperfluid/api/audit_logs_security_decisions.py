# this file is @generated
"""Audit logs security decisions API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ListSecurityDecisionsResponse,
    SecurityDecisionLogResponse,
    SecuritySummaryResponse,
)
from ..serialization import UNSET, Unset
from ._pages import (
    AsyncAuditLogsSecurityDecisionsListPage,
    AuditLogsSecurityDecisionsListPage,
)
from ._pagination import (
    AsyncPaginator,
    OffsetPaging,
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


class AsyncAuditLogsSecurityDecisions(ApiBaseAsync):
    """Audit logs security decisions API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAuditLogsSecurityDecisionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAuditLogsSecurityDecisionsWithRawResponse(self)

    def list(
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
    ) -> AsyncPaginator[
        SecurityDecisionLogResponse, AsyncAuditLogsSecurityDecisionsListPage
    ]:
        """Query security decision audit logs.

        :param user_id: Filter by user ID
        :param data_dock_id: Filter by data dock ID
        :param resource_path: Filter by resource path prefix
        :param decision: Filter by decision (allow/deny)
        :param from_: Start timestamp (ISO 8601). Defaults to 7 days before `to` (or now)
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
        return AsyncPaginator(
            lambda: AsyncAuditLogsSecurityDecisionsListPage._first(
                fetch, offset, paging
            )
        )

    async def retrieve_summary(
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


class AsyncAuditLogsSecurityDecisionsWithRawResponse:
    """The methods of :class:`AsyncAuditLogsSecurityDecisions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAuditLogsSecurityDecisions) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.retrieve_summary = async_to_raw_response_wrapper(resource.retrieve_summary)


class AuditLogsSecurityDecisions(ApiBaseSync):
    """Audit logs security decisions API."""

    @property
    def with_raw_response(self) -> AuditLogsSecurityDecisionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AuditLogsSecurityDecisionsWithRawResponse(self)

    def list(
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
    ) -> AuditLogsSecurityDecisionsListPage:
        """Query security decision audit logs.

        :param user_id: Filter by user ID
        :param data_dock_id: Filter by data dock ID
        :param resource_path: Filter by resource path prefix
        :param decision: Filter by decision (allow/deny)
        :param from_: Start timestamp (ISO 8601). Defaults to 7 days before `to` (or now)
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
        return AuditLogsSecurityDecisionsListPage._first(fetch, offset, paging)

    def retrieve_summary(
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


class AuditLogsSecurityDecisionsWithRawResponse:
    """The methods of :class:`AuditLogsSecurityDecisions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AuditLogsSecurityDecisions) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.retrieve_summary = to_raw_response_wrapper(resource.retrieve_summary)
