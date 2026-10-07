# this file is @generated
"""Dev workstations audit API."""

from __future__ import annotations

import typing as t
from datetime import datetime
from uuid import UUID

from .. import models as _models
from ..models import (
    DevWorkstationAuditStatus,
    DevWorkstationTranscriptEntry,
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


class AsyncDevWorkstationsAudit(ApiBaseAsync):
    """Dev workstations audit API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDevWorkstationsAuditWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsAuditWithRawResponse(self)

    async def retrieve_dev_workstation_audit(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DevWorkstationAuditStatus:
        """`GET /api/dev/workstations/{id}/audit`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/audit",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, DevWorkstationAuditStatus)

    async def list_dev_workstation_audit_transcript(
        self,
        id: UUID,
        *,
        actor: UUID | None = None,
        start_date: datetime | None = None,
        end_date: datetime | None = None,
        page: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[DevWorkstationTranscriptEntry]:
        """`GET /api/dev/workstations/{id}/audit/transcript`.

        :param actor: Restrict to one actor. The common review is "what did this person do"."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/audit/transcript",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "actor": actor,
                        "start_date": start_date,
                        "end_date": end_date,
                        "page": page,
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
        return decode_response(response, list[DevWorkstationTranscriptEntry])


class AsyncDevWorkstationsAuditWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsAudit`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsAudit) -> None:
        self.retrieve_dev_workstation_audit = async_to_raw_response_wrapper(
            resource.retrieve_dev_workstation_audit
        )
        self.list_dev_workstation_audit_transcript = async_to_raw_response_wrapper(
            resource.list_dev_workstation_audit_transcript
        )


class DevWorkstationsAudit(ApiBaseSync):
    """Dev workstations audit API."""

    @property
    def with_raw_response(self) -> DevWorkstationsAuditWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsAuditWithRawResponse(self)

    def retrieve_dev_workstation_audit(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DevWorkstationAuditStatus:
        """`GET /api/dev/workstations/{id}/audit`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/audit",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, DevWorkstationAuditStatus)

    def list_dev_workstation_audit_transcript(
        self,
        id: UUID,
        *,
        actor: UUID | None = None,
        start_date: datetime | None = None,
        end_date: datetime | None = None,
        page: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[DevWorkstationTranscriptEntry]:
        """`GET /api/dev/workstations/{id}/audit/transcript`.

        :param actor: Restrict to one actor. The common review is "what did this person do"."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/audit/transcript",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "actor": actor,
                        "start_date": start_date,
                        "end_date": end_date,
                        "page": page,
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
        return decode_response(response, list[DevWorkstationTranscriptEntry])


class DevWorkstationsAuditWithRawResponse:
    """The methods of :class:`DevWorkstationsAudit`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsAudit) -> None:
        self.retrieve_dev_workstation_audit = to_raw_response_wrapper(
            resource.retrieve_dev_workstation_audit
        )
        self.list_dev_workstation_audit_transcript = to_raw_response_wrapper(
            resource.list_dev_workstation_audit_transcript
        )
