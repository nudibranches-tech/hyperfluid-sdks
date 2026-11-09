# this file is @generated
"""User attributes API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AddUserAttributeRequest,
    ListUserAttributesResponse,
    OrgUserAttributesResponse,
    SetUserAttributesRequest,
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


class AsyncUserAttributes(ApiBaseAsync):
    """User attributes API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncUserAttributesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncUserAttributesWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgUserAttributesResponse:
        """List all user attributes for an organization.

        Returns all users and their attributes for the specified organization.
        This is useful for administrative views showing all user access configurations.
        Only organization viewers and above can access this endpoint."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/user-attributes",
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
        return decode_response(response, OrgUserAttributesResponse)

    async def list_organization_user_attributes(
        self,
        organization_id: UUID,
        user_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListUserAttributesResponse:
        """List all attributes for a user in an organization.

        Returns all RLS attributes assigned to the user in the specified organization.
        Attributes are in `namespace::value` format (e.g., `region::occitanie`)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/users/{user_id}/attributes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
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
        return decode_response(response, ListUserAttributesResponse)

    async def update_organization_user_attributes(
        self,
        organization_id: UUID,
        user_id: UUID,
        *,
        attributes: builtins.list[str],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Set all attributes for a user (replaces existing).

        Replaces all existing attributes for the user with the provided list.
        All attributes must be in valid `namespace::value` format.
        Only organization owners can perform this operation.

        :param attributes: List of attributes in `namespace::value` format. Example: `["region::occitanie", "department::sales"]`  Repeats are collapsed, so the limit applies to distinct attributes. The namespaces `role`, `email`, `email_domain` and `client_id` are reserved — the authorization bundles derive keys of those names from the principal's own identity and roles, so an attribute using one is refused."""
        await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/users/{user_id}/attributes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                },
                json_body=to_json_value(
                    SetUserAttributesRequest(
                        attributes=attributes,
                    ),
                    SetUserAttributesRequest,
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

    async def create_organization_user_attribute(
        self,
        organization_id: UUID,
        user_id: UUID,
        *,
        attribute: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Add a single attribute to a user.

        Adds a new attribute to the user's existing attributes.
        The attribute must be in valid `namespace::value` format.
        If the attribute already exists, this is a no-op.
        Only organization owners can perform this operation.

        :param attribute: Attribute in `namespace::value` format. Example: `"region::occitanie"`"""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/users/{user_id}/attributes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                },
                json_body=to_json_value(
                    AddUserAttributeRequest(
                        attribute=attribute,
                    ),
                    AddUserAttributeRequest,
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

    async def delete_organization_user_attribute(
        self,
        organization_id: UUID,
        user_id: UUID,
        attribute: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Remove a single attribute from a user.

        Removes the specified attribute from the user.
        The attribute path parameter must be URL-encoded (e.g., `region%3A%3Aoccitanie`).
        Only organization owners can perform this operation."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/users/{user_id}/attributes/{attribute}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                    "attribute": attribute,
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


class AsyncUserAttributesWithRawResponse:
    """The methods of :class:`AsyncUserAttributes`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncUserAttributes) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.list_organization_user_attributes = async_to_raw_response_wrapper(
            resource.list_organization_user_attributes
        )
        self.update_organization_user_attributes = async_to_raw_response_wrapper(
            resource.update_organization_user_attributes
        )
        self.create_organization_user_attribute = async_to_raw_response_wrapper(
            resource.create_organization_user_attribute
        )
        self.delete_organization_user_attribute = async_to_raw_response_wrapper(
            resource.delete_organization_user_attribute
        )


class UserAttributes(ApiBaseSync):
    """User attributes API."""

    @property
    def with_raw_response(self) -> UserAttributesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return UserAttributesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgUserAttributesResponse:
        """List all user attributes for an organization.

        Returns all users and their attributes for the specified organization.
        This is useful for administrative views showing all user access configurations.
        Only organization viewers and above can access this endpoint."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/user-attributes",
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
        return decode_response(response, OrgUserAttributesResponse)

    def list_organization_user_attributes(
        self,
        organization_id: UUID,
        user_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListUserAttributesResponse:
        """List all attributes for a user in an organization.

        Returns all RLS attributes assigned to the user in the specified organization.
        Attributes are in `namespace::value` format (e.g., `region::occitanie`)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/users/{user_id}/attributes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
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
        return decode_response(response, ListUserAttributesResponse)

    def update_organization_user_attributes(
        self,
        organization_id: UUID,
        user_id: UUID,
        *,
        attributes: builtins.list[str],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Set all attributes for a user (replaces existing).

        Replaces all existing attributes for the user with the provided list.
        All attributes must be in valid `namespace::value` format.
        Only organization owners can perform this operation.

        :param attributes: List of attributes in `namespace::value` format. Example: `["region::occitanie", "department::sales"]`  Repeats are collapsed, so the limit applies to distinct attributes. The namespaces `role`, `email`, `email_domain` and `client_id` are reserved — the authorization bundles derive keys of those names from the principal's own identity and roles, so an attribute using one is refused."""
        self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/users/{user_id}/attributes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                },
                json_body=to_json_value(
                    SetUserAttributesRequest(
                        attributes=attributes,
                    ),
                    SetUserAttributesRequest,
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

    def create_organization_user_attribute(
        self,
        organization_id: UUID,
        user_id: UUID,
        *,
        attribute: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Add a single attribute to a user.

        Adds a new attribute to the user's existing attributes.
        The attribute must be in valid `namespace::value` format.
        If the attribute already exists, this is a no-op.
        Only organization owners can perform this operation.

        :param attribute: Attribute in `namespace::value` format. Example: `"region::occitanie"`"""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/users/{user_id}/attributes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                },
                json_body=to_json_value(
                    AddUserAttributeRequest(
                        attribute=attribute,
                    ),
                    AddUserAttributeRequest,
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

    def delete_organization_user_attribute(
        self,
        organization_id: UUID,
        user_id: UUID,
        attribute: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Remove a single attribute from a user.

        Removes the specified attribute from the user.
        The attribute path parameter must be URL-encoded (e.g., `region%3A%3Aoccitanie`).
        Only organization owners can perform this operation."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/users/{user_id}/attributes/{attribute}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "user_id": encode_path_param("user_id", user_id, "simple", False),
                    "attribute": attribute,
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


class UserAttributesWithRawResponse:
    """The methods of :class:`UserAttributes`, returning an :class:`APIResponse`."""

    def __init__(self, resource: UserAttributes) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.list_organization_user_attributes = to_raw_response_wrapper(
            resource.list_organization_user_attributes
        )
        self.update_organization_user_attributes = to_raw_response_wrapper(
            resource.update_organization_user_attributes
        )
        self.create_organization_user_attribute = to_raw_response_wrapper(
            resource.create_organization_user_attribute
        )
        self.delete_organization_user_attribute = to_raw_response_wrapper(
            resource.delete_organization_user_attribute
        )
