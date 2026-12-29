# this file is @generated
"""Account API."""

from __future__ import annotations

import typing as t

from .. import models as _models
from ..models import (
    AccountOverview,
    AccountSession,
    ConnectedApp,
    RevokeSessionsResponse,
    UpdateAccountProfile,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
)

if t.TYPE_CHECKING:
    pass


class AsyncAccount(ApiBaseAsync):
    """Account API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAccountWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAccountWithRawResponse(self)

    async def retrieve(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccountOverview:
        """Get the caller's account: profile, sign-in methods and linked identity providers."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/users/me/account",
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
        return decode_response(response, AccountOverview)

    async def list_users_connected_apps(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ConnectedApp]:
        """List the apps signed in as the caller or approved by them: `hfctl` and AI agents."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/users/me/connected-apps",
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
        return decode_response(response, list[ConnectedApp])

    async def disconnect_my_app(
        self,
        app_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Disconnect an app everywhere it is signed in as the caller. Browsers stay
        signed in, and the app has to be approved again at its next sign-in."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/users/me/connected-apps/{app_id}",
                path_params={
                    "app_id": app_id,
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

    async def delete_user_connected_app_session(
        self,
        app_id: str,
        session_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Sign an app out of one of the caller's sessions, unless something else is
        signed in through that session."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/users/me/connected-apps/{app_id}/sessions/{session_id}",
                path_params={
                    "app_id": app_id,
                    "session_id": session_id,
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

    async def unlink_my_identity_provider(
        self,
        alias: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Unlink one of the caller's identity providers."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/users/me/identity-providers/{alias}",
                path_params={
                    "alias": alias,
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

    async def update_users_profile(
        self,
        *,
        first_name: str,
        last_name: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Update the caller's first and last name.

        The console picks the new name up from the next token the user is issued."""
        await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/users/me/profile",
                json_body=to_json_value(
                    UpdateAccountProfile(
                        first_name=first_name,
                        last_name=last_name,
                    ),
                    UpdateAccountProfile,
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

    async def list_users_sessions(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AccountSession]:
        """List the caller's signed-in sessions, most recently used first."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/users/me/sessions",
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
        return decode_response(response, list[AccountSession])

    async def revoke_my_other_sessions(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RevokeSessionsResponse:
        """Sign out every session of the caller except the current one."""
        response = await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/users/me/sessions",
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
        return decode_response(response, RevokeSessionsResponse)

    async def revoke_my_session(
        self,
        session_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Sign out one of the caller's other sessions."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/users/me/sessions/{session_id}",
                path_params={
                    "session_id": session_id,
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


class AsyncAccountWithRawResponse:
    """The methods of :class:`AsyncAccount`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAccount) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.list_users_connected_apps = async_to_raw_response_wrapper(
            resource.list_users_connected_apps
        )
        self.disconnect_my_app = async_to_raw_response_wrapper(
            resource.disconnect_my_app
        )
        self.delete_user_connected_app_session = async_to_raw_response_wrapper(
            resource.delete_user_connected_app_session
        )
        self.unlink_my_identity_provider = async_to_raw_response_wrapper(
            resource.unlink_my_identity_provider
        )
        self.update_users_profile = async_to_raw_response_wrapper(
            resource.update_users_profile
        )
        self.list_users_sessions = async_to_raw_response_wrapper(
            resource.list_users_sessions
        )
        self.revoke_my_other_sessions = async_to_raw_response_wrapper(
            resource.revoke_my_other_sessions
        )
        self.revoke_my_session = async_to_raw_response_wrapper(
            resource.revoke_my_session
        )


class Account(ApiBaseSync):
    """Account API."""

    @property
    def with_raw_response(self) -> AccountWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AccountWithRawResponse(self)

    def retrieve(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccountOverview:
        """Get the caller's account: profile, sign-in methods and linked identity providers."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/users/me/account",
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
        return decode_response(response, AccountOverview)

    def list_users_connected_apps(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ConnectedApp]:
        """List the apps signed in as the caller or approved by them: `hfctl` and AI agents."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/users/me/connected-apps",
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
        return decode_response(response, list[ConnectedApp])

    def disconnect_my_app(
        self,
        app_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Disconnect an app everywhere it is signed in as the caller. Browsers stay
        signed in, and the app has to be approved again at its next sign-in."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/users/me/connected-apps/{app_id}",
                path_params={
                    "app_id": app_id,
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

    def delete_user_connected_app_session(
        self,
        app_id: str,
        session_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Sign an app out of one of the caller's sessions, unless something else is
        signed in through that session."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/users/me/connected-apps/{app_id}/sessions/{session_id}",
                path_params={
                    "app_id": app_id,
                    "session_id": session_id,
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

    def unlink_my_identity_provider(
        self,
        alias: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Unlink one of the caller's identity providers."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/users/me/identity-providers/{alias}",
                path_params={
                    "alias": alias,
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

    def update_users_profile(
        self,
        *,
        first_name: str,
        last_name: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Update the caller's first and last name.

        The console picks the new name up from the next token the user is issued."""
        self._request(
            ApiRequest(
                method="put",
                path="/api/v1/users/me/profile",
                json_body=to_json_value(
                    UpdateAccountProfile(
                        first_name=first_name,
                        last_name=last_name,
                    ),
                    UpdateAccountProfile,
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

    def list_users_sessions(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AccountSession]:
        """List the caller's signed-in sessions, most recently used first."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/users/me/sessions",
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
        return decode_response(response, list[AccountSession])

    def revoke_my_other_sessions(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RevokeSessionsResponse:
        """Sign out every session of the caller except the current one."""
        response = self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/users/me/sessions",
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
        return decode_response(response, RevokeSessionsResponse)

    def revoke_my_session(
        self,
        session_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Sign out one of the caller's other sessions."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/users/me/sessions/{session_id}",
                path_params={
                    "session_id": session_id,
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


class AccountWithRawResponse:
    """The methods of :class:`Account`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Account) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.list_users_connected_apps = to_raw_response_wrapper(
            resource.list_users_connected_apps
        )
        self.disconnect_my_app = to_raw_response_wrapper(resource.disconnect_my_app)
        self.delete_user_connected_app_session = to_raw_response_wrapper(
            resource.delete_user_connected_app_session
        )
        self.unlink_my_identity_provider = to_raw_response_wrapper(
            resource.unlink_my_identity_provider
        )
        self.update_users_profile = to_raw_response_wrapper(
            resource.update_users_profile
        )
        self.list_users_sessions = to_raw_response_wrapper(resource.list_users_sessions)
        self.revoke_my_other_sessions = to_raw_response_wrapper(
            resource.revoke_my_other_sessions
        )
        self.revoke_my_session = to_raw_response_wrapper(resource.revoke_my_session)
