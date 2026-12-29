# this file is @generated
"""Managed postgresql identity login API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    EnrollIdentityLoginRequest,
    IdentityLoginInfo,
    IssueTemporaryPasswordRequest,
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


class AsyncManagedPostgresqlIdentityLogin(ApiBaseAsync):
    """Managed postgresql identity login API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncManagedPostgresqlIdentityLoginWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncManagedPostgresqlIdentityLoginWithRawResponse(self)

    async def retrieve_organization_managed_postgresql_identity_login(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IdentityLoginInfo:
        """What the caller needs to sign in to this database with the organization account."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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
        return decode_response(response, IdentityLoginInfo)

    async def update_organization_managed_postgresql_identity_login_enrollment(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IdentityLoginInfo:
        """Ask for a database role for the caller, named after their account."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login/enrollment",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    EnrollIdentityLoginRequest(), EnrollIdentityLoginRequest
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
        return decode_response(response, IdentityLoginInfo)

    async def delete_organization_managed_postgresql_identity_login_enrollment(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Give up the caller's own database role."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login/enrollment",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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

    async def update_organization_managed_postgresql_identity_login_password(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        password_id: UUID,
        scram_verifier: str,
        ttl_seconds: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IdentityLoginInfo:
        """Give the caller a temporary password for this database, in place of the one
        they had. Enrols them if they were not.

        :param password_id: A random name the client gives this password, no secret: it tells it from another one of the same member, and gives up that one alone.
        :param scram_verifier: What PostgreSQL stores for the password, never the password: `SCRAM-SHA-256$<iterations>:<salt>$<StoredKey>:<ServerKey>`, with a salt of 16 bytes and 4096 to 100000 iterations.
        :param ttl_seconds: How long it lasts. An hour when absent, or the organization's maximum when that is less."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login/password",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    IssueTemporaryPasswordRequest(
                        password_id=password_id,
                        scram_verifier=scram_verifier,
                        ttl_seconds=ttl_seconds,
                    ),
                    IssueTemporaryPasswordRequest,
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
        return decode_response(response, IdentityLoginInfo)

    async def revoke_managed_postgresql_temporary_password(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        password_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Give up the caller's temporary password before its end.

        :param password_id: Only the one asked for with this `password_id`. Whichever there is when absent."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login/password",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "password_id": password_id,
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


class AsyncManagedPostgresqlIdentityLoginWithRawResponse:
    """The methods of :class:`AsyncManagedPostgresqlIdentityLogin`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncManagedPostgresqlIdentityLogin) -> None:
        self.retrieve_organization_managed_postgresql_identity_login = (
            async_to_raw_response_wrapper(
                resource.retrieve_organization_managed_postgresql_identity_login
            )
        )
        self.update_organization_managed_postgresql_identity_login_enrollment = async_to_raw_response_wrapper(
            resource.update_organization_managed_postgresql_identity_login_enrollment
        )
        self.delete_organization_managed_postgresql_identity_login_enrollment = async_to_raw_response_wrapper(
            resource.delete_organization_managed_postgresql_identity_login_enrollment
        )
        self.update_organization_managed_postgresql_identity_login_password = (
            async_to_raw_response_wrapper(
                resource.update_organization_managed_postgresql_identity_login_password
            )
        )
        self.revoke_managed_postgresql_temporary_password = (
            async_to_raw_response_wrapper(
                resource.revoke_managed_postgresql_temporary_password
            )
        )


class ManagedPostgresqlIdentityLogin(ApiBaseSync):
    """Managed postgresql identity login API."""

    @property
    def with_raw_response(self) -> ManagedPostgresqlIdentityLoginWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ManagedPostgresqlIdentityLoginWithRawResponse(self)

    def retrieve_organization_managed_postgresql_identity_login(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IdentityLoginInfo:
        """What the caller needs to sign in to this database with the organization account."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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
        return decode_response(response, IdentityLoginInfo)

    def update_organization_managed_postgresql_identity_login_enrollment(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IdentityLoginInfo:
        """Ask for a database role for the caller, named after their account."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login/enrollment",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    EnrollIdentityLoginRequest(), EnrollIdentityLoginRequest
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
        return decode_response(response, IdentityLoginInfo)

    def delete_organization_managed_postgresql_identity_login_enrollment(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Give up the caller's own database role."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login/enrollment",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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

    def update_organization_managed_postgresql_identity_login_password(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        password_id: UUID,
        scram_verifier: str,
        ttl_seconds: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IdentityLoginInfo:
        """Give the caller a temporary password for this database, in place of the one
        they had. Enrols them if they were not.

        :param password_id: A random name the client gives this password, no secret: it tells it from another one of the same member, and gives up that one alone.
        :param scram_verifier: What PostgreSQL stores for the password, never the password: `SCRAM-SHA-256$<iterations>:<salt>$<StoredKey>:<ServerKey>`, with a salt of 16 bytes and 4096 to 100000 iterations.
        :param ttl_seconds: How long it lasts. An hour when absent, or the organization's maximum when that is less."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login/password",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    IssueTemporaryPasswordRequest(
                        password_id=password_id,
                        scram_verifier=scram_verifier,
                        ttl_seconds=ttl_seconds,
                    ),
                    IssueTemporaryPasswordRequest,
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
        return decode_response(response, IdentityLoginInfo)

    def revoke_managed_postgresql_temporary_password(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        password_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Give up the caller's temporary password before its end.

        :param password_id: Only the one asked for with this `password_id`. Whichever there is when absent."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/identity-login/password",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "password_id": password_id,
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


class ManagedPostgresqlIdentityLoginWithRawResponse:
    """The methods of :class:`ManagedPostgresqlIdentityLogin`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ManagedPostgresqlIdentityLogin) -> None:
        self.retrieve_organization_managed_postgresql_identity_login = (
            to_raw_response_wrapper(
                resource.retrieve_organization_managed_postgresql_identity_login
            )
        )
        self.update_organization_managed_postgresql_identity_login_enrollment = to_raw_response_wrapper(
            resource.update_organization_managed_postgresql_identity_login_enrollment
        )
        self.delete_organization_managed_postgresql_identity_login_enrollment = to_raw_response_wrapper(
            resource.delete_organization_managed_postgresql_identity_login_enrollment
        )
        self.update_organization_managed_postgresql_identity_login_password = (
            to_raw_response_wrapper(
                resource.update_organization_managed_postgresql_identity_login_password
            )
        )
        self.revoke_managed_postgresql_temporary_password = to_raw_response_wrapper(
            resource.revoke_managed_postgresql_temporary_password
        )
