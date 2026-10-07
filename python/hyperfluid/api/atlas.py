# this file is @generated
"""Atlas API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AtlasArticle,
    AtlasAssistantRequest,
    AtlasAssistantResponse,
    AtlasEntry,
    AtlasEntryKind,
    AtlasEntryKindLiteral,
    AtlasManifest,
    AtlasProcedureRevision,
    AtlasSaveEntry,
    AtlasSearchRequest,
    AtlasSearchResponse,
    AtlasStatus,
    AtlasStatusLiteral,
    AtlasVisibility,
    AtlasVisibilityLiteral,
    AtlasWorkspace,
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


class AsyncAtlas(ApiBaseAsync):
    """Atlas API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAtlasWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAtlasWithRawResponse(self)

    async def retrieve_organization_doc_article(
        self,
        organization_id: UUID,
        doc_id: str,
        *,
        locale: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AtlasArticle:
        """`GET /api/v1/organizations/{organization_id}/docs/articles/{doc_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/docs/articles/{doc_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "doc_id": doc_id,
                },
                query_params=serialize_query_params(
                    {
                        "locale": locale,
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
        return decode_response(response, AtlasArticle)

    async def retrieve_organization_doc_asset(
        self,
        organization_id: UUID,
        asset_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> bytes:
        """`GET /api/v1/organizations/{organization_id}/docs/assets/{asset_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/docs/assets/{asset_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "asset_id": asset_id,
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
        return response.content

    async def docs_assistant_organization(
        self,
        organization_id: UUID,
        *,
        question: str,
        article_id: str | None | Unset = UNSET,
        locale: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AtlasAssistantResponse:
        """`POST /api/v1/organizations/{organization_id}/docs/assistant`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/docs/assistant",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AtlasAssistantRequest(
                        article_id=article_id,
                        locale=locale,
                        question=question,
                    ),
                    AtlasAssistantRequest,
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
        return decode_response(response, AtlasAssistantResponse)

    async def update_organization_doc_entry(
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

    async def delete_organization_doc_entry(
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

    async def list_organization_doc_entry_history(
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

    async def retrieve_organization_docs_manifest(
        self,
        organization_id: UUID,
        *,
        locale: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AtlasManifest:
        """`GET /api/v1/organizations/{organization_id}/docs/manifest`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/docs/manifest",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "locale": locale,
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
        return decode_response(response, AtlasManifest)

    async def list_organization_docs(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AtlasWorkspace:
        """`GET /api/v1/organizations/{organization_id}/docs/me`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/docs/me",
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
        return decode_response(response, AtlasWorkspace)

    async def docs_search_organization(
        self,
        organization_id: UUID,
        *,
        query: str,
        kind: str | None | Unset = UNSET,
        limit: int | None | Unset = UNSET,
        locale: str | None | Unset = UNSET,
        persona: str | None | Unset = UNSET,
        service: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AtlasSearchResponse:
        """`POST /api/v1/organizations/{organization_id}/docs/search`.

        :param kind: Filter before ranking and limiting results."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/docs/search",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AtlasSearchRequest(
                        kind=kind,
                        limit=limit,
                        locale=locale,
                        persona=persona,
                        query=query,
                        service=service,
                    ),
                    AtlasSearchRequest,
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
        return decode_response(response, AtlasSearchResponse)


class AsyncAtlasWithRawResponse:
    """The methods of :class:`AsyncAtlas`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAtlas) -> None:
        self.retrieve_organization_doc_article = async_to_raw_response_wrapper(
            resource.retrieve_organization_doc_article
        )
        self.retrieve_organization_doc_asset = async_to_raw_response_wrapper(
            resource.retrieve_organization_doc_asset
        )
        self.docs_assistant_organization = async_to_raw_response_wrapper(
            resource.docs_assistant_organization
        )
        self.update_organization_doc_entry = async_to_raw_response_wrapper(
            resource.update_organization_doc_entry
        )
        self.delete_organization_doc_entry = async_to_raw_response_wrapper(
            resource.delete_organization_doc_entry
        )
        self.list_organization_doc_entry_history = async_to_raw_response_wrapper(
            resource.list_organization_doc_entry_history
        )
        self.retrieve_organization_docs_manifest = async_to_raw_response_wrapper(
            resource.retrieve_organization_docs_manifest
        )
        self.list_organization_docs = async_to_raw_response_wrapper(
            resource.list_organization_docs
        )
        self.docs_search_organization = async_to_raw_response_wrapper(
            resource.docs_search_organization
        )


class Atlas(ApiBaseSync):
    """Atlas API."""

    @property
    def with_raw_response(self) -> AtlasWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AtlasWithRawResponse(self)

    def retrieve_organization_doc_article(
        self,
        organization_id: UUID,
        doc_id: str,
        *,
        locale: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AtlasArticle:
        """`GET /api/v1/organizations/{organization_id}/docs/articles/{doc_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/docs/articles/{doc_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "doc_id": doc_id,
                },
                query_params=serialize_query_params(
                    {
                        "locale": locale,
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
        return decode_response(response, AtlasArticle)

    def retrieve_organization_doc_asset(
        self,
        organization_id: UUID,
        asset_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> bytes:
        """`GET /api/v1/organizations/{organization_id}/docs/assets/{asset_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/docs/assets/{asset_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "asset_id": asset_id,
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
        return response.content

    def docs_assistant_organization(
        self,
        organization_id: UUID,
        *,
        question: str,
        article_id: str | None | Unset = UNSET,
        locale: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AtlasAssistantResponse:
        """`POST /api/v1/organizations/{organization_id}/docs/assistant`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/docs/assistant",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AtlasAssistantRequest(
                        article_id=article_id,
                        locale=locale,
                        question=question,
                    ),
                    AtlasAssistantRequest,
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
        return decode_response(response, AtlasAssistantResponse)

    def update_organization_doc_entry(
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

    def delete_organization_doc_entry(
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

    def list_organization_doc_entry_history(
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

    def retrieve_organization_docs_manifest(
        self,
        organization_id: UUID,
        *,
        locale: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AtlasManifest:
        """`GET /api/v1/organizations/{organization_id}/docs/manifest`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/docs/manifest",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "locale": locale,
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
        return decode_response(response, AtlasManifest)

    def list_organization_docs(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AtlasWorkspace:
        """`GET /api/v1/organizations/{organization_id}/docs/me`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/docs/me",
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
        return decode_response(response, AtlasWorkspace)

    def docs_search_organization(
        self,
        organization_id: UUID,
        *,
        query: str,
        kind: str | None | Unset = UNSET,
        limit: int | None | Unset = UNSET,
        locale: str | None | Unset = UNSET,
        persona: str | None | Unset = UNSET,
        service: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AtlasSearchResponse:
        """`POST /api/v1/organizations/{organization_id}/docs/search`.

        :param kind: Filter before ranking and limiting results."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/docs/search",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AtlasSearchRequest(
                        kind=kind,
                        limit=limit,
                        locale=locale,
                        persona=persona,
                        query=query,
                        service=service,
                    ),
                    AtlasSearchRequest,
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
        return decode_response(response, AtlasSearchResponse)


class AtlasWithRawResponse:
    """The methods of :class:`Atlas`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Atlas) -> None:
        self.retrieve_organization_doc_article = to_raw_response_wrapper(
            resource.retrieve_organization_doc_article
        )
        self.retrieve_organization_doc_asset = to_raw_response_wrapper(
            resource.retrieve_organization_doc_asset
        )
        self.docs_assistant_organization = to_raw_response_wrapper(
            resource.docs_assistant_organization
        )
        self.update_organization_doc_entry = to_raw_response_wrapper(
            resource.update_organization_doc_entry
        )
        self.delete_organization_doc_entry = to_raw_response_wrapper(
            resource.delete_organization_doc_entry
        )
        self.list_organization_doc_entry_history = to_raw_response_wrapper(
            resource.list_organization_doc_entry_history
        )
        self.retrieve_organization_docs_manifest = to_raw_response_wrapper(
            resource.retrieve_organization_docs_manifest
        )
        self.list_organization_docs = to_raw_response_wrapper(
            resource.list_organization_docs
        )
        self.docs_search_organization = to_raw_response_wrapper(
            resource.docs_search_organization
        )
