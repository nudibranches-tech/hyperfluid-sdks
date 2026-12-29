# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .code_handoff_input import CodeHandoffInput, CodeHandoffInputParam
    from .code_permission_mode_dto import (
        CodePermissionModeDto,
        CodePermissionModeDtoLiteral,
    )
    from .code_repository_input import CodeRepositoryInput, CodeRepositoryInputParam
    from .code_visibility_dto import CodeVisibilityDto, CodeVisibilityDtoLiteral


@dataclasses.dataclass(kw_only=True)
class CreateCodeSessionRequest(BaseModel):
    """The `CreateCodeSessionRequest` object."""

    agent: str | None | Unset = UNSET
    """opencode agent (`build`, `plan`…)."""

    effort: str | None | Unset = UNSET
    """One of the model's `efforts`."""

    handoff: CodeHandoffInput | CodeHandoffInputParam | None | Unset = UNSET

    model: str | None | Unset = UNSET
    """`<provider>/<model>` from the models list."""

    permission_mode: (
        CodePermissionModeDto | CodePermissionModeDtoLiteral | None | Unset
    ) = UNSET

    profile: str | None | Unset = UNSET
    """Sandbox profile name; absent = the built-in Default."""

    prompt: str | None = None
    """The first prompt; it also names the session and its working branch.
    Empty with `handoff`, which brings its own, or with `prompt_follows`."""

    prompt_follows: bool | None = None
    """The first prompt carries files, which can only be uploaded to a session
    that exists: `prompt` still names the session, but is not queued or
    recorded here, and the caller sends it (with the files' references) to
    the new session once they are uploaded."""

    repositories: t.Sequence[CodeRepositoryInput | CodeRepositoryInputParam] | None = (
        None
    )
    """At most 10, on any hosts; empty = a scratch sandbox with an empty
    workspace. The first is the primary one."""

    visibility: CodeVisibilityDto | CodeVisibilityDtoLiteral | None | Unset = UNSET


class CreateCodeSessionRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`CreateCodeSessionRequest` as a dict, keyed by its JSON names: methods take either."""

    agent: str | None
    """opencode agent (`build`, `plan`…)."""

    effort: str | None
    """One of the model's `efforts`."""

    handoff: CodeHandoffInput | CodeHandoffInputParam | None

    model: str | None
    """`<provider>/<model>` from the models list."""

    permission_mode: CodePermissionModeDto | CodePermissionModeDtoLiteral | None

    profile: str | None
    """Sandbox profile name; absent = the built-in Default."""

    prompt: str
    """The first prompt; it also names the session and its working branch.
    Empty with `handoff`, which brings its own, or with `prompt_follows`."""

    prompt_follows: bool
    """The first prompt carries files, which can only be uploaded to a session
    that exists: `prompt` still names the session, but is not queued or
    recorded here, and the caller sends it (with the files' references) to
    the new session once they are uploaded."""

    repositories: t.Sequence[CodeRepositoryInput | CodeRepositoryInputParam]
    """At most 10, on any hosts; empty = a scratch sandbox with an empty
    workspace. The first is the primary one."""

    visibility: CodeVisibilityDto | CodeVisibilityDtoLiteral | None
