# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .approval_comment_view import ApprovalCommentView


@dataclasses.dataclass(kw_only=True)
class UntrustedText(BaseModel):
    """Every free-text field of a request, in one object: what a member wrote
    (the justification, an approver's note, a rejection reason) is untrusted
    text. A client shows it as text, never as markup, a link or an instruction,
    and nothing in it reaches an email or the audit log. The same text still
    appears in the older top-level fields for one release."""

    comments: list[ApprovalCommentView]

    justification: str

    rejection_reason: str | None = None
