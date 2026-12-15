# this file is @generated
"""Yggdrasil products code API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CodeCompare,
    CodeFile,
    CodeTree,
    FileDiff,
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


class AsyncYggdrasilProductsCode(ApiBaseAsync):
    """Yggdrasil products code API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncYggdrasilProductsCodeWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncYggdrasilProductsCodeWithRawResponse(self)

    async def retrieve_compare(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        head: str,
        base: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeCompare:
        """The commits of `head` that `base` lacks and the files they change in the product's directory;
        without `base`, one commit against its parent.

        :param base: The commit to compare from; absent, the first parent of `head`: the commit `head` alone.
        :param head: A commit or a branch."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/code/compare",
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
                query_params=serialize_query_params(
                    {
                        "base": base,
                        "head": head,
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
        return decode_response(response, CodeCompare)

    async def retrieve_diff(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        head: str,
        path: str,
        base: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FileDiff:
        """One file of the product from `base` to `head`, line by line, in hunks with their context.

        :param base: The commit the file is compared from; absent, the file is new at `head`.
        :param path: From the repository root, inside the product's directory."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/code/diff",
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
                query_params=serialize_query_params(
                    {
                        "base": base,
                        "head": head,
                        "path": path,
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
        return decode_response(response, FileDiff)

    async def retrieve_file(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        path: str,
        ref: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeFile:
        """One file of the product at a branch or a commit, with its text when it is text the console shows.

        :param ref: A branch or a commit; the product's `main` by default.
        :param path: From the repository root, inside the product's directory."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/code/file",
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
                query_params=serialize_query_params(
                    {
                        "ref": ref,
                        "path": path,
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
        return decode_response(response, CodeFile)

    async def retrieve_tree(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        ref: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeTree:
        """The files of the product's directory at a branch or a commit, with their sizes.

        :param ref: A branch or a commit; the product's `main` by default."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/code/tree",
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
                query_params=serialize_query_params(
                    {
                        "ref": ref,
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
        return decode_response(response, CodeTree)


class AsyncYggdrasilProductsCodeWithRawResponse:
    """The methods of :class:`AsyncYggdrasilProductsCode`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncYggdrasilProductsCode) -> None:
        self.retrieve_compare = async_to_raw_response_wrapper(resource.retrieve_compare)
        self.retrieve_diff = async_to_raw_response_wrapper(resource.retrieve_diff)
        self.retrieve_file = async_to_raw_response_wrapper(resource.retrieve_file)
        self.retrieve_tree = async_to_raw_response_wrapper(resource.retrieve_tree)


class YggdrasilProductsCode(ApiBaseSync):
    """Yggdrasil products code API."""

    @property
    def with_raw_response(self) -> YggdrasilProductsCodeWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return YggdrasilProductsCodeWithRawResponse(self)

    def retrieve_compare(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        head: str,
        base: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeCompare:
        """The commits of `head` that `base` lacks and the files they change in the product's directory;
        without `base`, one commit against its parent.

        :param base: The commit to compare from; absent, the first parent of `head`: the commit `head` alone.
        :param head: A commit or a branch."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/code/compare",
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
                query_params=serialize_query_params(
                    {
                        "base": base,
                        "head": head,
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
        return decode_response(response, CodeCompare)

    def retrieve_diff(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        head: str,
        path: str,
        base: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FileDiff:
        """One file of the product from `base` to `head`, line by line, in hunks with their context.

        :param base: The commit the file is compared from; absent, the file is new at `head`.
        :param path: From the repository root, inside the product's directory."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/code/diff",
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
                query_params=serialize_query_params(
                    {
                        "base": base,
                        "head": head,
                        "path": path,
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
        return decode_response(response, FileDiff)

    def retrieve_file(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        path: str,
        ref: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeFile:
        """One file of the product at a branch or a commit, with its text when it is text the console shows.

        :param ref: A branch or a commit; the product's `main` by default.
        :param path: From the repository root, inside the product's directory."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/code/file",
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
                query_params=serialize_query_params(
                    {
                        "ref": ref,
                        "path": path,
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
        return decode_response(response, CodeFile)

    def retrieve_tree(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        ref: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeTree:
        """The files of the product's directory at a branch or a commit, with their sizes.

        :param ref: A branch or a commit; the product's `main` by default."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/code/tree",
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
                query_params=serialize_query_params(
                    {
                        "ref": ref,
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
        return decode_response(response, CodeTree)


class YggdrasilProductsCodeWithRawResponse:
    """The methods of :class:`YggdrasilProductsCode`, returning an :class:`APIResponse`."""

    def __init__(self, resource: YggdrasilProductsCode) -> None:
        self.retrieve_compare = to_raw_response_wrapper(resource.retrieve_compare)
        self.retrieve_diff = to_raw_response_wrapper(resource.retrieve_diff)
        self.retrieve_file = to_raw_response_wrapper(resource.retrieve_file)
        self.retrieve_tree = to_raw_response_wrapper(resource.retrieve_tree)
