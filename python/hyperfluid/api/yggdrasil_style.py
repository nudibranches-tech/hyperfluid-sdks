# this file is @generated
"""Yggdrasil style API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CatalogStyle,
    ImportStyle,
    LogoMediaType,
    LogoMediaTypeLiteral,
    PublishStyle,
    SaveStyleDraft,
    SetStyleEditors,
    SetStyleLogo,
    StyleHistoryEntry,
    StyleImport,
    StyleValues,
    StyleVersion,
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
from .yggdrasil_style_versions import (
    AsyncYggdrasilStyleVersions,
    AsyncYggdrasilStyleVersionsWithRawResponse,
    YggdrasilStyleVersions,
    YggdrasilStyleVersionsWithRawResponse,
)

if t.TYPE_CHECKING:
    from ..models import (
        StyleValuesParam,
    )


class AsyncYggdrasilStyle(ApiBaseAsync):
    """Yggdrasil style API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncYggdrasilStyleWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncYggdrasilStyleWithRawResponse(self)

    @functools.cached_property
    def versions(self) -> AsyncYggdrasilStyleVersions:
        """The versions API."""
        return AsyncYggdrasilStyleVersions(self._cfg, self._httpx_client)

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CatalogStyle:
        """The catalog's Style: the draft, the latest version, the contrast of the draft and what the
        caller may do (`can_edit_style`, `can_name_editors`)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, CatalogStyle)

    async def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        revision: int,
        values: StyleValues | StyleValuesParam,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CatalogStyle:
        """Save the draft's values, as the caller saw it at `revision`. A save that changes nothing keeps
        the revision."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SaveStyleDraft(
                        revision=revision,
                        values=values,
                    ),
                    SaveStyleDraft,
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
        return decode_response(response, CatalogStyle)

    async def update_editors(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        revision: int,
        group_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CatalogStyle:
        """Name the team that edits the Style (or clear it), under the Style's revision. A catalog admin
        only."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/editors",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetStyleEditors(
                        group_id=group_id,
                        revision=revision,
                    ),
                    SetStyleEditors,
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
        return decode_response(response, CatalogStyle)

    async def export(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        version: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> dict[str, t.Any]:
        """The Style as a design tokens document (DTCG 2025.10): a published version, or the draft.

        :param version: A published version; absent, the draft."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/export",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "version": version,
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
        return decode_response(response, dict[str, t.Any])

    async def list_history(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[StyleHistoryEntry]:
        """Who did what to the Style, newest first, the last 100 changes."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/history",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, list[StyleHistoryEntry])

    async def import_(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        document: t.Any,
        revision: int,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> StyleImport:
        """Merge a design tokens document into the draft. Aliases and unknown tokens are refused, each
        with its path.

        :param document: A DTCG document."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/import",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ImportStyle(
                        document=document,
                        revision=revision,
                    ),
                    ImportStyle,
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
        return decode_response(response, StyleImport)

    async def update_logo(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        data_base64: str,
        media_type: LogoMediaType | LogoMediaTypeLiteral,
        revision: int,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CatalogStyle:
        """Set the draft's logo: an SVG (32 KiB) or a PNG (64 KiB), checked by its content."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/logo",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetStyleLogo(
                        data_base64=data_base64,
                        media_type=media_type,
                        revision=revision,
                    ),
                    SetStyleLogo,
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
        return decode_response(response, CatalogStyle)

    async def delete_logo(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        revision: int,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CatalogStyle:
        """Remove the draft's logo.

        :param revision: The revision of the Style the caller saw."""
        response = await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/logo",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, CatalogStyle)

    async def publish(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        revision: int,
        note: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> StyleVersion:
        """Publish the draft as the next version. The contrast of every pair `components.css` paints is
        checked first."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/publish",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PublishStyle(
                        note=note,
                        revision=revision,
                    ),
                    PublishStyle,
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
        return decode_response(response, StyleVersion)


class AsyncYggdrasilStyleWithRawResponse:
    """The methods of :class:`AsyncYggdrasilStyle`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncYggdrasilStyle) -> None:
        self._resource = resource
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.update_editors = async_to_raw_response_wrapper(resource.update_editors)
        self.export = async_to_raw_response_wrapper(resource.export)
        self.list_history = async_to_raw_response_wrapper(resource.list_history)
        self.import_ = async_to_raw_response_wrapper(resource.import_)
        self.update_logo = async_to_raw_response_wrapper(resource.update_logo)
        self.delete_logo = async_to_raw_response_wrapper(resource.delete_logo)
        self.publish = async_to_raw_response_wrapper(resource.publish)

    @property
    def versions(self) -> AsyncYggdrasilStyleVersionsWithRawResponse:
        """The versions API."""
        return AsyncYggdrasilStyleVersionsWithRawResponse(self._resource.versions)


class YggdrasilStyle(ApiBaseSync):
    """Yggdrasil style API."""

    @property
    def with_raw_response(self) -> YggdrasilStyleWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return YggdrasilStyleWithRawResponse(self)

    @functools.cached_property
    def versions(self) -> YggdrasilStyleVersions:
        """The versions API."""
        return YggdrasilStyleVersions(self._cfg, self._httpx_client)

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CatalogStyle:
        """The catalog's Style: the draft, the latest version, the contrast of the draft and what the
        caller may do (`can_edit_style`, `can_name_editors`)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, CatalogStyle)

    def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        revision: int,
        values: StyleValues | StyleValuesParam,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CatalogStyle:
        """Save the draft's values, as the caller saw it at `revision`. A save that changes nothing keeps
        the revision."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SaveStyleDraft(
                        revision=revision,
                        values=values,
                    ),
                    SaveStyleDraft,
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
        return decode_response(response, CatalogStyle)

    def update_editors(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        revision: int,
        group_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CatalogStyle:
        """Name the team that edits the Style (or clear it), under the Style's revision. A catalog admin
        only."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/editors",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetStyleEditors(
                        group_id=group_id,
                        revision=revision,
                    ),
                    SetStyleEditors,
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
        return decode_response(response, CatalogStyle)

    def export(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        version: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> dict[str, t.Any]:
        """The Style as a design tokens document (DTCG 2025.10): a published version, or the draft.

        :param version: A published version; absent, the draft."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/export",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "version": version,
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
        return decode_response(response, dict[str, t.Any])

    def list_history(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[StyleHistoryEntry]:
        """Who did what to the Style, newest first, the last 100 changes."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/history",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, list[StyleHistoryEntry])

    def import_(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        document: t.Any,
        revision: int,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> StyleImport:
        """Merge a design tokens document into the draft. Aliases and unknown tokens are refused, each
        with its path.

        :param document: A DTCG document."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/import",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ImportStyle(
                        document=document,
                        revision=revision,
                    ),
                    ImportStyle,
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
        return decode_response(response, StyleImport)

    def update_logo(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        data_base64: str,
        media_type: LogoMediaType | LogoMediaTypeLiteral,
        revision: int,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CatalogStyle:
        """Set the draft's logo: an SVG (32 KiB) or a PNG (64 KiB), checked by its content."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/logo",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetStyleLogo(
                        data_base64=data_base64,
                        media_type=media_type,
                        revision=revision,
                    ),
                    SetStyleLogo,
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
        return decode_response(response, CatalogStyle)

    def delete_logo(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        revision: int,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CatalogStyle:
        """Remove the draft's logo.

        :param revision: The revision of the Style the caller saw."""
        response = self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/logo",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, CatalogStyle)

    def publish(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        revision: int,
        note: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> StyleVersion:
        """Publish the draft as the next version. The contrast of every pair `components.css` paints is
        checked first."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/publish",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PublishStyle(
                        note=note,
                        revision=revision,
                    ),
                    PublishStyle,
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
        return decode_response(response, StyleVersion)


class YggdrasilStyleWithRawResponse:
    """The methods of :class:`YggdrasilStyle`, returning an :class:`APIResponse`."""

    def __init__(self, resource: YggdrasilStyle) -> None:
        self._resource = resource
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.update = to_raw_response_wrapper(resource.update)
        self.update_editors = to_raw_response_wrapper(resource.update_editors)
        self.export = to_raw_response_wrapper(resource.export)
        self.list_history = to_raw_response_wrapper(resource.list_history)
        self.import_ = to_raw_response_wrapper(resource.import_)
        self.update_logo = to_raw_response_wrapper(resource.update_logo)
        self.delete_logo = to_raw_response_wrapper(resource.delete_logo)
        self.publish = to_raw_response_wrapper(resource.publish)

    @property
    def versions(self) -> YggdrasilStyleVersionsWithRawResponse:
        """The versions API."""
        return YggdrasilStyleVersionsWithRawResponse(self._resource.versions)
