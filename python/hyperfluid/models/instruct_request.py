# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .instruct_scope import InstructScope, InstructScopeLiteral
    from .instruct_target import InstructTarget, InstructTargetParam
    from .proposal_kind import ProposalKind, ProposalKindLiteral


@dataclasses.dataclass(kw_only=True)
class InstructRequest(BaseModel):
    """ "Tell the Builder what to change"."""

    text: str

    kind: ProposalKind | ProposalKindLiteral | None | Unset = UNSET

    scope: InstructScope | InstructScopeLiteral | None | Unset = UNSET

    target: InstructTarget | InstructTargetParam | None | Unset = UNSET


class _InstructRequestParamRequired(t.TypedDict):
    text: str


class InstructRequestParam(_InstructRequestParamRequired, total=False):
    """The JSON of :class:`InstructRequest` as a dict, keyed by its JSON names: methods take either."""

    kind: ProposalKind | ProposalKindLiteral | None

    scope: InstructScope | InstructScopeLiteral | None

    target: InstructTarget | InstructTargetParam | None
