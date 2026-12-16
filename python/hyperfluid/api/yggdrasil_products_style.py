# this file is @generated
"""Yggdrasil products style API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ApplyStyle,
    ProductStyle,
    StyleApplied,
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
)

if t.TYPE_CHECKING:
    pass


class AsyncYggdrasilProductsStyle(ApiBaseAsync):
    """Yggdrasil products style API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncYggdrasilProductsStyleWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncYggdrasilProductsStyleWithRawResponse(self)

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ProductStyle:
        """Where a product stands against the catalog Style: the version on its `main` (byte for byte),
        whether `theme.css` was edited by hand, the newest version, its design system and the open Apply
        Change."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/style",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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
        return decode_response(response, ProductStyle)

    async def apply(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        version: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> StyleApplied:
        """Apply a published version of the catalog Style to a product: one Change that writes
        `web/app/static/ui/theme.css` (and moves a product on Yggdrasil UI 1.0 to 1.1), with its Build
        queued. A person only, with no model needed. 201 for a new Change, 200 for the open one of that
        version."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/style/apply",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ApplyStyle(
                        version=version,
                    ),
                    ApplyStyle,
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
        return decode_response(response, StyleApplied)


class AsyncYggdrasilProductsStyleWithRawResponse:
    """The methods of :class:`AsyncYggdrasilProductsStyle`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncYggdrasilProductsStyle) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.apply = async_to_raw_response_wrapper(resource.apply)


class YggdrasilProductsStyle(ApiBaseSync):
    """Yggdrasil products style API."""

    @property
    def with_raw_response(self) -> YggdrasilProductsStyleWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return YggdrasilProductsStyleWithRawResponse(self)

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ProductStyle:
        """Where a product stands against the catalog Style: the version on its `main` (byte for byte),
        whether `theme.css` was edited by hand, the newest version, its design system and the open Apply
        Change."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/style",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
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
        return decode_response(response, ProductStyle)

    def apply(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        version: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> StyleApplied:
        """Apply a published version of the catalog Style to a product: one Change that writes
        `web/app/static/ui/theme.css` (and moves a product on Yggdrasil UI 1.0 to 1.1), with its Build
        queued. A person only, with no model needed. 201 for a new Change, 200 for the open one of that
        version."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/style/apply",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ApplyStyle(
                        version=version,
                    ),
                    ApplyStyle,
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
        return decode_response(response, StyleApplied)


class YggdrasilProductsStyleWithRawResponse:
    """The methods of :class:`YggdrasilProductsStyle`, returning an :class:`APIResponse`."""

    def __init__(self, resource: YggdrasilProductsStyle) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.apply = to_raw_response_wrapper(resource.apply)
