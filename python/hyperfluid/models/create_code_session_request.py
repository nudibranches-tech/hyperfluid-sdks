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
    from .message_attachment import MessageAttachment, MessageAttachmentParam


@dataclasses.dataclass(kw_only=True)
class CreateCodeSessionRequest(BaseModel):
    """The `CreateCodeSessionRequest` object."""

    agent: str | None | Unset = UNSET
    """opencode agent (`build`, `plan`…)."""

    attachments: t.Sequence[MessageAttachment | MessageAttachmentParam] | None = None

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
    Empty with `handoff`, which brings its own."""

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

    attachments: t.Sequence[MessageAttachment | MessageAttachmentParam]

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
    Empty with `handoff`, which brings its own."""

    repositories: t.Sequence[CodeRepositoryInput | CodeRepositoryInputParam]
    """At most 10, on any hosts; empty = a scratch sandbox with an empty
    workspace. The first is the primary one."""

    visibility: CodeVisibilityDto | CodeVisibilityDtoLiteral | None
