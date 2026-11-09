# this file is @generated
"""Container apps git source container apps image source API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CheckImageSourceResponse,
    DetachImageSourceRequest,
    ImageSourceSyncsPage,
    SourceSyncEvent,
    SyncImageSourceRequest,
    SyncImageSourceResponse,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AsyncContainerAppsGitSourceContainerAppsImageSourceListSyncsPage,
    ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage,
)
from ._pagination import (
    AsyncPaginator,
    CursorPaging,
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

if t.TYPE_CHECKING:
    pass


class AsyncContainerAppsGitSourceContainerAppsImageSource(ApiBaseAsync):
    """Container apps git source container apps image source API, for asyncio."""

    @property
    def with_raw_response(
        self,
    ) -> AsyncContainerAppsGitSourceContainerAppsImageSourceWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncContainerAppsGitSourceContainerAppsImageSourceWithRawResponse(self)

    async def check(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CheckImageSourceResponse:
        """`POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/check`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/check",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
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
        return decode_response(response, CheckImageSourceResponse)

    async def detach(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        image_digest: str | None | Unset = UNSET,
        image_pull_secret: str | None | Unset = UNSET,
        image_repository: str | None | Unset = UNSET,
        image_tag: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/detach`.

        :param image_digest: `sha256:` digest of the image, pulled in preference to the tag.
        :param image_pull_secret: Organization OCI registry secret to pull `image_repository` with.
        :param image_repository: Image to run instead of the one the source last resolved, sent with `image_tag` and/or `image_digest`. Required when the source has not resolved an image yet.
        :param image_tag: Tag of `image_repository`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/detach",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
                },
                json_body=to_json_value(
                    DetachImageSourceRequest(
                        image_digest=image_digest,
                        image_pull_secret=image_pull_secret,
                        image_repository=image_repository,
                        image_tag=image_tag,
                    ),
                    DetachImageSourceRequest,
                )
                or None,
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

    async def sync(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        allow_downgrade: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SyncImageSourceResponse:
        """`POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/sync`.

        :param allow_downgrade: Deploy the highest matching tag even when it is lower than the running one: the explicit click a downgrade needs."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/sync",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
                },
                json_body=to_json_value(
                    SyncImageSourceRequest(
                        allow_downgrade=allow_downgrade,
                    ),
                    SyncImageSourceRequest,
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
        return decode_response(response, SyncImageSourceResponse)

    def list_syncs(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        limit: int | None = None,
        cursor: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[
        SourceSyncEvent,
        AsyncContainerAppsGitSourceContainerAppsImageSourceListSyncsPage,
    ]:
        """`GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/syncs`: the first page, iterate it for every item.

        :param limit: Page size, 1 to 100 (default 10).
        :param cursor: `next_cursor` of the previous page."""

        async def fetch(page_param: str | None) -> ImageSourceSyncsPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/syncs",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                        "app_id": encode_path_param("app_id", app_id, "simple", False),
                    },
                    query_params=serialize_query_params(
                        {
                            "limit": limit,
                            "cursor": page_param,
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
            return decode_response(response, ImageSourceSyncsPage)

        paging = CursorPaging[ImageSourceSyncsPage, SourceSyncEvent](
            items=lambda body: body.items,
            next_cursor=lambda body: body.next_cursor,
        )
        return AsyncPaginator(
            lambda: AsyncContainerAppsGitSourceContainerAppsImageSourceListSyncsPage._first(
                fetch, cursor, paging
            )
        )


class AsyncContainerAppsGitSourceContainerAppsImageSourceWithRawResponse:
    """The methods of :class:`AsyncContainerAppsGitSourceContainerAppsImageSource`, returning an :class:`APIResponse`."""

    def __init__(
        self, resource: AsyncContainerAppsGitSourceContainerAppsImageSource
    ) -> None:
        self.check = async_to_raw_response_wrapper(resource.check)
        self.detach = async_to_raw_response_wrapper(resource.detach)
        self.sync = async_to_raw_response_wrapper(resource.sync)
        self.list_syncs = async_to_raw_response_wrapper(resource.list_syncs)


class ContainerAppsGitSourceContainerAppsImageSource(ApiBaseSync):
    """Container apps git source container apps image source API."""

    @property
    def with_raw_response(
        self,
    ) -> ContainerAppsGitSourceContainerAppsImageSourceWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ContainerAppsGitSourceContainerAppsImageSourceWithRawResponse(self)

    def check(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CheckImageSourceResponse:
        """`POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/check`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/check",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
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
        return decode_response(response, CheckImageSourceResponse)

    def detach(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        image_digest: str | None | Unset = UNSET,
        image_pull_secret: str | None | Unset = UNSET,
        image_repository: str | None | Unset = UNSET,
        image_tag: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/detach`.

        :param image_digest: `sha256:` digest of the image, pulled in preference to the tag.
        :param image_pull_secret: Organization OCI registry secret to pull `image_repository` with.
        :param image_repository: Image to run instead of the one the source last resolved, sent with `image_tag` and/or `image_digest`. Required when the source has not resolved an image yet.
        :param image_tag: Tag of `image_repository`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/detach",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
                },
                json_body=to_json_value(
                    DetachImageSourceRequest(
                        image_digest=image_digest,
                        image_pull_secret=image_pull_secret,
                        image_repository=image_repository,
                        image_tag=image_tag,
                    ),
                    DetachImageSourceRequest,
                )
                or None,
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

    def sync(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        allow_downgrade: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SyncImageSourceResponse:
        """`POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/sync`.

        :param allow_downgrade: Deploy the highest matching tag even when it is lower than the running one: the explicit click a downgrade needs."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/sync",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
                },
                json_body=to_json_value(
                    SyncImageSourceRequest(
                        allow_downgrade=allow_downgrade,
                    ),
                    SyncImageSourceRequest,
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
        return decode_response(response, SyncImageSourceResponse)

    def list_syncs(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        limit: int | None = None,
        cursor: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage:
        """`GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/syncs`: the first page, iterate it for every item.

        :param limit: Page size, 1 to 100 (default 10).
        :param cursor: `next_cursor` of the previous page."""

        def fetch(page_param: str | None) -> ImageSourceSyncsPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/image-source/syncs",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                        "app_id": encode_path_param("app_id", app_id, "simple", False),
                    },
                    query_params=serialize_query_params(
                        {
                            "limit": limit,
                            "cursor": page_param,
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
            return decode_response(response, ImageSourceSyncsPage)

        paging = CursorPaging[ImageSourceSyncsPage, SourceSyncEvent](
            items=lambda body: body.items,
            next_cursor=lambda body: body.next_cursor,
        )
        return ContainerAppsGitSourceContainerAppsImageSourceListSyncsPage._first(
            fetch, cursor, paging
        )


class ContainerAppsGitSourceContainerAppsImageSourceWithRawResponse:
    """The methods of :class:`ContainerAppsGitSourceContainerAppsImageSource`, returning an :class:`APIResponse`."""

    def __init__(
        self, resource: ContainerAppsGitSourceContainerAppsImageSource
    ) -> None:
        self.check = to_raw_response_wrapper(resource.check)
        self.detach = to_raw_response_wrapper(resource.detach)
        self.sync = to_raw_response_wrapper(resource.sync)
        self.list_syncs = to_raw_response_wrapper(resource.list_syncs)
