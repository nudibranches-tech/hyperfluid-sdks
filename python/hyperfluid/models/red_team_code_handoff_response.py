# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RedTeamCodeHandoffResponse(BaseModel):
    """The preview of a finding's hand-off to a new Code session: what the member
    reads before starting it with `POST …/code/sessions` and
    `handoff: {run_id, finding_id}`, which resolves the same fields server
    side into a `security_review` session. Its prompt reaches the agent only if
    the agent asks before every write-class tool call."""

    finding_id: UUID

    prompt: str
    """Markdown, the audit's strings fenced as in the workstation hand-off."""

    repository_provider: str
    """`github`, `gitlab` or `forgejo`."""

    repository_url: str

    run_id: UUID

    scm_secret_id: UUID | None = None
    """The repository's organization credential, when it has one."""
