# this file is @generated
"""Atlas entries API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AtlasEntry,
    AtlasEntryKind,
    AtlasEntryKindLiteral,
    AtlasProcedureRevision,
    AtlasSaveEntry,
    AtlasStatus,
    AtlasStatusLiteral,
    AtlasVisibility,
    AtlasVisibilityLiteral,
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

if t.TYPE_CHECKING:
    pass


class AsyncAtlasEntries(ApiBaseAsync):
    """Atlas entries API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAtlasEntriesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAtlasEntriesWithRawResponse(self)

    async def update(
        self,
        organization_id: UUID,
        entry_id: UUID,
        *,
        expected_revision: int,
        kind: AtlasEntryKind | AtlasEntryKindLiteral,
        body: str | None = None,
        doc_id: str | None = None,
        doc_ids: list[str] | None = None,
        section_id: str | None = None,
        status: AtlasStatus | AtlasStatusLiteral | None = None,
        title: str | None = None,
        visibility: AtlasVisibility | AtlasVisibilityLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AtlasEntry:
        """`PUT /api/v1/organizations/{organization_id}/docs/entries/{entry_id}`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/docs/entries/{entry_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "entry_id": encode_path_param(
                        "entry_id", entry_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AtlasSaveEntry(
                        body=body,
                        doc_id=doc_id,
                        doc_ids=doc_ids,
                        expected_revision=expected_revision,
                        kind=t.cast("AtlasEntryKind", kind),
                        section_id=section_id,
                        status=t.cast("AtlasStatus | None", status),
                        title=title,
                        visibility=t.cast("AtlasVisibility | None", visibility),
                    ),
                    AtlasSaveEntry,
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
        return decode_response(response, AtlasEntry)

    async def delete(
        self,
        organization_id: UUID,
        entry_id: UUID,
        *,
        revision: int,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/docs/entries/{entry_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/docs/entries/{entry_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "entry_id": encode_path_param(
                        "entry_id", entry_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "revision": revision,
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

    async def list_history(
        self,
        organization_id: UUID,
        entry_id: UUID,
        *,
        before: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AtlasProcedureRevision]:
        """`GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "entry_id": encode_path_param(
                        "entry_id", entry_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "before": before,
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
        return decode_response(response, list[AtlasProcedureRevision])


class AsyncAtlasEntriesWithRawResponse:
    """The methods of :class:`AsyncAtlasEntries`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAtlasEntries) -> None:
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.list_history = async_to_raw_response_wrapper(resource.list_history)


class AtlasEntries(ApiBaseSync):
    """Atlas entries API."""

    @property
    def with_raw_response(self) -> AtlasEntriesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AtlasEntriesWithRawResponse(self)

    def update(
        self,
        organization_id: UUID,
        entry_id: UUID,
        *,
        expected_revision: int,
        kind: AtlasEntryKind | AtlasEntryKindLiteral,
        body: str | None = None,
        doc_id: str | None = None,
        doc_ids: list[str] | None = None,
        section_id: str | None = None,
        status: AtlasStatus | AtlasStatusLiteral | None = None,
        title: str | None = None,
        visibility: AtlasVisibility | AtlasVisibilityLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AtlasEntry:
        """`PUT /api/v1/organizations/{organization_id}/docs/entries/{entry_id}`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/docs/entries/{entry_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "entry_id": encode_path_param(
                        "entry_id", entry_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AtlasSaveEntry(
                        body=body,
                        doc_id=doc_id,
                        doc_ids=doc_ids,
                        expected_revision=expected_revision,
                        kind=t.cast("AtlasEntryKind", kind),
                        section_id=section_id,
                        status=t.cast("AtlasStatus | None", status),
                        title=title,
                        visibility=t.cast("AtlasVisibility | None", visibility),
                    ),
                    AtlasSaveEntry,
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
        return decode_response(response, AtlasEntry)

    def delete(
        self,
        organization_id: UUID,
        entry_id: UUID,
        *,
        revision: int,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/docs/entries/{entry_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/docs/entries/{entry_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "entry_id": encode_path_param(
                        "entry_id", entry_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "revision": revision,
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

    def list_history(
        self,
        organization_id: UUID,
        entry_id: UUID,
        *,
        before: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AtlasProcedureRevision]:
        """`GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "entry_id": encode_path_param(
                        "entry_id", entry_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "before": before,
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
        return decode_response(response, list[AtlasProcedureRevision])


class AtlasEntriesWithRawResponse:
    """The methods of :class:`AtlasEntries`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AtlasEntries) -> None:
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.list_history = to_raw_response_wrapper(resource.list_history)
