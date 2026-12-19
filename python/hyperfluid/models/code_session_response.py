# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_owner_dto import CodeOwnerDto
    from .code_permission_mode_dto import CodePermissionModeDto
    from .code_repository_dto import CodeRepositoryDto
    from .code_session_access_dto import CodeSessionAccessDto
    from .code_session_activity_dto import CodeSessionActivityDto
    from .code_session_environment_dto import CodeSessionEnvironmentDto
    from .code_session_phase_dto import CodeSessionPhaseDto
    from .code_session_purpose_dto import CodeSessionPurposeDto
    from .code_setup_dto import CodeSetupDto
    from .code_title_source_dto import CodeTitleSourceDto
    from .code_unregistered_dto import CodeUnregisteredDto
    from .code_visibility_dto import CodeVisibilityDto


@dataclasses.dataclass(kw_only=True)
class CodeSessionResponse(BaseModel):
    """The `CodeSessionResponse` object."""

    access: CodeSessionAccessDto

    created_at: datetime

    id: UUID
    """The console id. For an `unregistered` session, the CR's uid: no
    per-session route takes it."""

    is_owner: bool
    """The caller owns the session."""

    last_activity_at: datetime
    """Last prompt, answer or resume; the creation time before any."""

    name: str
    """The CR name (`cs-…`)."""

    owner: CodeOwnerDto

    permission_mode: CodePermissionModeDto

    phase: CodeSessionPhaseDto

    purpose: CodeSessionPurposeDto

    repositories: list[CodeRepositoryDto]
    """In the order of the spec; the first is the primary one. Empty = a
    scratch sandbox."""

    suspended: bool
    """The session was put to sleep (an idle sleep is `phase` only)."""

    title: str
    """The title, or the first line of the first prompt."""

    title_source: CodeTitleSourceDto

    visibility: CodeVisibilityDto

    failed_prompts: int
    """Prompts that will never be delivered (out of attempts, or refused by
    a rule), kept until the queue's 72-hour sweep."""

    queued_prompts: int
    """Prompts waiting for the sandbox to be ready."""

    retry_pending: bool
    """A retry was requested and the operator has not acted on it yet (for at
    most two minutes): the phase still shows the failure."""

    activity: CodeSessionActivityDto | None = None

    environment: CodeSessionEnvironmentDto | None = None

    expires_at: datetime | None = None
    """When the organization's retention rule deletes the session if nothing
    happens in it; absent when sessions are kept."""

    forked_from: UUID | None = None
    """The id of the session this one forks, while it is registered."""

    profile: str | None = None
    """Sandbox profile name; absent = the built-in Default."""

    suspended_reason: str | None = None
    """Why it sleeps: `user`, `running_limit` (the owner started or woke
    another one past their running-session cap), `owner_removed`, or
    `idle` (its idle timer, `suspended` false)."""

    unregistered: CodeUnregisteredDto | None = None

    message: str | None = None
    """Status detail from the operator (why a session failed…)."""

    model: str | None = None
    """Default model of the session, `<provider>/<model>`."""

    setup: CodeSetupDto | None = None
