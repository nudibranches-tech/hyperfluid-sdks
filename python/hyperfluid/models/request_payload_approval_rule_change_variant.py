# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .approval_rule_change_request import (
        ApprovalRuleChangeRequest,
        ApprovalRuleChangeRequestParam,
    )


@dataclasses.dataclass(kw_only=True)
class RequestPayloadApprovalRuleChangeVariant(BaseModel):
    """The `RequestPayloadApprovalRuleChangeVariant` object."""

    kind: t.Literal["approval_rule_change"] = "approval_rule_change"

    payload: ApprovalRuleChangeRequest


class RequestPayloadApprovalRuleChangeVariantParam(t.TypedDict):
    """The JSON of :class:`RequestPayloadApprovalRuleChangeVariant` as a dict, keyed by its JSON names: methods take either."""

    kind: t.Literal["approval_rule_change"]

    payload: ApprovalRuleChangeRequest | ApprovalRuleChangeRequestParam
