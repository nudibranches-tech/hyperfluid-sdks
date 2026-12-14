# this file is @generated
"""Secrets API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CountSecretsResponse,
    CreateSecretRequestBody,
    DeleteDirectoryResponse,
    ListSecretsResponse,
    SecretMetadataResponse,
    SecretOrigin,
    SecretOriginLiteral,
    SecretScope,
    SecretScopeLiteral,
    SecretSort,
    SecretSortLiteral,
    SecretType,
    SecretTypeLiteral,
    SecretValueResponse,
    SortDir,
    SortDirLiteral,
    TagOptions,
    UpdateSecretRequestBody,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AsyncSecretsListPage,
    SecretsListPage,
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

if t.TYPE_CHECKING:
    pass


class AsyncSecrets(ApiBaseAsync):
    """Secrets API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncSecretsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncSecretsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        name: str | None = None,
        tag: str | None = None,
        prefix: str | None = None,
        secret_type: SecretType | SecretTypeLiteral | None = None,
        origin: SecretOrigin | SecretOriginLiteral | None = None,
        limit: int | None = None,
        offset: int | None = None,
        sort: SecretSort | SecretSortLiteral | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        tags: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[SecretMetadataResponse, AsyncSecretsListPage]:
        """`GET /api/v1/organizations/{organization_id}/secrets`: the first page, iterate it for every item.

        :param tag: One tag to keep, the single-valued form of `tags`: a secret matches when it carries this tag or any of `tags`.
        :param prefix: Folder to list (e.g. `my-app/staging`, trailing `/` optional): only the secrets directly in it; its sub-folders come back as `common_prefixes`.
        :param origin: `user` keeps the secrets people created; `platform` keeps the credentials the operator provisions for platform services (DBaaS, Ceph, KV cache, mail). Omitted = both.
        :param sort: Column to order the secrets by. Absent keeps the default, by name. Folders (`common_prefixes`) are not sorted by it.
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`.
        :param tags: Keep only the rows carrying at least one of these tags. Repeat the parameter for several (`?tags=a&tags=b`). Absent, or only empty values: no tag filter."""

        async def fetch(page_param: int | None) -> ListSecretsResponse:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/secrets",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "name": name,
                            "tag": tag,
                            "prefix": prefix,
                            "secret_type": secret_type,
                            "origin": origin,
                            "limit": limit,
                            "offset": page_param,
                            "sort": sort,
                            "dir": dir,
                            "tags": tags,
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
            return decode_response(response, ListSecretsResponse)

        paging = OffsetPaging[ListSecretsResponse, SecretMetadataResponse](
            items=lambda body: body.secrets,
            total=lambda body: body.total,
        )
        return AsyncPaginator(
            lambda: AsyncSecretsListPage._first(fetch, offset, paging)
        )

    async def create(
        self,
        organization_id: UUID,
        *,
        name: str,
        secret_type: SecretType | SecretTypeLiteral,
        value: t.Any,
        description: str | None | Unset = UNSET,
        scope: SecretScope | SecretScopeLiteral | None | Unset = UNSET,
        tags: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SecretMetadataResponse:
        """`POST /api/v1/organizations/{organization_id}/secrets`.

        :param name: Hierarchical name, `/`-separated (`prod/db`). Max 255 characters and 10 segments of at least 3 characters each.  With `scope: user` this is a **leaf**: the stored name becomes `users/<your oidc sub>/<name>`, so the budget left for it is 212 characters and 8 segments. `users` is a reserved top-level segment and is refused in either scope. Every response echoes the full stored name.
        :param value: The value itself, in the shape `secret_type` calls for: a JSON string for `plaintext`, any JSON document for `json`, `{auths: {<registry>: {username, password, auth}}}` for `oci_registry_config`, and `{provider, token, username?, base_url?}` for `scm_credential`. A value of another shape is refused with a `400`. Not the `{type, value}` object the value endpoint answers with: that form is still accepted for `plaintext` and `json`, for clients written against it, and stored as the bare value."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/secrets",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateSecretRequestBody(
                        description=description,
                        name=name,
                        scope=scope,
                        secret_type=secret_type,
                        tags=tags,
                        value=value,
                    ),
                    CreateSecretRequestBody,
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
        return decode_response(response, SecretMetadataResponse)

    async def count(
        self,
        organization_id: UUID,
        *,
        name: str | None = None,
        tag: str | None = None,
        prefix: str | None = None,
        secret_type: SecretType | SecretTypeLiteral | None = None,
        origin: SecretOrigin | SecretOriginLiteral | None = None,
        tags: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CountSecretsResponse:
        """`GET /api/v1/organizations/{organization_id}/secrets/count`.

        :param tag: One tag to keep, the single-valued form of `tags`: a secret counts when it carries this tag or any of `tags`.
        :param prefix: Folder to count (e.g. `my-app/staging`, trailing `/` optional): only the secrets directly in it, not those of its sub-folders.
        :param origin: `user` counts the secrets people created; `platform` the credentials the operator provisions. Omitted = both. Same filters, same semantics as `list_secrets`'s `total`.
        :param tags: Keep only the rows carrying at least one of these tags. Repeat the parameter for several (`?tags=a&tags=b`). Absent, or only empty values: no tag filter."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/secrets/count",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "name": name,
                        "tag": tag,
                        "prefix": prefix,
                        "secret_type": secret_type,
                        "origin": origin,
                        "tags": tags,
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
        return decode_response(response, CountSecretsResponse)

    async def delete_directory(
        self,
        organization_id: UUID,
        *,
        prefix: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DeleteDirectoryResponse:
        """`DELETE /api/v1/organizations/{organization_id}/secrets/directory`.

        :param prefix: The hierarchical prefix whose secrets should be deleted. Must be non-empty and end with `/` (e.g. `my-app/staging/`). Deletion is recursive: every secret whose name starts with this prefix is removed."""
        response = await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/secrets/directory",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "prefix": prefix,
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
        return decode_response(response, DeleteDirectoryResponse)

    async def list_tags(
        self,
        organization_id: UUID,
        *,
        prefix: str | None = None,
        secret_type: SecretType | SecretTypeLiteral | None = None,
        origin: SecretOrigin | SecretOriginLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TagOptions:
        """`GET /api/v1/organizations/{organization_id}/secrets/tags`.

        :param prefix: Folder whose secrets' tags to read (e.g. `my-app/staging`, trailing `/` optional): only the secrets directly in it, as `list_secrets` lists them. Ignored for a caller without org-wide `secret:read`, whose listing is flat.
        :param origin: `user`: the tags of the secrets people created; `platform`: of the credentials the operator provisions. Omitted = both."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/secrets/tags",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "prefix": prefix,
                        "secret_type": secret_type,
                        "origin": origin,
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
        return decode_response(response, TagOptions)

    async def retrieve(
        self,
        organization_id: UUID,
        secret_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SecretMetadataResponse:
        """`GET /api/v1/organizations/{organization_id}/secrets/{secret_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/secrets/{secret_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "secret_id": encode_path_param(
                        "secret_id", secret_id, "simple", False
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
        return decode_response(response, SecretMetadataResponse)

    async def update(
        self,
        organization_id: UUID,
        secret_id: UUID,
        *,
        description: str | None | Unset = UNSET,
        scm_token: str | None | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        value: t.Any = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SecretMetadataResponse:
        """`PUT /api/v1/organizations/{organization_id}/secrets/{secret_id}`.

        :param description: `null` clears the description; absent keeps the current value.
        :param scm_token: Rotate the token of an `scm_credential` secret and keep everything else it holds (provider, username, instance URL, environment). Write-only: the browser never reads the stored credential back, so a rotation does not need to rebuild the object it replaces. Mutually exclusive with `value`, accepted alone, and only for `scm_credential` secrets. 1 to 4096 bytes with no whitespace or control characters.
        :param value: A new value, in the shape the secret's type calls for (see the create request); a value of another shape is refused with a `400`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/secrets/{secret_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "secret_id": encode_path_param(
                        "secret_id", secret_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateSecretRequestBody(
                        description=description,
                        scm_token=scm_token,
                        tags=tags,
                        value=value,
                    ),
                    UpdateSecretRequestBody,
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
        return decode_response(response, SecretMetadataResponse)

    async def delete(
        self,
        organization_id: UUID,
        secret_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/secrets/{secret_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/secrets/{secret_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "secret_id": encode_path_param(
                        "secret_id", secret_id, "simple", False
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

    async def retrieve_value(
        self,
        organization_id: UUID,
        secret_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SecretValueResponse:
        """`GET /api/v1/organizations/{organization_id}/secrets/{secret_id}/value`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/secrets/{secret_id}/value",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "secret_id": encode_path_param(
                        "secret_id", secret_id, "simple", False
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
        return decode_response(response, SecretValueResponse)


class AsyncSecretsWithRawResponse:
    """The methods of :class:`AsyncSecrets`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncSecrets) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.count = async_to_raw_response_wrapper(resource.count)
        self.delete_directory = async_to_raw_response_wrapper(resource.delete_directory)
        self.list_tags = async_to_raw_response_wrapper(resource.list_tags)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.retrieve_value = async_to_raw_response_wrapper(resource.retrieve_value)


class Secrets(ApiBaseSync):
    """Secrets API."""

    @property
    def with_raw_response(self) -> SecretsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return SecretsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        name: str | None = None,
        tag: str | None = None,
        prefix: str | None = None,
        secret_type: SecretType | SecretTypeLiteral | None = None,
        origin: SecretOrigin | SecretOriginLiteral | None = None,
        limit: int | None = None,
        offset: int | None = None,
        sort: SecretSort | SecretSortLiteral | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        tags: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SecretsListPage:
        """`GET /api/v1/organizations/{organization_id}/secrets`: the first page, iterate it for every item.

        :param tag: One tag to keep, the single-valued form of `tags`: a secret matches when it carries this tag or any of `tags`.
        :param prefix: Folder to list (e.g. `my-app/staging`, trailing `/` optional): only the secrets directly in it; its sub-folders come back as `common_prefixes`.
        :param origin: `user` keeps the secrets people created; `platform` keeps the credentials the operator provisions for platform services (DBaaS, Ceph, KV cache, mail). Omitted = both.
        :param sort: Column to order the secrets by. Absent keeps the default, by name. Folders (`common_prefixes`) are not sorted by it.
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`.
        :param tags: Keep only the rows carrying at least one of these tags. Repeat the parameter for several (`?tags=a&tags=b`). Absent, or only empty values: no tag filter."""

        def fetch(page_param: int | None) -> ListSecretsResponse:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/secrets",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "name": name,
                            "tag": tag,
                            "prefix": prefix,
                            "secret_type": secret_type,
                            "origin": origin,
                            "limit": limit,
                            "offset": page_param,
                            "sort": sort,
                            "dir": dir,
                            "tags": tags,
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
            return decode_response(response, ListSecretsResponse)

        paging = OffsetPaging[ListSecretsResponse, SecretMetadataResponse](
            items=lambda body: body.secrets,
            total=lambda body: body.total,
        )
        return SecretsListPage._first(fetch, offset, paging)

    def create(
        self,
        organization_id: UUID,
        *,
        name: str,
        secret_type: SecretType | SecretTypeLiteral,
        value: t.Any,
        description: str | None | Unset = UNSET,
        scope: SecretScope | SecretScopeLiteral | None | Unset = UNSET,
        tags: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SecretMetadataResponse:
        """`POST /api/v1/organizations/{organization_id}/secrets`.

        :param name: Hierarchical name, `/`-separated (`prod/db`). Max 255 characters and 10 segments of at least 3 characters each.  With `scope: user` this is a **leaf**: the stored name becomes `users/<your oidc sub>/<name>`, so the budget left for it is 212 characters and 8 segments. `users` is a reserved top-level segment and is refused in either scope. Every response echoes the full stored name.
        :param value: The value itself, in the shape `secret_type` calls for: a JSON string for `plaintext`, any JSON document for `json`, `{auths: {<registry>: {username, password, auth}}}` for `oci_registry_config`, and `{provider, token, username?, base_url?}` for `scm_credential`. A value of another shape is refused with a `400`. Not the `{type, value}` object the value endpoint answers with: that form is still accepted for `plaintext` and `json`, for clients written against it, and stored as the bare value."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/secrets",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateSecretRequestBody(
                        description=description,
                        name=name,
                        scope=scope,
                        secret_type=secret_type,
                        tags=tags,
                        value=value,
                    ),
                    CreateSecretRequestBody,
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
        return decode_response(response, SecretMetadataResponse)

    def count(
        self,
        organization_id: UUID,
        *,
        name: str | None = None,
        tag: str | None = None,
        prefix: str | None = None,
        secret_type: SecretType | SecretTypeLiteral | None = None,
        origin: SecretOrigin | SecretOriginLiteral | None = None,
        tags: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CountSecretsResponse:
        """`GET /api/v1/organizations/{organization_id}/secrets/count`.

        :param tag: One tag to keep, the single-valued form of `tags`: a secret counts when it carries this tag or any of `tags`.
        :param prefix: Folder to count (e.g. `my-app/staging`, trailing `/` optional): only the secrets directly in it, not those of its sub-folders.
        :param origin: `user` counts the secrets people created; `platform` the credentials the operator provisions. Omitted = both. Same filters, same semantics as `list_secrets`'s `total`.
        :param tags: Keep only the rows carrying at least one of these tags. Repeat the parameter for several (`?tags=a&tags=b`). Absent, or only empty values: no tag filter."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/secrets/count",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "name": name,
                        "tag": tag,
                        "prefix": prefix,
                        "secret_type": secret_type,
                        "origin": origin,
                        "tags": tags,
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
        return decode_response(response, CountSecretsResponse)

    def delete_directory(
        self,
        organization_id: UUID,
        *,
        prefix: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DeleteDirectoryResponse:
        """`DELETE /api/v1/organizations/{organization_id}/secrets/directory`.

        :param prefix: The hierarchical prefix whose secrets should be deleted. Must be non-empty and end with `/` (e.g. `my-app/staging/`). Deletion is recursive: every secret whose name starts with this prefix is removed."""
        response = self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/secrets/directory",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "prefix": prefix,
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
        return decode_response(response, DeleteDirectoryResponse)

    def list_tags(
        self,
        organization_id: UUID,
        *,
        prefix: str | None = None,
        secret_type: SecretType | SecretTypeLiteral | None = None,
        origin: SecretOrigin | SecretOriginLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TagOptions:
        """`GET /api/v1/organizations/{organization_id}/secrets/tags`.

        :param prefix: Folder whose secrets' tags to read (e.g. `my-app/staging`, trailing `/` optional): only the secrets directly in it, as `list_secrets` lists them. Ignored for a caller without org-wide `secret:read`, whose listing is flat.
        :param origin: `user`: the tags of the secrets people created; `platform`: of the credentials the operator provisions. Omitted = both."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/secrets/tags",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "prefix": prefix,
                        "secret_type": secret_type,
                        "origin": origin,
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
        return decode_response(response, TagOptions)

    def retrieve(
        self,
        organization_id: UUID,
        secret_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SecretMetadataResponse:
        """`GET /api/v1/organizations/{organization_id}/secrets/{secret_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/secrets/{secret_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "secret_id": encode_path_param(
                        "secret_id", secret_id, "simple", False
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
        return decode_response(response, SecretMetadataResponse)

    def update(
        self,
        organization_id: UUID,
        secret_id: UUID,
        *,
        description: str | None | Unset = UNSET,
        scm_token: str | None | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        value: t.Any = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SecretMetadataResponse:
        """`PUT /api/v1/organizations/{organization_id}/secrets/{secret_id}`.

        :param description: `null` clears the description; absent keeps the current value.
        :param scm_token: Rotate the token of an `scm_credential` secret and keep everything else it holds (provider, username, instance URL, environment). Write-only: the browser never reads the stored credential back, so a rotation does not need to rebuild the object it replaces. Mutually exclusive with `value`, accepted alone, and only for `scm_credential` secrets. 1 to 4096 bytes with no whitespace or control characters.
        :param value: A new value, in the shape the secret's type calls for (see the create request); a value of another shape is refused with a `400`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/secrets/{secret_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "secret_id": encode_path_param(
                        "secret_id", secret_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateSecretRequestBody(
                        description=description,
                        scm_token=scm_token,
                        tags=tags,
                        value=value,
                    ),
                    UpdateSecretRequestBody,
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
        return decode_response(response, SecretMetadataResponse)

    def delete(
        self,
        organization_id: UUID,
        secret_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/secrets/{secret_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/secrets/{secret_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "secret_id": encode_path_param(
                        "secret_id", secret_id, "simple", False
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

    def retrieve_value(
        self,
        organization_id: UUID,
        secret_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SecretValueResponse:
        """`GET /api/v1/organizations/{organization_id}/secrets/{secret_id}/value`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/secrets/{secret_id}/value",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "secret_id": encode_path_param(
                        "secret_id", secret_id, "simple", False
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
        return decode_response(response, SecretValueResponse)


class SecretsWithRawResponse:
    """The methods of :class:`Secrets`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Secrets) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.count = to_raw_response_wrapper(resource.count)
        self.delete_directory = to_raw_response_wrapper(resource.delete_directory)
        self.list_tags = to_raw_response_wrapper(resource.list_tags)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.retrieve_value = to_raw_response_wrapper(resource.retrieve_value)
