# this file is @generated
"""Virtual machine users API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateVirtualMachineUserCrdRequestBody,
    PatchVirtualMachineUserRequestBody,
    SortDir,
    SortDirLiteral,
    TagOptions,
    VirtualMachineUserResponse,
    VirtualMachineUserSort,
    VirtualMachineUserSortLiteral,
    VirtualMachineUsersPage,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AsyncVirtualMachineUsersListOrganizationVirtualMachineUsersPage,
    VirtualMachineUsersListOrganizationVirtualMachineUsersPage,
)
from ._pagination import (
    AsyncPaginator,
    PagePaging,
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


class AsyncVirtualMachineUsers(ApiBaseAsync):
    """Virtual machine users API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncVirtualMachineUsersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncVirtualMachineUsersWithRawResponse(self)

    def list_organization_virtual_machine_users(
        self,
        organization_id: UUID,
        vm_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        search: str | None = None,
        sort: VirtualMachineUserSort | VirtualMachineUserSortLiteral | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        tags: list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[
        VirtualMachineUserResponse,
        AsyncVirtualMachineUsersListOrganizationVirtualMachineUsersPage,
    ]:
        """`GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users`: the first page, iterate it for every item.

        :param page: Zero-based page index. Absent or omitted defaults to the first page.
        :param limit: Page size, clamped to `[1, 200]`. Absent defaults to 50.
        :param search: Case-insensitive substring match on the username. Absent matches every username.
        :param sort: Column to order by. Absent keeps the default, newest user first (`created_at` descending).
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`.
        :param tags: Keep only the rows carrying at least one of these tags. Repeat the parameter for several (`?tags=a&tags=b`). Absent, or only empty values: no tag filter."""

        async def fetch(page_param: int | None) -> VirtualMachineUsersPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                        "vm_id": encode_path_param("vm_id", vm_id, "simple", False),
                    },
                    query_params=serialize_query_params(
                        {
                            "page": page_param,
                            "limit": limit,
                            "search": search,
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
            return decode_response(response, VirtualMachineUsersPage)

        paging = PagePaging[VirtualMachineUsersPage, VirtualMachineUserResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return AsyncPaginator(
            lambda: AsyncVirtualMachineUsersListOrganizationVirtualMachineUsersPage._first(
                fetch, page, paging
            )
        )

    async def create_crd(
        self,
        organization_id: UUID,
        vm_id: UUID,
        *,
        username: str,
        generate_password: bool | None = None,
        ssh_public_key_secret_name: str | None | Unset = UNSET,
        tags: list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineUserResponse:
        """`POST /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/crd`.

        :param generate_password: Generate a password for the account and store it in the secret manager.
        :param ssh_public_key_secret_name: Name of a plaintext secret holding the SSH public key to authorize on the account.
        :param tags: User-defined tags, under the platform tag rule.
        :param username: Guest OS account name. Lowercase letters, digits, hyphens, underscores."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "vm_id": encode_path_param("vm_id", vm_id, "simple", False),
                },
                json_body=to_json_value(
                    CreateVirtualMachineUserCrdRequestBody(
                        generate_password=generate_password,
                        ssh_public_key_secret_name=ssh_public_key_secret_name,
                        tags=tags,
                        username=username,
                    ),
                    CreateVirtualMachineUserCrdRequestBody,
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
        return decode_response(response, VirtualMachineUserResponse)

    async def list_organization_virtual_machine_users_tags(
        self,
        organization_id: UUID,
        vm_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TagOptions:
        """`GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/tags`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/tags",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "vm_id": encode_path_param("vm_id", vm_id, "simple", False),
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
        return decode_response(response, TagOptions)

    async def retrieve_organization_virtual_machine_user(
        self,
        organization_id: UUID,
        vm_id: UUID,
        user_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineUserResponse:
        """`GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "vm_id": encode_path_param("vm_id", vm_id, "simple", False),
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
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
        return decode_response(response, VirtualMachineUserResponse)

    async def update_organization_virtual_machine_user(
        self,
        organization_id: UUID,
        vm_id: UUID,
        user_id: UUID,
        *,
        tags: list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineUserResponse:
        """`PATCH /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}`.

        :param tags: Replacement tag list, under the platform tag rule. A tag already stored on the user is accepted as it is. Absent leaves the tags unchanged; an empty array clears them."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "vm_id": encode_path_param("vm_id", vm_id, "simple", False),
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                },
                json_body=to_json_value(
                    PatchVirtualMachineUserRequestBody(
                        tags=tags,
                    ),
                    PatchVirtualMachineUserRequestBody,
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
        return decode_response(response, VirtualMachineUserResponse)

    async def delete_organization_virtual_machine_user_crd(
        self,
        organization_id: UUID,
        vm_id: UUID,
        user_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}/crd`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "vm_id": encode_path_param("vm_id", vm_id, "simple", False),
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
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


class AsyncVirtualMachineUsersWithRawResponse:
    """The methods of :class:`AsyncVirtualMachineUsers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncVirtualMachineUsers) -> None:
        self.list_organization_virtual_machine_users = async_to_raw_response_wrapper(
            resource.list_organization_virtual_machine_users
        )
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)
        self.list_organization_virtual_machine_users_tags = (
            async_to_raw_response_wrapper(
                resource.list_organization_virtual_machine_users_tags
            )
        )
        self.retrieve_organization_virtual_machine_user = async_to_raw_response_wrapper(
            resource.retrieve_organization_virtual_machine_user
        )
        self.update_organization_virtual_machine_user = async_to_raw_response_wrapper(
            resource.update_organization_virtual_machine_user
        )
        self.delete_organization_virtual_machine_user_crd = (
            async_to_raw_response_wrapper(
                resource.delete_organization_virtual_machine_user_crd
            )
        )


class VirtualMachineUsers(ApiBaseSync):
    """Virtual machine users API."""

    @property
    def with_raw_response(self) -> VirtualMachineUsersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return VirtualMachineUsersWithRawResponse(self)

    def list_organization_virtual_machine_users(
        self,
        organization_id: UUID,
        vm_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        search: str | None = None,
        sort: VirtualMachineUserSort | VirtualMachineUserSortLiteral | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        tags: list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineUsersListOrganizationVirtualMachineUsersPage:
        """`GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users`: the first page, iterate it for every item.

        :param page: Zero-based page index. Absent or omitted defaults to the first page.
        :param limit: Page size, clamped to `[1, 200]`. Absent defaults to 50.
        :param search: Case-insensitive substring match on the username. Absent matches every username.
        :param sort: Column to order by. Absent keeps the default, newest user first (`created_at` descending).
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`.
        :param tags: Keep only the rows carrying at least one of these tags. Repeat the parameter for several (`?tags=a&tags=b`). Absent, or only empty values: no tag filter."""

        def fetch(page_param: int | None) -> VirtualMachineUsersPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                        "vm_id": encode_path_param("vm_id", vm_id, "simple", False),
                    },
                    query_params=serialize_query_params(
                        {
                            "page": page_param,
                            "limit": limit,
                            "search": search,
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
            return decode_response(response, VirtualMachineUsersPage)

        paging = PagePaging[VirtualMachineUsersPage, VirtualMachineUserResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return VirtualMachineUsersListOrganizationVirtualMachineUsersPage._first(
            fetch, page, paging
        )

    def create_crd(
        self,
        organization_id: UUID,
        vm_id: UUID,
        *,
        username: str,
        generate_password: bool | None = None,
        ssh_public_key_secret_name: str | None | Unset = UNSET,
        tags: list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineUserResponse:
        """`POST /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/crd`.

        :param generate_password: Generate a password for the account and store it in the secret manager.
        :param ssh_public_key_secret_name: Name of a plaintext secret holding the SSH public key to authorize on the account.
        :param tags: User-defined tags, under the platform tag rule.
        :param username: Guest OS account name. Lowercase letters, digits, hyphens, underscores."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "vm_id": encode_path_param("vm_id", vm_id, "simple", False),
                },
                json_body=to_json_value(
                    CreateVirtualMachineUserCrdRequestBody(
                        generate_password=generate_password,
                        ssh_public_key_secret_name=ssh_public_key_secret_name,
                        tags=tags,
                        username=username,
                    ),
                    CreateVirtualMachineUserCrdRequestBody,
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
        return decode_response(response, VirtualMachineUserResponse)

    def list_organization_virtual_machine_users_tags(
        self,
        organization_id: UUID,
        vm_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TagOptions:
        """`GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/tags`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/tags",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "vm_id": encode_path_param("vm_id", vm_id, "simple", False),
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
        return decode_response(response, TagOptions)

    def retrieve_organization_virtual_machine_user(
        self,
        organization_id: UUID,
        vm_id: UUID,
        user_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineUserResponse:
        """`GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "vm_id": encode_path_param("vm_id", vm_id, "simple", False),
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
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
        return decode_response(response, VirtualMachineUserResponse)

    def update_organization_virtual_machine_user(
        self,
        organization_id: UUID,
        vm_id: UUID,
        user_id: UUID,
        *,
        tags: list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineUserResponse:
        """`PATCH /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}`.

        :param tags: Replacement tag list, under the platform tag rule. A tag already stored on the user is accepted as it is. Absent leaves the tags unchanged; an empty array clears them."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "vm_id": encode_path_param("vm_id", vm_id, "simple", False),
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                },
                json_body=to_json_value(
                    PatchVirtualMachineUserRequestBody(
                        tags=tags,
                    ),
                    PatchVirtualMachineUserRequestBody,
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
        return decode_response(response, VirtualMachineUserResponse)

    def delete_organization_virtual_machine_user_crd(
        self,
        organization_id: UUID,
        vm_id: UUID,
        user_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}/crd`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "vm_id": encode_path_param("vm_id", vm_id, "simple", False),
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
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


class VirtualMachineUsersWithRawResponse:
    """The methods of :class:`VirtualMachineUsers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: VirtualMachineUsers) -> None:
        self.list_organization_virtual_machine_users = to_raw_response_wrapper(
            resource.list_organization_virtual_machine_users
        )
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
        self.list_organization_virtual_machine_users_tags = to_raw_response_wrapper(
            resource.list_organization_virtual_machine_users_tags
        )
        self.retrieve_organization_virtual_machine_user = to_raw_response_wrapper(
            resource.retrieve_organization_virtual_machine_user
        )
        self.update_organization_virtual_machine_user = to_raw_response_wrapper(
            resource.update_organization_virtual_machine_user
        )
        self.delete_organization_virtual_machine_user_crd = to_raw_response_wrapper(
            resource.delete_organization_virtual_machine_user_crd
        )
