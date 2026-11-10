# this file is @generated
"""Atlas API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AtlasArticle,
    AtlasAssistantRequest,
    AtlasAssistantResponse,
    AtlasManifest,
    AtlasSearchRequest,
    AtlasSearchResponse,
    AtlasWorkspace,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    AsyncBinaryResponse,
    BinaryResponse,
)
from .atlas_entries import (
    AsyncAtlasEntries,
    AsyncAtlasEntriesWithRawResponse,
    AtlasEntries,
    AtlasEntriesWithRawResponse,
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

if t.TYPE_CHECKING:
    pass


class AsyncAtlas(ApiBaseAsync):
    """Atlas API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAtlasWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAtlasWithRawResponse(self)

    @functools.cached_property
    def entries(self) -> AsyncAtlasEntries:
        """The entries API."""
        return AsyncAtlasEntries(self._cfg, self._httpx_client)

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
    ) -> AsyncBinaryResponse:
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
                binary=True,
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
        return AsyncBinaryResponse(response)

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
        self._resource = resource
        self.retrieve_organization_doc_article = async_to_raw_response_wrapper(
            resource.retrieve_organization_doc_article
        )
        self.retrieve_organization_doc_asset = async_to_raw_response_wrapper(
            resource.retrieve_organization_doc_asset
        )
        self.docs_assistant_organization = async_to_raw_response_wrapper(
            resource.docs_assistant_organization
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

    @property
    def entries(self) -> AsyncAtlasEntriesWithRawResponse:
        """The entries API."""
        return AsyncAtlasEntriesWithRawResponse(self._resource.entries)


class Atlas(ApiBaseSync):
    """Atlas API."""

    @property
    def with_raw_response(self) -> AtlasWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AtlasWithRawResponse(self)

    @functools.cached_property
    def entries(self) -> AtlasEntries:
        """The entries API."""
        return AtlasEntries(self._cfg, self._httpx_client)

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
    ) -> BinaryResponse:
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
                binary=True,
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
        return BinaryResponse(response)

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
        self._resource = resource
        self.retrieve_organization_doc_article = to_raw_response_wrapper(
            resource.retrieve_organization_doc_article
        )
        self.retrieve_organization_doc_asset = to_raw_response_wrapper(
            resource.retrieve_organization_doc_asset
        )
        self.docs_assistant_organization = to_raw_response_wrapper(
            resource.docs_assistant_organization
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

    @property
    def entries(self) -> AtlasEntriesWithRawResponse:
        """The entries API."""
        return AtlasEntriesWithRawResponse(self._resource.entries)
