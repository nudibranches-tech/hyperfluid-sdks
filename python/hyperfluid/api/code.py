# this file is @generated
"""Code API."""

from __future__ import annotations

import functools

from .code_profiles import (
    AsyncCodeProfiles,
    AsyncCodeProfilesWithRawResponse,
    CodeProfiles,
    CodeProfilesWithRawResponse,
)
from .code_sessions import (
    AsyncCodeSessions,
    AsyncCodeSessionsWithRawResponse,
    CodeSessions,
    CodeSessionsWithRawResponse,
)
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
)


class AsyncCode(ApiBaseAsync):
    """Code API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncCodeWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncCodeWithRawResponse(self)

    @functools.cached_property
    def profiles(self) -> AsyncCodeProfiles:
        """The profiles API."""
        return AsyncCodeProfiles(self._cfg, self._httpx_client)

    @functools.cached_property
    def sessions(self) -> AsyncCodeSessions:
        """The sessions API."""
        return AsyncCodeSessions(self._cfg, self._httpx_client)


class AsyncCodeWithRawResponse:
    """The methods of :class:`AsyncCode`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncCode) -> None:
        self._resource = resource

    @property
    def profiles(self) -> AsyncCodeProfilesWithRawResponse:
        """The profiles API."""
        return AsyncCodeProfilesWithRawResponse(self._resource.profiles)

    @property
    def sessions(self) -> AsyncCodeSessionsWithRawResponse:
        """The sessions API."""
        return AsyncCodeSessionsWithRawResponse(self._resource.sessions)


class Code(ApiBaseSync):
    """Code API."""

    @property
    def with_raw_response(self) -> CodeWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return CodeWithRawResponse(self)

    @functools.cached_property
    def profiles(self) -> CodeProfiles:
        """The profiles API."""
        return CodeProfiles(self._cfg, self._httpx_client)

    @functools.cached_property
    def sessions(self) -> CodeSessions:
        """The sessions API."""
        return CodeSessions(self._cfg, self._httpx_client)


class CodeWithRawResponse:
    """The methods of :class:`Code`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Code) -> None:
        self._resource = resource

    @property
    def profiles(self) -> CodeProfilesWithRawResponse:
        """The profiles API."""
        return CodeProfilesWithRawResponse(self._resource.profiles)

    @property
    def sessions(self) -> CodeSessionsWithRawResponse:
        """The sessions API."""
        return CodeSessionsWithRawResponse(self._resource.sessions)
