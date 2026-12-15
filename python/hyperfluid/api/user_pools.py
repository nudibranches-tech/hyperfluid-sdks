# this file is @generated
"""User pools API."""

from __future__ import annotations

import builtins
import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    BrandingSpec,
    CreateUserPoolRequest,
    MfaSpec,
    OrganizationsSpec,
    PasswordPolicySpec,
    PoolActivityEvent,
    PoolConnectionSpec,
    PoolSummary,
    SignUpSpec,
    TokenLifetimesSpec,
    UserPoolPolicy,
    UserPoolSpec,
    UserPoolView,
)
from ..serialization import UNSET, Unset, to_json_value, with_nulls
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
from .user_pools_clients import (
    AsyncUserPoolsClients,
    AsyncUserPoolsClientsWithRawResponse,
    UserPoolsClients,
    UserPoolsClientsWithRawResponse,
)
from .user_pools_organizations import (
    AsyncUserPoolsOrganizations,
    AsyncUserPoolsOrganizationsWithRawResponse,
    UserPoolsOrganizations,
    UserPoolsOrganizationsWithRawResponse,
)
from .user_pools_users import (
    AsyncUserPoolsUsers,
    AsyncUserPoolsUsersWithRawResponse,
    UserPoolsUsers,
    UserPoolsUsersWithRawResponse,
)

if t.TYPE_CHECKING:
    from ..models import (
        BrandingSpecParam,
        MfaSpecParam,
        OrganizationsSpecParam,
        PasswordPolicySpecParam,
        PoolConnectionSpecParam,
        SignUpSpecParam,
        TokenLifetimesSpecParam,
        UserPoolSpecParam,
    )


class AsyncUserPools(ApiBaseAsync):
    """User pools API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncUserPoolsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncUserPoolsWithRawResponse(self)

    @functools.cached_property
    def clients(self) -> AsyncUserPoolsClients:
        """The clients API."""
        return AsyncUserPoolsClients(self._cfg, self._httpx_client)

    @functools.cached_property
    def organizations(self) -> AsyncUserPoolsOrganizations:
        """The organizations API."""
        return AsyncUserPoolsOrganizations(self._cfg, self._httpx_client)

    @functools.cached_property
    def users(self) -> AsyncUserPoolsUsers:
        """The users API."""
        return AsyncUserPoolsUsers(self._cfg, self._httpx_client)

    async def retrieve_organization_harbor_user_pool_policy(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UserPoolPolicy:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pool-policy`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pool-policy",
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
        return decode_response(response, UserPoolPolicy)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[UserPoolView]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools",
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
        return decode_response(response, list[UserPoolView])

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        spec: UserPoolSpec | UserPoolSpecParam,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UserPoolView:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools`.

        :param name: Kubernetes name of the pool: lowercase letters, digits and dashes, at most 40."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateUserPoolRequest(
                        name=name,
                        spec=spec,
                    ),
                    CreateUserPoolRequest,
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
        return decode_response(response, UserPoolView)

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UserPoolView:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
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
        return decode_response(response, UserPoolView)

    async def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        *,
        display_name: str,
        branding: BrandingSpec | BrandingSpecParam | None | Unset = UNSET,
        connections: t.Sequence[PoolConnectionSpec | PoolConnectionSpecParam]
        | None = None,
        custom_domain: str | None | Unset = UNSET,
        mfa: MfaSpec | MfaSpecParam | None | Unset = UNSET,
        organizations: OrganizationsSpec
        | OrganizationsSpecParam
        | None
        | Unset = UNSET,
        passkeys: bool | None | Unset = UNSET,
        password_policy: PasswordPolicySpec
        | PasswordPolicySpecParam
        | None
        | Unset = UNSET,
        sign_up: SignUpSpec | SignUpSpecParam | None | Unset = UNSET,
        token_lifetimes: TokenLifetimesSpec
        | TokenLifetimesSpecParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UserPoolView:
        """`PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}`.

        :param connections: Pool-wide sign-in methods besides email and password.
        :param custom_domain: A domain the organization proved with a `DomainVerification`, serving the pool instead of an allocated platform host. Absent = platform host.
        :param display_name: Name shown on the sign-in pages and in emails.
        :param passkeys: Passkey sign-in. Absent = platform default."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                },
                json_body=to_json_value(
                    with_nulls(
                        UserPoolSpec(
                            branding=t.cast(
                                "BrandingSpec | None",
                                None if isinstance(branding, Unset) else branding,
                            ),
                            connections=t.cast(
                                "list[PoolConnectionSpec] | None", connections
                            ),
                            custom_domain=None
                            if isinstance(custom_domain, Unset)
                            else custom_domain,
                            display_name=display_name,
                            mfa=t.cast(
                                "MfaSpec | None",
                                None if isinstance(mfa, Unset) else mfa,
                            ),
                            organizations=t.cast(
                                "OrganizationsSpec | None",
                                None
                                if isinstance(organizations, Unset)
                                else organizations,
                            ),
                            passkeys=None if isinstance(passkeys, Unset) else passkeys,
                            password_policy=t.cast(
                                "PasswordPolicySpec | None",
                                None
                                if isinstance(password_policy, Unset)
                                else password_policy,
                            ),
                            sign_up=t.cast(
                                "SignUpSpec | None",
                                None if isinstance(sign_up, Unset) else sign_up,
                            ),
                            token_lifetimes=t.cast(
                                "TokenLifetimesSpec | None",
                                None
                                if isinstance(token_lifetimes, Unset)
                                else token_lifetimes,
                            ),
                        ),
                        branding=branding,
                        custom_domain=custom_domain,
                        mfa=mfa,
                        organizations=organizations,
                        passkeys=passkeys,
                        password_policy=password_policy,
                        sign_up=sign_up,
                        token_lifetimes=token_lifetimes,
                    ),
                    UserPoolSpec,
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
        return decode_response(response, UserPoolView)

    async def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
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

    async def list_activity(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        *,
        search: str | None = None,
        first: int | None = None,
        max: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[PoolActivityEvent]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/activity`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/activity",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                },
                query_params=serialize_query_params(
                    {
                        "search": search,
                        "first": first,
                        "max": max,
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
        return decode_response(response, list[PoolActivityEvent])

    async def retrieve_summary(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PoolSummary:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/summary`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/summary",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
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
        return decode_response(response, PoolSummary)


class AsyncUserPoolsWithRawResponse:
    """The methods of :class:`AsyncUserPools`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncUserPools) -> None:
        self._resource = resource
        self.retrieve_organization_harbor_user_pool_policy = (
            async_to_raw_response_wrapper(
                resource.retrieve_organization_harbor_user_pool_policy
            )
        )
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.list_activity = async_to_raw_response_wrapper(resource.list_activity)
        self.retrieve_summary = async_to_raw_response_wrapper(resource.retrieve_summary)

    @property
    def clients(self) -> AsyncUserPoolsClientsWithRawResponse:
        """The clients API."""
        return AsyncUserPoolsClientsWithRawResponse(self._resource.clients)

    @property
    def organizations(self) -> AsyncUserPoolsOrganizationsWithRawResponse:
        """The organizations API."""
        return AsyncUserPoolsOrganizationsWithRawResponse(self._resource.organizations)

    @property
    def users(self) -> AsyncUserPoolsUsersWithRawResponse:
        """The users API."""
        return AsyncUserPoolsUsersWithRawResponse(self._resource.users)


class UserPools(ApiBaseSync):
    """User pools API."""

    @property
    def with_raw_response(self) -> UserPoolsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return UserPoolsWithRawResponse(self)

    @functools.cached_property
    def clients(self) -> UserPoolsClients:
        """The clients API."""
        return UserPoolsClients(self._cfg, self._httpx_client)

    @functools.cached_property
    def organizations(self) -> UserPoolsOrganizations:
        """The organizations API."""
        return UserPoolsOrganizations(self._cfg, self._httpx_client)

    @functools.cached_property
    def users(self) -> UserPoolsUsers:
        """The users API."""
        return UserPoolsUsers(self._cfg, self._httpx_client)

    def retrieve_organization_harbor_user_pool_policy(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UserPoolPolicy:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pool-policy`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pool-policy",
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
        return decode_response(response, UserPoolPolicy)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[UserPoolView]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools",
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
        return decode_response(response, list[UserPoolView])

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        spec: UserPoolSpec | UserPoolSpecParam,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UserPoolView:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools`.

        :param name: Kubernetes name of the pool: lowercase letters, digits and dashes, at most 40."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateUserPoolRequest(
                        name=name,
                        spec=spec,
                    ),
                    CreateUserPoolRequest,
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
        return decode_response(response, UserPoolView)

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UserPoolView:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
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
        return decode_response(response, UserPoolView)

    def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        *,
        display_name: str,
        branding: BrandingSpec | BrandingSpecParam | None | Unset = UNSET,
        connections: t.Sequence[PoolConnectionSpec | PoolConnectionSpecParam]
        | None = None,
        custom_domain: str | None | Unset = UNSET,
        mfa: MfaSpec | MfaSpecParam | None | Unset = UNSET,
        organizations: OrganizationsSpec
        | OrganizationsSpecParam
        | None
        | Unset = UNSET,
        passkeys: bool | None | Unset = UNSET,
        password_policy: PasswordPolicySpec
        | PasswordPolicySpecParam
        | None
        | Unset = UNSET,
        sign_up: SignUpSpec | SignUpSpecParam | None | Unset = UNSET,
        token_lifetimes: TokenLifetimesSpec
        | TokenLifetimesSpecParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UserPoolView:
        """`PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}`.

        :param connections: Pool-wide sign-in methods besides email and password.
        :param custom_domain: A domain the organization proved with a `DomainVerification`, serving the pool instead of an allocated platform host. Absent = platform host.
        :param display_name: Name shown on the sign-in pages and in emails.
        :param passkeys: Passkey sign-in. Absent = platform default."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                },
                json_body=to_json_value(
                    with_nulls(
                        UserPoolSpec(
                            branding=t.cast(
                                "BrandingSpec | None",
                                None if isinstance(branding, Unset) else branding,
                            ),
                            connections=t.cast(
                                "list[PoolConnectionSpec] | None", connections
                            ),
                            custom_domain=None
                            if isinstance(custom_domain, Unset)
                            else custom_domain,
                            display_name=display_name,
                            mfa=t.cast(
                                "MfaSpec | None",
                                None if isinstance(mfa, Unset) else mfa,
                            ),
                            organizations=t.cast(
                                "OrganizationsSpec | None",
                                None
                                if isinstance(organizations, Unset)
                                else organizations,
                            ),
                            passkeys=None if isinstance(passkeys, Unset) else passkeys,
                            password_policy=t.cast(
                                "PasswordPolicySpec | None",
                                None
                                if isinstance(password_policy, Unset)
                                else password_policy,
                            ),
                            sign_up=t.cast(
                                "SignUpSpec | None",
                                None if isinstance(sign_up, Unset) else sign_up,
                            ),
                            token_lifetimes=t.cast(
                                "TokenLifetimesSpec | None",
                                None
                                if isinstance(token_lifetimes, Unset)
                                else token_lifetimes,
                            ),
                        ),
                        branding=branding,
                        custom_domain=custom_domain,
                        mfa=mfa,
                        organizations=organizations,
                        passkeys=passkeys,
                        password_policy=password_policy,
                        sign_up=sign_up,
                        token_lifetimes=token_lifetimes,
                    ),
                    UserPoolSpec,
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
        return decode_response(response, UserPoolView)

    def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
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

    def list_activity(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        *,
        search: str | None = None,
        first: int | None = None,
        max: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[PoolActivityEvent]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/activity`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/activity",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
                },
                query_params=serialize_query_params(
                    {
                        "search": search,
                        "first": first,
                        "max": max,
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
        return decode_response(response, list[PoolActivityEvent])

    def retrieve_summary(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        pool_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PoolSummary:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/summary`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/summary",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "pool_name": pool_name,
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
        return decode_response(response, PoolSummary)


class UserPoolsWithRawResponse:
    """The methods of :class:`UserPools`, returning an :class:`APIResponse`."""

    def __init__(self, resource: UserPools) -> None:
        self._resource = resource
        self.retrieve_organization_harbor_user_pool_policy = to_raw_response_wrapper(
            resource.retrieve_organization_harbor_user_pool_policy
        )
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.list_activity = to_raw_response_wrapper(resource.list_activity)
        self.retrieve_summary = to_raw_response_wrapper(resource.retrieve_summary)

    @property
    def clients(self) -> UserPoolsClientsWithRawResponse:
        """The clients API."""
        return UserPoolsClientsWithRawResponse(self._resource.clients)

    @property
    def organizations(self) -> UserPoolsOrganizationsWithRawResponse:
        """The organizations API."""
        return UserPoolsOrganizationsWithRawResponse(self._resource.organizations)

    @property
    def users(self) -> UserPoolsUsersWithRawResponse:
        """The users API."""
        return UserPoolsUsersWithRawResponse(self._resource.users)
